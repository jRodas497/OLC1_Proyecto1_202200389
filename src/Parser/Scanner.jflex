/* 1. Package e importaciones*/
package Parser;
import java_cup.runtime.Symbol;
import java.util.ArrayList;
import Models.ErrorLexico;

import java_cup.runtime.*;

%%
/* 2. Configuraciones para el analisis (Operaciones y Declaraciones) */
%{
    // Codigo Java
    ArrayList<ErrorLexico> erroresLexicos = new ArrayList<>();
    void addErrorLexico(int linea, int columna, String lexema){
        erroresLexicos.add(new ErrorLexico(linea, columna, lexema));
    }
    public ArrayList<ErrorLexico> getErroresLexicos(){
        return erroresLexicos;
    }
%}

// Directivas
%class Scanner
%public
%cupsym Terminal
%cup
%char
%column
%full
%line
%unicode

// Constructor
%init{
    yyline = 1;
    yychar = 1;
%init}

// Expresiones regulares
WHITESPACE = [ \t\r\n]+
IDENTIFIER = [a-zA-Z][a-zA-Z0-9_]* // ID
NUMBER = [0-9]+
STRING = \"[^\"]*\"

// Comentarios
COMMENT_LINE = "//"[^\r\n]*
COMMENT_BLOCK = "/*"([^*]|"*"[^/])*"*/"
%%

/* 3. Reglas Semanticas */
// {ER} {return new Symbol(parámetros);}

// === RESERVADAS ===
"AFD"           { return new Symbol(Terminal.AFD,               yyline, yycolumn, yytext());    }
"AP"            { return new Symbol(Terminal.AP,                yyline, yycolumn, yytext());    }
"Nombre"        { return new Symbol(Terminal.NOMBRE,            yyline, yycolumn, yytext());    }
"N"             { return new Symbol(Terminal.N,                 yyline, yycolumn, yytext());    }
"T"             { return new Symbol(Terminal.T,                 yyline, yycolumn, yytext());    }
"P"             { return new Symbol(Terminal.P,                 yyline, yycolumn, yytext());    }
"I"             { return new Symbol(Terminal.I,                 yyline, yycolumn, yytext());    }
"A"             { return new Symbol(Terminal.A,                 yyline, yycolumn, yytext());    }
"Transiciones"  { return new Symbol(Terminal.TRANSICIONES,      yyline, yycolumn, yytext());    }
"Transiciones:" { return new Symbol(Terminal.TRANSICIONES,      yyline, yycolumn, yytext());    }

// === SÍMBOLOS PARA AP ===
"("             { return new Symbol(Terminal.LPAR,              yyline, yycolumn, yytext());    }
")"             { return new Symbol(Terminal.RPAR,              yyline, yycolumn, yytext());    }
"$"             { return new Symbol(Terminal.DOLLAR,            yyline, yycolumn, yytext());    }
"#"             { return new Symbol(Terminal.NUMERAL,           yyline, yycolumn, yytext());    }

// === FUNCIONES ===
"verAutomatas"  { return new Symbol(Terminal.VERAUTOMATAS,      yyline, yycolumn, yytext());    }
"desc"          { return new Symbol(Terminal.DESC,              yyline, yycolumn, yytext());    }

// === SIMBOLOS ===
"="             { return new Symbol(Terminal.IGUAL,             yyline, yycolumn, yytext());    }
"{"             { return new Symbol(Terminal.LBRACE,            yyline, yycolumn, yytext());    }
"}"             { return new Symbol(Terminal.RBRACE,            yyline, yycolumn, yytext());    }
"("             { return new Symbol(Terminal.LPAR,              yyline, yycolumn, yytext());    }
")"             { return new Symbol(Terminal.RPAR,              yyline, yycolumn, yytext());    }
"<"             { return new Symbol(Terminal.MENOR,             yyline, yycolumn, yytext());    }
">"             { return new Symbol(Terminal.MAYOR,             yyline, yycolumn, yytext());    }
"/"             { return new Symbol(Terminal.SLASH,             yyline, yycolumn, yytext());    }
","             { return new Symbol(Terminal.COMA,              yyline, yycolumn, yytext());    }
";"             { return new Symbol(Terminal.PYC,               yyline, yycolumn, yytext());    }
":"             { return new Symbol(Terminal.DP,                yyline, yycolumn, yytext());    }
"|"             { return new Symbol(Terminal.PIPE,              yyline, yycolumn, yytext());    }
"->"            { return new Symbol(Terminal.ARROW,             yyline, yycolumn, yytext());    }
"\""            { return new Symbol(Terminal.COM,               yyline, yycolumn, yytext());    }

// === IDENTIFICADORES Y VALORES ===    
{STRING}        { return new Symbol(Terminal.STRING,            yyline, yycolumn, yytext());    }
{IDENTIFIER}    { return new Symbol(Terminal.IDENTIFIER,        yyline, yycolumn, yytext());    }
{NUMBER}        { return new Symbol(Terminal.NUMBER,            yyline, yycolumn, yytext());    }

// Espacios en blanco y comentarios (ignorar)
{WHITESPACE}    { /* ignorar */                                                             }
{COMMENT_LINE}  { /* ignorar comentario de línea */                                         }
{COMMENT_BLOCK} { /* ignorar comentario de bloque */                                        }

// Cualquier otro carácter (error)
.               {addErrorLexico(                            yyline, yychar, yytext());      }
