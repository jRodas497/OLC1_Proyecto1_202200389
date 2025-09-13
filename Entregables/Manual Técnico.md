# Manual Técnico

## Información General del Proyecto

- **Nombre del Proyecto:** OLC1_Proyecto1_202200389
- **Lenguaje Principal:** Java (JDK 21)
- **Paradigma:** Orientado a Objetos
- **Carpeta principal de código fuente:** `src/`

## Herramientas y Librerías Utilizadas

- **Java CUP** (`java-cup-11b.jar`, `java-cup-11b-runtime.jar`): Generador de parser LR para Java.
- **JFlex** (`jflex-full-1.7.0.jar`): Generador de analizadores léxicos para Java.
- **Java Swing:** Para la interfaz gráfica de usuario (GUI).
- **IDE recomendado:** IntelliJ IDEA, NetBeans o VS Code con soporte Java.

## Estructura de Carpetas

- `src/Parser/` — Archivos del parser y scanner (CUP/JFlex)
- `src/Models/` — Modelos de datos (AFD, AP, Token, Errores, etc.)
- `src/Models/Abstractas/` — Clases abstractas como `Instruccion`
- `src/Gestor/` — Lógica de gestión de autómatas
- `src/Vistas/` — Interfaz gráfica principal (`MainView.java`)
- `src/Pruebas/` — Pruebas unitarias y harness (`ParserTest.java`, `ScannerTest.java`)
- `bin/` — Archivos compilados
- `lib/` — Librerías externas (CUP, JFlex)
- `Inputs/` — Archivos de entrada de prueba
- `Entregables/` — Documentación y reportes

## Proceso de Generación y Compilación

1. **Modificar gramática o reglas léxicas:**
   - Editar `src/Parser/parser.cup` (CUP) o `src/Parser/Scanner.jflex` (JFlex).
2. **Regenerar archivos:**
   - Ejecutar JFlex:
     ```
     cd src/Parser
     java -jar ../../lib/jflex-full-1.7.0.jar Scanner.jflex
     ```
   - Ejecutar CUP:
     ```
     java -jar ../../lib/java-cup-11b.jar -parser Parser -symbols Terminal parser.cup
     ```
3. **Compilar todo el proyecto:**
   - Desde la raíz del proyecto:
     ```
     javac -cp .;lib/java-cup-11b-runtime.jar src/**/*.java
     ```
4. **Ejecutar:**
   - Desde la raíz:
     ```
     java -cp .;lib/java-cup-11b-runtime.jar src.Main
     ```

## Clases y Métodos Principales

### Parser y Scanner
- **`Parser`**: Clase generada por CUP. Contiene la lógica de análisis sintáctico.
- **`Scanner`**: Clase generada por JFlex. Realiza el análisis léxico.
- **`Main.java`**: Punto de entrada principal del programa.

### Modelos
- **`AFD`**: Modelo de Autómata Finito Determinista. Métodos clave:
  - `validarAFD()`
  - `mostrarInformacion()`
  - `validarCadena(String)`
- **`AP`**: Modelo de Autómata de Pila. Métodos clave:
  - `validarAP()`
  - `mostrarInformacion()`
  - `validarCadena(String)`
- **`Token`, `Errores`, `Salida`**: Manejo de tokens, errores y salida de consola.
- **`Instruccion`**: Clase abstracta para instrucciones ejecutables diferidas.

### GUI
- **`MainView`**: Ventana principal de la aplicación. Permite cargar archivos, ejecutar análisis y ver reportes.

### Pruebas
- **`ParserTest`**: Permite probar el parser con entradas de texto.
- **`ScannerTest`**: Permite probar el scanner léxico.

## Consideraciones de Mantenimiento

- **Agregar nuevas funciones léxicas o sintácticas:** Modificar los archivos `.jflex` o `.cup` y regenerar los analizadores.
- **Agregar nuevos modelos:** Crear nuevas clases en `src/Models/` y actualizar la lógica en el parser si es necesario.
- **Actualizar la GUI:** Modificar `MainView.java`.
- **Manejo de errores:** Revisar y actualizar la clase `Salida` para mejorar la gestión y reporte de errores.
- **Documentación:** Mantener actualizados los archivos Markdown en `Entregables/`.

## Contacto y Créditos

- **Autor original:** jRodas497
- **Repositorio:** [OLC1_Proyecto1_202200389](https://github.com/jRodas497/OLC1_Proyecto1_202200389)

---
Este manual técnico debe acompañar siempre al código fuente para facilitar el mantenimiento y futuras extensiones del proyecto.
