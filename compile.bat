@echo off
echo Compilando analizador lexico y sintactico...

echo.
echo === Generando analizador lexico con JFlex ===
java -cp lib/jflex-full-1.7.0.jar jflex.Main src/Parser/lexer.flex

echo.
echo === Generando analizador sintactico con CUP ===
java -cp lib/java-cup-11b.jar java_cup.Main -destdir src/Parser -parser Parser -symbols sym src/Parser/parser.cup

echo.
echo === Compilando clases Java ===
javac -cp "lib/*;." -d bin src/Models/*.java src/Parser/*.java src/*.java

echo.
echo Compilacion completada.
pause