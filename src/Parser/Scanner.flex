/* 1. Package e importaciones*/
package Parser;
import java_cup.runtime.Symbol;
import java.util.ArrayList;
//import Clases.Errores.ErrorLexico;

import java_cup.runtime.*;

%%
/* 2. Configuraciones para el analisis (Operaciones y Declaraciones) */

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

// Método auxiliar para crear símbolos
%{
    private Symbol symbol(int type) {
        return new Symbol(type, yyline, yycolumn);
    }
    
    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
    
    private Symbol symbol(int type, int line, int column, Object value) {
        return new Symbol(type, line, column, value);
    }
%}

// Expresiones regulares
WHITESPACE = [ \t\r\n]+
IDENTIFIER = [a-zA-Z][a-zA-Z0-9_]* // ID
NUMBER = [0-9]+
DOUBLE = [0-9]+\.[0-9]+
STRING = \"[^\"]*\"

// Comentarios
COMMENT_LINE = "//"[^\r\n]*
COMMENT_BLOCK = "/*"([^*]|"*"[^/])*"*/"
%%

/* 3. Reglas Semanticas */
// {ER} {return new Symbol(parámetros);}
// === RESERVADAS ===
"AFD"           { return symbol(Terminal.AFD,               yyline, yycolumn, yytext());    }
"Nombre"        { return symbol(Terminal.NOMBRE,            yyline, yycolumn, yytext());    }
"N"             { return symbol(Terminal.N,                 yyline, yycolumn, yytext());    }
"T"             { return symbol(Terminal.T,                 yyline, yycolumn, yytext());    }
"I"             { return symbol(Terminal.I,                 yyline, yycolumn, yytext());    }
"A"             { return symbol(Terminal.A,                 yyline, yycolumn, yytext());    }
"Transiciones"  { return symbol(Terminal.TRANSICIONES,      yyline, yycolumn, yytext());    }
// === FUNCIONES ===
"verAutomatas"  { return symbol(Terminal.VERAUTOMATAS,      yyline, yycolumn, yytext());    }
"desc"          { return symbol(Terminal.DESC,              yyline, yycolumn, yytext());    }

// === SIMBOLOS === 
"="             { return symbol(Terminal.EQUALS,            yyline, yycolumn, yytext());    }
"{"             { return symbol(Terminal.LBRACE,            yyline, yycolumn, yytext());    }
"}"             { return symbol(Terminal.RBRACE,            yyline, yycolumn, yytext());    }
"("             { return symbol(Terminal.LPAREN,            yyline, yycolumn, yytext());    }
")"             { return symbol(Terminal.RPAREN,            yyline, yycolumn, yytext());    }
"<"             { return symbol(Terminal.LT,                yyline, yycolumn, yytext());    }
">"             { return symbol(Terminal.GT,                yyline, yycolumn, yytext());    }
"/"             { return symbol(Terminal.SLASH,             yyline, yycolumn, yytext());    }
","             { return symbol(Terminal.COMMA,             yyline, yycolumn, yytext());    }
";"             { return symbol(Terminal.SEMICOLON,         yyline, yycolumn, yytext());    }
"|"             { return symbol(Terminal.PIPE,              yyline, yycolumn, yytext());    }
"->"            { return symbol(Terminal.ARROW,             yyline, yycolumn, yytext());    }

// === IDENTIFICADORES Y VALORES ===    
{STRING}        { return symbol(Terminal.STRING,            yyline, yycolumn, yytext());    }
{IDENTIFIER}    { return symbol(Terminal.IDENTIFIER,        yyline, yycolumn, yytext());    }
{NUMBER}        { return symbol(Terminal.NUMBER,            yyline, yycolumn, yytext());    }

// Espacios en blanco y comentarios (ignorar)
{WHITESPACE}    { /* ignorar */ }
{COMMENT_LINE}  { /* ignorar comentario de línea */                                         }
{COMMENT_BLOCK} { /* ignorar comentario de bloque */                                        }
\n              {yychar = 1;                                                                }

// Cualquier otro carácter (error)
.               { 
    System.err.println("Carácter ilegal en línea " + (yyline+1) + ", columna " + (yycolumn+1) + ": " + yytext());
    return symbol(Terminal.ERROR);
}
