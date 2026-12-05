@echo off
chcp 65001 >nul
if not exist out call build.bat
java -Dfile.encoding=UTF-8 -cp "out;lib\*" Interface.frmDangNhap
