package Models;

import java.util.*;

public class AFD {
    private String                      nombre;                     // Nombre del autómata
    private List<String>                estados;                    // N: Conjunto de estados
    private List<String>                alfabeto;                   // T: Alfabeto
    private String                      estadoInicial;              // I: Estado inicial
    private List<String>                estadosAceptacion;          // A: Estados de aceptación
    private ListaEnlazadaTransiciones   transiciones;               // Lista enlazada personalizada de transiciones

    // Constructor vacío para CUP
    public AFD() {
        this.transiciones = new ListaEnlazadaTransiciones();
    }

    // Constructor único que procesa el texto completo del AFD
    public AFD(String textoAFD) {
        // Limpiar errores previos antes de procesar nuevo AFD
        Errores.limpiarErrores();
        
        this.transiciones = new ListaEnlazadaTransiciones();
        procesarTextoAFD(textoAFD);
        
        // Verificar si hubo errores durante el procesamiento
        if (Errores.hayErrores()) {
            Errores.mostrarResumenErrores();
            // No lanzar excepción, permitir que el objeto se cree pero con errores registrados
        } else {
            validarAFDCompleto();
            if (Errores.hayErrores()) {
                Errores.mostrarResumenErrores();
            }
        }
    }
    
    // Método para procesar el texto completo del AFD
    private void procesarTextoAFD(String texto) {
        // Extraer nombre del AFD
        this.nombre = extraerNombre(texto);
        
        // Extraer conjunto de estados N = {A, B, C, D...};
        this.estados = extraerEstados(texto);
        
        // Extraer alfabeto T = {X, Y, Z...};
        this.alfabeto = extraerAlfabeto(texto);
        
        // Extraer estado inicial I = {S};
        this.estadoInicial = extraerEstadoInicial(texto);
        
        // Extraer estados de aceptación A = {B, C};
        this.estadosAceptacion = extraerEstadosAceptacion(texto);
        
        // Extraer y procesar transiciones
        String transicionesTexto = extraerTransiciones(texto);
        if (!transicionesTexto.isEmpty() && this.estados != null && this.alfabeto != null) {
            this.transiciones = ProcesadorTransiciones.procesarTransicionesConValidacion(
                transicionesTexto, this.estados, this.alfabeto);
        }
    }
    
    // Extraer nombre del AFD desde <AFD Nombre="AFD_1">
    private String extraerNombre(String texto) {
        String patron = "Nombre\\s*=\\s*[\"']([^\"']+)[\"']";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(patron);
        java.util.regex.Matcher matcher = pattern.matcher(texto);
        
        if (matcher.find()) {
            return matcher.group(1);
        }
        Errores.agregarErrorAFD("No se encontró el nombre del AFD en el formato esperado", "Extracción de nombre");
        return "AFD_SIN_NOMBRE";
    }
    
    // Extraer estados desde N = {A, B, C, S};
    private List<String> extraerEstados(String texto) {
        return extraerConjunto(texto, "N\\s*=\\s*\\{([^}]+)\\}");
    }
    
    // Extraer alfabeto desde T = {0, 1};
    private List<String> extraerAlfabeto(String texto) {
        return extraerConjunto(texto, "T\\s*=\\s*\\{([^}]+)\\}");
    }
    
    // Extraer estado inicial desde I = {S};
    private String extraerEstadoInicial(String texto) {
        List<String> inicial = extraerConjunto(texto, "I\\s*=\\s*\\{([^}]+)\\}");
        
        if (inicial.isEmpty()) {
            Errores.agregarErrorAFD("No se pudo extraer el estado inicial", "Extracción de estado inicial");
            return "";
        }
        
        if (inicial.size() != 1) {
            Errores.agregarErrorAFD("Debe haber exactamente un estado inicial, se encontraron: " + inicial.size(), 
                                   "Validación de estado inicial");
            return inicial.get(0); // Retornar el primero como fallback
        }
        
        String estadoInicialExtraido = inicial.get(0);
        
        // Verificar que el estado inicial existe en el conjunto de estados
        if (estados != null && !estados.contains(estadoInicialExtraido)) {
            Errores.agregarErrorAFD("El estado inicial '" + estadoInicialExtraido + 
                                   "' no existe en el conjunto de estados N = " + estados, 
                                   "Validación de estado inicial");
        }
        
        return estadoInicialExtraido;
    }
    
