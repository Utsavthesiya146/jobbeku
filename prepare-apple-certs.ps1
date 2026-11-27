# Helper script for Windows users to generate Apple Distribution CSR / P12 / Base64 for GitHub Secrets
$openssl = "C:\Program Files\Git\usr\bin\openssl.exe"
if (-not (Test-Path $openssl)) {
    Write-Host "OpenSSL not found at $openssl. Please install Git for Windows." -ForegroundColor Red
    exit 1
}

Write-Host "=====================================================" -ForegroundColor Cyan
Write-Host "  Apple Certificate & GitHub Secrets Helper (Jobbeku)" -ForegroundColor Cyan
Write-Host "=====================================================" -ForegroundColor Cyan
Write-Host "1. Generate CSR (apple_dist.csr + apple_dist.key) for Apple Developer Portal"
Write-Host "2. Convert downloaded distribution.cer -> distribution.p12 + Base64"
Write-Host "3. Convert any file (.p12 / .mobileprovision / .p8) to Base64"
$choice = Read-Host "Choose option (1, 2, or 3)"

if ($choice -eq "1") {
    $email = Read-Host "Enter your Apple Developer Email"
    & $openssl genrsa -out apple_dist.key 2048
    & $openssl req -new -key apple_dist.key -out apple_dist.csr -subj "/emailAddress=$email/CN=Jobbeku Distribution/C=IN"
    Write-Host "`nDONE! Upload 'apple_dist.csr' at developer.apple.com -> Certificates -> (+) -> Apple Distribution" -ForegroundColor Green
    Write-Host "Keep 'apple_dist.key' safe in this folder!" -ForegroundColor Yellow
}
elseif ($choice -eq "2") {
    $cerFile = Read-Host "Enter path to downloaded .cer file (e.g. distribution.cer)"
    $pass = Read-Host "Choose a password for your .p12 file"
    & $openssl x509 -in $cerFile -inform DER -out apple_dist.pem -outform PEM
    & $openssl pkcs12 -export -inkey apple_dist.key -in apple_dist.pem -out distribution.p12 -passout "pass:$pass"
    $b64 = [Convert]::ToBase64String([IO.File]::ReadAllBytes("distribution.p12"))
    Set-Content -Path "p12_base64.txt" -Value $b64
    Write-Host "`nDONE! Saved distribution.p12 and p12_base64.txt" -ForegroundColor Green
    Write-Host "Use contents of p12_base64.txt for GitHub Secret: IOS_DIST_CERT_P12_BASE64" -ForegroundColor Cyan
    Write-Host "Use your password for GitHub Secret: IOS_DIST_CERT_PASSWORD" -ForegroundColor Cyan
}
elseif ($choice -eq "3") {
    $file = Read-Host "Enter file path (.mobileprovision or .p12 or .p8)"
    $b64 = [Convert]::ToBase64String([IO.File]::ReadAllBytes($file))
    Set-Clipboard -Value $b64
    Write-Host "`nBase64 copied to your Clipboard! Paste it into GitHub Secrets." -ForegroundColor Green
}
