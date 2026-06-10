@ECHO OFF
SETLOCAL ENABLEEXTENSIONS

SET "BASE_DIR=%~dp0"
SET "PROPS_FILE=%BASE_DIR%.mvn\wrapper\maven-wrapper.properties"

IF NOT EXIST "%PROPS_FILE%" (
    ECHO Missing Maven wrapper properties at %PROPS_FILE% 1>&2
    EXIT /B 1
)

FOR /F "usebackq tokens=1* delims==" %%A IN ("%PROPS_FILE%") DO (
    IF /I "%%A"=="distributionUrl" SET "DISTRIBUTION_URL=%%B"
)

IF "%DISTRIBUTION_URL%"=="" (
    ECHO Missing distributionUrl in %PROPS_FILE% 1>&2
    EXIT /B 1
)

FOR %%I IN ("%DISTRIBUTION_URL%") DO SET "DIST_NAME=%%~nxI"
SET "MAVEN_DIR_NAME=%DIST_NAME:-bin.zip=%"

IF "%MAVEN_WRAPPER_CACHE%"=="" (
    SET "CACHE_DIR=%USERPROFILE%\.m2\wrapper\dists"
) ELSE (
    SET "CACHE_DIR=%MAVEN_WRAPPER_CACHE%"
)

SET "INSTALL_DIR=%CACHE_DIR%\%MAVEN_DIR_NAME%"

IF NOT EXIST "%INSTALL_DIR%\bin\mvn.cmd" (
    IF NOT EXIST "%CACHE_DIR%" MKDIR "%CACHE_DIR%"
    powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference = 'Stop'; $url = '%DISTRIBUTION_URL%'; $zip = Join-Path '%CACHE_DIR%' '%DIST_NAME%'; $tmp = Join-Path '%CACHE_DIR%' ('extract-' + [guid]::NewGuid().ToString()); Invoke-WebRequest -Uri $url -OutFile $zip; Expand-Archive -Path $zip -DestinationPath $tmp -Force; $dir = Get-ChildItem -Path $tmp -Directory | Select-Object -First 1; if (-not $dir) { throw 'Downloaded archive did not contain a Maven distribution.' }; if (Test-Path '%INSTALL_DIR%') { Remove-Item -Recurse -Force '%INSTALL_DIR%' }; Move-Item $dir.FullName '%INSTALL_DIR%'; Remove-Item -Recurse -Force $tmp"
    IF ERRORLEVEL 1 EXIT /B 1
)

where java >NUL 2>NUL
IF ERRORLEVEL 1 (
    ECHO Java 17+ is required. Install a JDK and set JAVA_HOME before running mvnw.cmd. 1>&2
    EXIT /B 1
)

CALL "%INSTALL_DIR%\bin\mvn.cmd" %*