    // Extraer estados de aceptación desde A = {B, C}; | Pueden haber más de 1
    private List<String> extraerEstadosAceptacion(String texto) {
        List<String> estadosAceptacionExtraidos = extraerConjunto(texto, "A\\s*=\\s*\\{([^}]+)\\}");
        
        // Verificar que todos los estados de aceptación existen en el conjunto de estados
        if (estados != null) {
            for (String estadoAceptacion : estadosAceptacionExtraidos) {
                if (!estados.contains(estadoAceptacion)) {
                    Errores.agregarErrorAFD("El estado de aceptación '" + estadoAceptacion + 
                                           "' no existe en el conjunto de estados N = " + estados, 
                                           "Validación de estados de aceptación");
                }
            }
        }
        
        return estadosAceptacionExtraidos;
    }
    
    // Método auxiliar para extraer conjuntos {elemento1, elemento2, ...}
    private List<String> extraerConjunto(String texto, String patron) {
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(patron);
        java.util.regex.Matcher matcher = pattern.matcher(texto);
        
        if (matcher.find()) {
            String contenido = matcher.group(1);
            List<String> elementos = new ArrayList<>();
            String[] partes = contenido.split(",");
            
            for (String parte : partes) {
                String elemento = parte.trim();
                if (!elemento.isEmpty()) {
                    elementos.add(elemento);
                }
            }
            return elementos;
        }
        
        // Determinar qué tipo de conjunto se estaba buscando para el error
        String tipoConjunto = "desconocido";
        if (patron.contains("N\\s*=")) {
            tipoConjunto = "estados (N)";
        } else if (patron.contains("T\\s*=")) {
            tipoConjunto = "alfabeto (T)";
        } else if (patron.contains("I\\s*=")) {
            tipoConjunto = "estado inicial (I)";
        } else if (patron.contains("A\\s*=")) {
            tipoConjunto = "estados de aceptación (A)";
        }
        
        Errores.agregarErrorAFD("No se encontró el conjunto de " + tipoConjunto + " en el formato esperado", 
                               "Extracción de conjunto " + tipoConjunto);
        return new ArrayList<>();
    }
    
    // Extraer transiciones desde "Transiciones:" hasta el final
    private String extraerTransiciones(String texto) {
        String patron = "Transiciones:\\s*([\\s\\S]*?)(?=</AFD>|$)";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(patron);
        java.util.regex.Matcher matcher = pattern.matcher(texto);
        
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        Errores.agregarErrorAFD("No se encontraron las transiciones en el formato esperado", 
                               "Extracción de transiciones");
        return "";
    }
    
    // Validación completa del AFD después del parsing
    private void validarAFDCompleto() {
        // Validar parámetros básicos
        if (estados == null || estados.isEmpty()) {
            Errores.agregarErrorAFD("El conjunto de estados no puede estar vacío", "Validación AFD");
            return;
        }
        if (alfabeto == null || alfabeto.isEmpty()) {
            Errores.agregarErrorAFD("El alfabeto no puede estar vacío", "Validación AFD");
            return;
        }
        if (estadoInicial == null || estadoInicial.isEmpty() || !estados.contains(estadoInicial)) {
            Errores.agregarErrorAFD("El estado inicial '" + estadoInicial + "' debe pertenecer al conjunto de estados", 
                                   "Validación AFD");
        }
        if (estadosAceptacion != null && !estados.containsAll(estadosAceptacion)) {
            Errores.agregarErrorAFD("Todos los estados de aceptación deben pertenecer al conjunto de estados", 
                                   "Validación AFD");
        }
        
        // Validar que sea AFD válido (no transiciones duplicadas)
        if (transiciones != null) {
            List<TransicionAFD> listaValidacion = new ArrayList<>();
            for (TransicionAFD transicion : transiciones) {
                listaValidacion.add(transicion);
            }
            
            if (!ProcesadorTransiciones.validarAFD(listaValidacion)) {
                Errores.agregarErrorAFD("Las transiciones no corresponden a un AFD válido (posibles transiciones duplicadas)", 
                                       "Validación AFD");
            }
            
            // Validar que el estado inicial tenga al menos una transición
            boolean tieneTransicionDesdeInicial = false;
            for (TransicionAFD transicion : transiciones) {
                if (transicion.getEstadoOrigen().equals(estadoInicial)) {
                    tieneTransicionDesdeInicial = true;
                    break;
                }
            }
            if (!tieneTransicionDesdeInicial) {
                Errores.agregarErrorAFD("El estado inicial '" + estadoInicial + "' no tiene transiciones definidas", 
                                       "Validación AFD");
            }
            
            // Validar accesibilidad a estados de aceptación
            validarAccesibilidadEstadosAceptacion();
        }
    }
    
