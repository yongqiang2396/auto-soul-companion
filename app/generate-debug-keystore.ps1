# Generate debug.keystore for Android debug builds
# Run this script in PowerShell from the app directory

$keystorePath = "debug.keystore"
$alias = "androiddebugkey"
$storePass = "android"
$keyPass = "android"
$dname = "CN=Android Debug,O=Android,C=US"
$validity = 10000

if (Test-Path $keystorePath) {
    Write-Host "debug.keystore already exists at $keystorePath"
    exit 0
}

Write-Host "Generating debug.keystore..."

keytool -genkeypair `
    -v `
    -keystore $keystorePath `
    -alias $alias `
    -keyalg RSA `
    -keysize 2048 `
    -validity $validity `
    -storepass $storePass `
    -keypass $keyPass `
    -dname $dname

if ($LASTEXITCODE -eq 0) {
    Write-Host "Successfully generated debug.keystore at $keystorePath"
} else {
    Write-Error "Failed to generate debug.keystore"
    exit 1
}