# Запуск TempoGrid (Windows)
if (-not $env:JAVA_HOME) {
    $candidates = @(
        "C:\Program Files\Java\jdk-17",
        "C:\Program Files\Java\jdk-21"
    )
    foreach ($path in $candidates) {
        if (Test-Path $path) {
            $env:JAVA_HOME = $path
            break
        }
    }
}
if (-not $env:JAVA_HOME) {
    Write-Error "Встановіть JDK 17+ і змінну JAVA_HOME"
    exit 1
}
Set-Location $PSScriptRoot\..
.\mvnw.cmd spring-boot:run