    // Validar que sea posible llegar a estados de aceptación
    private void validarAccesibilidadEstadosAceptacion() {
        Set<String> estadosAlcanzables = new HashSet<>();
        estadosAlcanzables.add(estadoInicial);
        
        boolean cambios = true;
        while (cambios) {
            cambios = false;
            for (TransicionAFD transicion : transiciones) {
                if (estadosAlcanzables.contains(transicion.getEstadoOrigen()) && 
                    !estadosAlcanzables.contains(transicion.getEstadoDestino())) {
                    estadosAlcanzables.add(transicion.getEstadoDestino());
                    cambios = true;
                }
            }
        }
        
        boolean puedeAlcanzarAceptacion = false;
        for (String estadoAceptacion : estadosAceptacion) {
            if (estadosAlcanzables.contains(estadoAceptacion)) {
                puedeAlcanzarAceptacion = true;
                break;
            }
        }
        
        if (!puedeAlcanzarAceptacion) {
            System.out.println("Advertencia: No es posible alcanzar ningún estado de aceptación desde el estado inicial.");
        }
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public List<String> getEstados() {
        return estados;
    }
    
    public List<String> getAlfabeto() {
        return alfabeto;
    }
    
    public String getEstadoInicial() {
        return estadoInicial;
    }
    
    public List<String> getEstadosAceptacion() {
        return estadosAceptacion;
    }
    
    public ListaEnlazadaTransiciones getTransiciones() {
        return transiciones;
    }

    // Métodos setter para CUP
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setEstados(List<String> estados) {
        this.estados = estados;
    }
    
    public void setAlfabeto(List<String> alfabeto) {
        this.alfabeto = alfabeto;
    }
    
    public void setEstadoInicial(String estadoInicial) {
        this.estadoInicial = estadoInicial;
    }
    
    public void setEstadosAceptacion(List<String> estadosAceptacion) {
        this.estadosAceptacion = estadosAceptacion;
    }
    
    public void setTransiciones(ListaEnlazadaTransiciones transiciones) {
        this.transiciones = transiciones;
    }

    public String formatoTransicionesAFD() {
        return transiciones.formatearParaAFD();
    }
    
    // Método info de AFD
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL AFD ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Estados: " + estados);
        System.out.println("Alfabeto: " + alfabeto);
        System.out.println("Estado inicial: " + estadoInicial);
        System.out.println("Estados de aceptación: " + estadosAceptacion);
        System.out.println("Transiciones:");
        for (TransicionAFD transicion : transiciones) {
            System.out.println("  " + transicion);
        }
    }
    
/*
    // MÉTODOS COMENTADOS - Funcionalidad redundante, se maneja desde Main.java
    
    // Método de prueba que lee AFDs desde archivos
    public static void main(String[] args) {
        // Lista de archivos a procesar
        String[] archivosAFD = {
            "Inputs/afd_ejemplo.txt",
            "Inputs/afd_con_errores.txt"
        };
        
        for (String archivo : archivosAFD) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("PROCESANDO ARCHIVO: " + archivo);
            System.out.println("=".repeat(60));
            
            try {
                String contenido = leerArchivoTexto(archivo);
                if (contenido != null && !contenido.trim().isEmpty()) {
                    AFD afd = new AFD(contenido);
                    
                    if (!Errores.hayErrores()) {
                        System.out.println("? AFD procesado exitosamente:");
                        afd.mostrarInformacion();
                    } else {
                        System.out.println("? Se encontraron errores al procesar el AFD:");
                        System.out.println("Información parcial del AFD:");
                        afd.mostrarInformacion();
                    }
                } else {
                    System.err.println("? Error: El archivo está vacío o no se pudo leer.");
                }
            } catch (Exception e) {
                System.err.println("? Error inesperado al procesar el archivo: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
*/
/*
     * Método auxiliar para leer el contenido completo de un archivo de texto
     * @param rutaArchivo La ruta del archivo a leer
     * @return El contenido del archivo como String, o null si hay error
    
    private static String leerArchivoTexto(String rutaArchivo) {
        try {
            java.nio.file.Path path = java.nio.file.Paths.get(rutaArchivo);
            return java.nio.file.Files.readString(path, java.nio.charset.StandardCharsets.UTF_8);
        } catch (java.io.IOException e) {
            System.err.println("? Error al leer el archivo '" + rutaArchivo + "': " + e.getMessage());
            return null;
        }
    }
*/
}
