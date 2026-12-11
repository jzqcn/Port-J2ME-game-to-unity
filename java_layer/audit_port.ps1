# 移植错误快速审计脚本
# 用法: pwsh -File audit_port.ps1 [-Rule R1,R2,...] [-Verbose]
# 规则来源: 已确认的几类反编译/移植错误模式
param(
    [string[]]$Rule = @('R1','R2','R4','R5','R6','R7','R8'),
    [string]$Src = (Join-Path $PSScriptRoot 'src\com\xy'),
    [string]$Out = (Join-Path $PSScriptRoot 'audit_report.txt')
)

$files = Get-ChildItem $Src -Filter *.java | Where-Object { $_.Name -notlike '*.bak' } | Sort-Object Name
$report = New-Object System.Collections.Generic.List[string]
$counts = @{}

function Add-Hit([string]$rule, [string]$file, [int]$line, [string]$text, [string]$note) {
    $script:counts[$rule] = 1 + [int]$script:counts[$rule]
    $short = $text.Trim()
    if ($short.Length -gt 110) { $short = $short.Substring(0, 110) + '...' }
    $script:report.Add(('{0}  {1}:{2}  {3}' -f $rule, $file, $line, $short))
    if ($note) { $script:report.Add('      -> ' + $note) }
}

$stubNames = @('onHit','reset')          # SpriteAnimator 里的空实现
$ratioVars = @()

foreach ($f in $files) {
    $rawAll = Get-Content -LiteralPath $f.FullName -Raw
    $isBoss = $rawAll -match 'class\s+\w+\s*\r?\n?\s*extends\s+Boss\b'
    $lines = Get-Content -LiteralPath $f.FullName
    $method = ''
    for ($i = 0; $i -lt $lines.Count; $i++) {
        $ln = $lines[$i]
        $no = $i + 1

        # 记录当前所在方法名(粗粒度)
        if ($ln -match '^\s{4}(?:public|private|protected|static|final|\s)+[\w\.<>\[\]]+\s+(\w+)\s*\([^;]*$') {
            $method = $Matches[1]
        }

        # R1: 调用了 SpriteAnimator 的空实现桩方法 -> 永远不生效
        if ($Rule -contains 'R1' -and $ln -match '(\w+)\.(onHit)\((\d+)\)|(\w+)\.(reset)\((true|false)\)') {
            Add-Hit 'R1' $f.Name $no $ln '动画器空桩调用: onHit(n)=setDirection(n), reset(b)=setNoLoop(!b)'
        }

        # R3: 比例先除后乘(整数除法只剩 0/1) —— 只认 *Ratio 形式的比例变量
        if ($Rule -contains 'R3' -and $ln -match 'int\s+(\w*[Rr]atio\w*)\s*=\s*[\w\.]+\s*/\s*[\w\.]+\s*;') {
            $ratioVars += $Matches[1]
        }
        if ($Rule -contains 'R3') {
            foreach ($rv in $ratioVars) {
                if ($ln -match "\*\s*$rv\b|\b$rv\s*\*") {
                    Add-Hit 'R3' $f.Name $no $ln "整数比例 '$rv' 被乘到宽度上, 应先乘后除"
                    break
                }
            }
        }

        # R4: BOSS 绘制时用了定点坐标 posX/posY(<<10), 应改 drawX/drawY
        if ($Rule -contains 'R4' -and $isBoss -and $ln -match '(\.draw|drawImage|drawRegion)' -and $ln -match '\bpos[XY]\b' -and $ln -notmatch 'pos[XY]\s*>>\s*10' -and $ln -notmatch '^\s*//') {
            Add-Hit 'R4' $f.Name $no $ln 'BOSS 绘制用了定点坐标 posX/posY, 应换成 drawX/drawY'
        }

        # R5: 血量与 20/32 之类的帧数比较(反编译把基类 actionTick 混淆成 currentHp)
        if ($Rule -contains 'R5' -and $ln -match 'currentHp\s*(<|>=|>|<=)\s*(20|32)\b') {
            Add-Hit 'R5' $f.Name $no $ln '疑似把基类 actionTick(帧计数) 误移植成 currentHp, 需核对字节码'
        }

        # R6: draw*/render* 方法里调用 hasReachedTarget()(有位移副作用且条件错误)
        if ($Rule -contains 'R6' -and $method -match '^(draw|render)' -and $ln -match 'hasReachedTarget\(') {
            Add-Hit 'R6' $f.Name $no $ln "draw 方法 '$method' 里误用 hasReachedTarget(), 原版是 renderer.isFinished()"
        }

        # R7: BOSS 动画循环标志审查(本工程 setNoLoop(true)=播一次, 与原版 a(boolean) 相反)
        if ($Rule -contains 'R7' -and $isBoss -and $ln -match 'setNoLoop\((true|false)\)|setAction\([^)]*,\s*(true|false)\)') {
            Add-Hit 'R7' $f.Name $no $ln '动画循环标志: 本工程 setNoLoop(true)=播一次/false=循环, 与原版相反, 需按原版 a(boolean) 换算'
        }
    }

    # R8: 声明了但从不赋值的字段(反编译残留, 恒为 0), 用它做判断/坐标必然出错
    if ($Rule -contains 'R8') {
        foreach ($m in [regex]::Matches($rawAll, '(?m)^\s*private\s+(?:static\s+)?(?:int|short|byte|boolean)\s+(\w+)\s*;')) {
            $fld = $m.Groups[1].Value
            if ($fld -eq 'serialVersionUID') { continue }
            $assign = [regex]::IsMatch($rawAll, "$fld\s*(=[^=]|\+\+|--|\+=|-=)")
            if (-not $assign) {
                $lineNo = ($rawAll.Substring(0, $m.Index) -split "`n").Count
                Add-Hit 'R8' $f.Name $lineNo ($m.Value -replace '\s+', ' ') "字段 '$fld' 从未赋值(恒为 0), 却被读取使用"
            }
        }
    }

    if ($Rule -contains 'R2') {
        $raw = Get-Content -LiteralPath $f.FullName -Raw
        foreach ($m in [regex]::Matches($raw, '(?m)^\s{4}(?:public|private|protected|static|final|[\w\.<>\[\]]|\s)+?\s(\w+)\s*\([^;{]*\)\s*\{\s*\}\s*$')) {
            $lineNo = ($raw.Substring(0, $m.Index) -split "`n").Count
            Add-Hit 'R2' $f.Name $lineNo ($m.Value -replace '\s+', ' ') "空方法体(可能是移植时留下的桩), 需对照原版确认是否该有实现"
        }
    }
}

if ($Rule -contains 'R1') {
    $report.Add('')
    $report.Add('提示: R1 的机械修法  onHit(n) -> setDirection(n);  reset(true) -> setNoLoop(false);  reset(false) -> setNoLoop(true)')
}
$report.Add('')
foreach ($k in ($counts.Keys | Sort-Object)) { $report.Add("统计 $k = $($counts[$k])") }

$report | Set-Content -LiteralPath $Out -Encoding utf8
$report | ForEach-Object { $_ }
"报告已写入: $Out"
