@echo off
REM ============================================
REM Script de Build para Dungeon Infinita 1.5.2
REM ============================================
REM Este script automatiza o processo de:
REM 1. Recompilação do código MCP
REM 2. Reofuscação (reobf) das classes
REM 3. Empacotamento do mod em .zip
REM
REM REQUISITOS:
REM - Estar na raiz da pasta MCP (mcp-9.0 ou similar para 1.5.2)
REM - Ter o JDK 6 ou 7 instalado (Java 1.5.2 usa Java 6/7)
REM - Ter as pastas src/, jars/, reobf/ presentes
REM - Ter o PowerShell ou comando zip disponível
REM ============================================

echo ============================================
echo   BUILD SCRIPT - DUNGEON INFINITA 1.5.2
echo ============================================
echo.

REM Verifica se está na pasta correta
if not exist "src" (
    echo ERRO: Execute este script na raiz da pasta MCP!
    echo Deve conter as pastas 'src' e 'jars'.
    pause
    exit /b 1
)

if not exist "jars" (
    echo ERRO: Pasta 'jars' não encontrada!
    pause
    exit /b 1
)

REM Passo 1: Recompilação
echo [1/3] Recompilando código MCP...
echo -------------------------------------------
if exist "recompile.bat" (
    call recompile.bat
    if errorlevel 1 (
        echo.
        echo X ERRO NA RECOMPILAÇÃO!
        echo Verifique os logs acima para erros de compilação.
        pause
        exit /b 1
    )
) else (
    echo X recompile.bat não encontrado!
    pause
    exit /b 1
)
echo OK Recompilação concluída com sucesso!
echo.

REM Passo 2: Reofuscação
echo [2/3] Reofuscando classes (MCP ^-^> Notch Names)...
echo -------------------------------------------
if exist "reobf.bat" (
    call reobf.bat
    if errorlevel 1 (
        echo.
        echo X ERRO NA REOFUSCAÇÃO!
        echo Verifique os logs acima.
        pause
        exit /b 1
    )
) else (
    echo X reobf.bat não encontrado!
    pause
    exit /b 1
)
echo OK Reofuscação concluída!
echo.

REM Passo 3: Empacotamento
echo [3/3] Empacotando mod em .zip...
echo -------------------------------------------

REM Define nomes
set MOD_NAME=DungeonInfinita-1.5.2-v1.0
set TEMP_DIR=%TEMP%\%MOD_NAME%-build
set OUTPUT_ZIP=%MOD_NAME%.zip

REM Limpa build anterior
if exist "%TEMP_DIR%" rmdir /s /q "%TEMP_DIR%"
if exist "%OUTPUT_ZIP%" del /q "%OUTPUT_ZIP%"
mkdir "%TEMP_DIR%"

REM Copia classes reofuscadas
if exist "reobf\minecraft\com" (
    xcopy /E /I /Y "reobf\minecraft\com" "%TEMP_DIR%\com"
    echo   + Classes copiadas de reobf\minecraft\com\
) else (
    echo X Pasta reobf\minecraft\com não encontrada!
    pause
    exit /b 1
)

REM Copia texturas e assets
if exist "src\minecraft\mods\dungeoninfinita" (
    mkdir "%TEMP_DIR%\mods"
    xcopy /E /I /Y "src\minecraft\mods\dungeoninfinita" "%TEMP_DIR%\mods\dungeoninfinita"
    echo   + Texturas copiadas de src\minecraft\mods\dungeoninfinita\
) else (
    echo ! Pasta de texturas não encontrada, criando estrutura vazia...
    mkdir "%TEMP_DIR%\mods\dungeoninfinita\textures\items"
    mkdir "%TEMP_DIR%\mods\dungeoninfinita\textures\blocks"
    mkdir "%TEMP_DIR%\mods\dungeoninfinita\textures\models\armor"
    mkdir "%TEMP_DIR%\mods\dungeoninfinita\textures\mobs"
)

REM Copia mcmod.info
if exist "mcmod.info" (
    copy /Y mcmod.info "%TEMP_DIR%\"
    echo   + mcmod.info copiado
) else (
    echo X mcmod.info não encontrado na raiz do MCP!
    pause
    exit /b 1
)

REM Cria o arquivo .zip usando PowerShell (disponível no Windows 7+)
echo   Criando arquivo ZIP...
powershell -Command "Compress-Archive -Path '%TEMP_DIR%\*' -DestinationPath '%OUTPUT_ZIP%' -Force"

if exist "%OUTPUT_ZIP%" (
    echo.
    echo ============================================
    echo   OK BUILD CONCLUÍDO COM SUCESSO!
    echo ============================================
    echo.
    echo Arquivo gerado: %OUTPUT_ZIP%
    echo.
    echo INSTALAÇÃO:
    echo 1. Mova %OUTPUT_ZIP% para %%APPDATA%%\.minecraft\mods\
    echo 2. Inicie o Minecraft 1.5.2 com Forge 7.8.1.738+
    echo 3. Crie um novo mundo e seja teleportado para a Dungeon!
    echo.
    echo ESTRUTURA DO ZIP:
    echo   com\                    ^<- Classes reofuscadas
    echo   mods\dungeoninfinita\   ^<- Texturas e assets
    echo   mcmod.info              ^<- Metadados do mod
    echo.
    
    REM Limpa pasta temporária
    rmdir /s /q "%TEMP_DIR%"
) else (
    echo.
    echo X ERRO ao criar o arquivo ZIP!
    echo Verifique se o PowerShell está disponível.
    echo Alternativa: Compacte manualmente a pasta %TEMP_DIR%
    echo.
)

pause
