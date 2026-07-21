@REM Maven Wrapper script for Windows
@REM Licensed to the Apache Software Foundation (ASF)
@echo off

@setlocal

set MAVEN_PROJECTBASEDIR=%~dp0
set MAVEN_WRAPPERJAR=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar
set MAVEN_WRAPPER_PROPERTIES=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties

@REM Determine Java command
if defined JAVA_HOME (
    set JAVACMD=%JAVA_HOME%\bin\java.exe
) else (
    set JAVACMD=java.exe
)

@REM Verify Java is available
"%JAVACMD%" -version >NUL 2>&1
if %ERRORLEVEL% neq 0 (
    echo Error: JAVA_HOME is not set and 'java' is not available in PATH. >&2
    exit /b 1
)

@REM If wrapper jar exists, use it
if exist "%MAVEN_WRAPPERJAR%" (
    "%JAVACMD%" %MAVEN_OPTS% -jar "%MAVEN_WRAPPERJAR%" %*
    if ERRORLEVEL 1 goto error
    goto end
)

@REM Fallback: try to use mvn directly
where mvn >NUL 2>&1
if %ERRORLEVEL% equ 0 (
    mvn %*
    if ERRORLEVEL 1 goto error
    goto end
)

echo Error: Cannot find Maven wrapper jar and 'mvn' is not on the PATH. >&2
echo Please run 'mvn wrapper:wrapper' or install Maven. >&2
exit /b 1

:error
exit /b 1

:end
@endlocal
