package Generadores;

public class GParser {
    public static void main(String[] args) {
        try {
            java_cup.Main.main(
                new String[] {
                    "-destdir",
                    "src/Parser",
                    "-symbols",
                    "Terminal",
                    "-parser",
                    "Parser",
                    "src/Parser/Parser.cup"
                });
        } catch (Exception e) {
            System.out.println("Error generando parser: " + e);
        }
    }
}