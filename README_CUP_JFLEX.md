# Configuración de CUP y JFlex

## Pasos para configurar las librerías:

### 1. Descargar librerías

**CUP (Constructor of Useful Parsers):**
- Ir a: http://www2.cs.tum.edu/projects/cup/
- Descargar: `java-cup-11b.jar`
- Colocar en: `lib/java-cup-11b.jar`

**JFlex (Java Lexical Analyzer Generator):**
- Ir a: https://jflex.de/download.html
- Descargar: `jflex-full-1.9.1.jar` (o la versión más reciente)
- Colocar en: `lib/jflex-full-1.9.1.jar`

### 2. Estructura del proyecto

```
OLC1_Proyecto1_202200389/
├── lib/
│   ├── java-cup-11b.jar
│   └── jflex-full-1.9.1.jar
├── src/
│   ├── Models/
│   │   ├── AFD.java
│   │   ├── TransicionAFD.java
│   │   ├── ListaEnlazadaTransiciones.java
│   │   ├── NodoTransicion.java
│   │   ├── ProcesadorTransiciones.java
│   │   └── Errores.java
│   ├── Parser/
│   │   ├── lexer.flex
│   │   └── parser.cup
│   └── Main.java
├── Inputs/
│   ├── afd_ejemplo.txt
│   ├── afd_con_errores.txt
│   └── afd_errores_validacion.txt
└── compile.bat
```

### 3. Compilación

1. Asegúrate de tener las librerías en la carpeta `lib/`
2. Ejecuta: `compile.bat`
3. O manualmente:
   ```cmd
   java -cp lib/jflex-full-1.9.1.jar jflex.Main src/Parser/lexer.flex
   java -cp lib/java-cup-11b.jar java_cup.Main -destdir src/Parser -parser Parser -symbols sym src/Parser/parser.cup
   javac -cp "lib/*;." -d . src/Models/*.java src/Parser/*.java src/*.java
   ```

### 4. Ejecución

```cmd
java -cp "lib/*;." Main
```

## Archivos generados por CUP y JFlex:

- `src/Parser/Lexer.java` - Analizador léxico generado por JFlex
- `src/Parser/Parser.java` - Analizador sintáctico generado por CUP
- `src/Parser/sym.java` - Símbolos de tokens generados por CUP
