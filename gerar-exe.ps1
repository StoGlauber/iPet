Set-Location $PSScriptRoot
$app = ".\target\exe\iPet"

$jpackage = "jpackage"
if (-not (Get-Command $jpackage -ErrorAction SilentlyContinue)) {
    $jpackage = "$env:JAVA_HOME\bin\jpackage.exe"
}

.\mvnw clean javafx:jlink
if ($LASTEXITCODE -ne 0) { Write-Host "Falha no Maven"; exit 1 }

& $jpackage --type app-image --name iPet --runtime-image .\target\ipet-image --module com.ipet.ipet/com.ipet.ipet.HelloApplication --dest .\target\exe
if ($LASTEXITCODE -ne 0 -or -not (Test-Path "$app\iPet.exe")) { Write-Host "Falha no jpackage"; exit 1 }

foreach ($pasta in "dados", "fotos") {
    if (Test-Path ".\$pasta") {
        Copy-Item ".\$pasta" -Destination $app -Recurse -Force
    } else {
        Write-Host "Aviso: pasta '$pasta' nao encontrada na raiz"
    }
}

Compress-Archive -Path $app -DestinationPath .\iPet.zip -Force
Write-Host "Pronto: $PSScriptRoot\iPet.zip"
