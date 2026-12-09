if (-not $env:JAVA_HOME) { $env:JAVA_HOME = "C:\Program Files\Java\jdk-17" }
Set-Location $PSScriptRoot\..
.\mvnw.cmd -pl tempogrid-allocator spring-boot:run