Add-Type -AssemblyName System.Drawing

function Create-SquareIcon {
    param (
        [string]$SourcePath,
        [string]$TargetPath,
        [int]$Size,
        [string]$BgColorHex = "#0a1f45",
        [bool]$IsRound = $false,
        [float]$PaddingRatio = 0.15
    )

    $src = [System.Drawing.Bitmap]::FromFile($SourcePath)
    $dest = New-Object System.Drawing.Bitmap($Size, $Size, [System.Drawing.Imaging.PixelFormat]::Format32bppArgb)
    $g = [System.Drawing.Graphics]::FromImage($dest)

    $g.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality

    $color = [System.Drawing.ColorTranslator]::FromHtml($BgColorHex)

    if ($IsRound) {
        $path = New-Object System.Drawing.Drawing2D.GraphicsPath
        $path.AddEllipse(0, 0, $Size, $Size)
        $brush = New-Object System.Drawing.SolidBrush($color)
        $g.FillPath($brush, $path)
        $g.SetClip($path)
    } else {
        $g.Clear($color)
    }

    # Calculate scale to fit inside with padding
    $availW = $Size * (1.0 - ($PaddingRatio * 2))
    $availH = $Size * (1.0 - ($PaddingRatio * 2))

    $scale = [Math]::Min($availW / $src.Width, $availH / $src.Height)
    $drawW = [int]($src.Width * $scale)
    $drawH = [int]($src.Height * $scale)
    $drawX = [int](($Size - $drawW) / 2)
    $drawY = [int](($Size - $drawH) / 2)

    $g.DrawImage($src, $drawX, $drawY, $drawW, $drawH)

    $g.Dispose()
    $src.Dispose()

    $dir = [System.IO.Path]::GetDirectoryName($TargetPath)
    if (-not [System.IO.Directory]::Exists($dir)) {
        [System.IO.Directory]::CreateDirectory($dir) | Out-Null
    }

    $dest.Save($TargetPath, [System.Drawing.Imaging.ImageFormat]::Png)
    $dest.Dispose()
}

$logo = "$PWD\logo.png"

# Android Launcher Icons
$densities = @(
    @{ Name = "mdpi"; Size = 48; FgSize = 108 },
    @{ Name = "hdpi"; Size = 72; FgSize = 162 },
    @{ Name = "xhdpi"; Size = 96; FgSize = 216 },
    @{ Name = "xxhdpi"; Size = 144; FgSize = 324 },
    @{ Name = "xxxhdpi"; Size = 192; FgSize = 432 }
)

foreach ($d in $densities) {
    $folder = "android\app\src\main\res\mipmap-$($d.Name)"
    Create-SquareIcon -SourcePath $logo -TargetPath "$folder\ic_launcher.png" -Size $d.Size
    Create-SquareIcon -SourcePath $logo -TargetPath "$folder\ic_launcher_round.png" -Size $d.Size -IsRound $true
    Create-SquareIcon -SourcePath $logo -TargetPath "$folder\ic_launcher_foreground.png" -Size $d.FgSize -PaddingRatio 0.25
}

# Play Store 512x512
Create-SquareIcon -SourcePath $logo -TargetPath "$PWD\jobbeku-playstore-icon-512.png" -Size 512

# iOS 1024x1024
Create-SquareIcon -SourcePath $logo -TargetPath "ios\App\App\Assets.xcassets\AppIcon.appiconset\AppIcon-512@2x.png" -Size 1024
Create-SquareIcon -SourcePath $logo -TargetPath "$PWD\jobbeku-appstore-icon-1024.png" -Size 1024

Write-Host "All icons generated successfully!"

