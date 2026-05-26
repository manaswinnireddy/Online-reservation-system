@echo off

javac -cp ".;..\lib\itextpdf-5.5.13.3.jar;C:\Users\Manaswinni\OneDrive\Documents\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" com/railway/gui/*.java com/railway/util/*.java com/railway/model/*.java com/railway/dao/*.java com/railway/main/*.java

java -cp ".;..\lib\itextpdf-5.5.13.3.jar;C:\Users\Manaswinni\OneDrive\Documents\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" com.railway.main.Main

pause