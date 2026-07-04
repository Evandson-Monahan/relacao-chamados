@echo off

:: Força o terminal a ir para a pasta onde o arquivo .bat está salvo
cd /d "%~dp0"

:: Inicia o Java e mantém a janela aberta caso ocorra algum erro interno
start "" cmd /k "java -jar relacaoChamados-0.0.1-SNAPSHOT.jar"

:: Aguarda 10 segundos para o Spring Boot subir completamente
timeout /t 5 /nobreak > nul

:: Abre o navegador no endereço do sistema
start http://localhost:8083