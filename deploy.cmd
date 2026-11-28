@echo off
rem 部署构建产物到 AENX-0.4.2 实例（真正逻辑在 deploy.mjs）
cd /d "%~dp0"
node "deploy.mjs"
exit /b %ERRORLEVEL%
