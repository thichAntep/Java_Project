@echo off
chcp 65001 >nul
if not exist out mkdir out
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
del sources.txt
if %errorlevel%==0 echo Build thanh cong. Chay run.bat de mo ung dung.
