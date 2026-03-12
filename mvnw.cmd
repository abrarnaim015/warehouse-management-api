@ECHO OFF
SETLOCAL

SET BASE_DIR=%~dp0
SET WRAPPER_JAR=%BASE_DIR%.mvn\wrapper\maven-wrapper.jar

IF NOT EXIST "%WRAPPER_JAR%" (
  ECHO maven-wrapper.jar not found, downloading...
  IF EXIST "%BASE_DIR%.mvn\wrapper\MavenWrapperDownloader.java" (
    pushd "%BASE_DIR%"
    javac ".mvn\wrapper\MavenWrapperDownloader.java"
    java -cp ".mvn\wrapper" MavenWrapperDownloader "%BASE_DIR%"
    popd
  ) ELSE (
    ECHO Missing .mvn\wrapper\MavenWrapperDownloader.java
    EXIT /B 1
  )
)

IF NOT "%JAVA_HOME%"=="" (
  SET JAVA_EXE=%JAVA_HOME%\bin\java.exe
) ELSE (
  SET JAVA_EXE=java
)

"%JAVA_EXE%" -classpath "%WRAPPER_JAR%" %MAVEN_OPTS% org.apache.maven.wrapper.MavenWrapperMain %*
ENDLOCAL
