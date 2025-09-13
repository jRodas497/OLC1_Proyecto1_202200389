## Gramática en BNF (Backus-Naur Form)

```bnf
<programa> ::= <lista_instrucciones>

<lista_instrucciones> ::= <lista_instrucciones> <instruccion>
					  | ε

<instruccion> ::= <afd>
			  | <ap>
			  | <funcion_ver_automatas>
			  | <funcion_desc>
			  | <funcion_ejecutar_cadena>

# Definición de un AFD
<afd> ::= '<' 'AFD' <nombre_automata> '>'
		  'N' '=' '{' <conjunto_estados> '}' ';'
		  'T' '=' '{' <conjunto_alfabeto> '}' ';'
		  'I' '=' '{' <estado_inicial> '}' ';'
		  'A' '=' '{' <estados_aceptacion> '}' ';'
		  'TRANSICIONES' <transiciones_afd> '<' '/' 'AFD' '>'

<nombre_automata> ::= 'NOMBRE' '=' '"' <identificador> '"'
<conjunto_estados> ::= <elementos>
<conjunto_alfabeto> ::= <elementos>
<estado_inicial> ::= <elemento>
<estados_aceptacion> ::= <elementos>
<elementos> ::= <elementos> ',' <elemento>
			| <elemento>
<elemento> ::= <identificador> | <numero> | <cadena>

<transiciones_afd> ::= <transiciones_afd> <transicion_afd>
				   | <transicion_afd>
<transicion_afd> ::= <identificador> '->' <opciones_transicion_afd> ';'
<opciones_transicion_afd> ::= <opciones_transicion_afd> '|' <elemento> ',' <elemento>
						  | <elemento> ',' <elemento>

# Definición de un AP
<ap> ::= '<' 'AP' <nombre_automata> '>'
		 'N' '=' '{' <conjunto_estados> '}' ';'
		 'T' '=' '{' <conjunto_alfabeto> '}' ';'
		 'P' '=' '{' <conjunto_pila> '}' ';'
		 'I' '=' '{' <estado_inicial> '}' ';'
		 'A' '=' '{' <estados_aceptacion> '}' ';'
		 'TRANSICIONES' <transiciones_pila> '<' '/' 'AP' '>'

<conjunto_pila> ::= <elementos>
<transiciones_pila> ::= <transiciones_pila> <transicion_pila>
				   | <transicion_pila>
<transicion_pila> ::= <identificador> '(' <elemento> ')' '->' '(' <elemento> ')' ',' <identificador> ':' '(' <elemento> ')' ';'
				  | <transicion_pila> '|' '(' <elemento> ')' '->' '(' <elemento> ')' ',' <identificador> ':' '(' <elemento> ')' ';'

# Funciones
<funcion_ver_automatas> ::= 'verAutomatas' '(' ')' ';'
<funcion_desc> ::= 'desc' '(' <identificador> ')' ';'
<funcion_ejecutar_cadena> ::= <identificador> '(' <cadena> ')' ';'

# Tokens básicos
<identificador> ::= /* cualquier identificador válido */
<numero> ::= /* cualquier número válido */
<cadena> ::= '"' /* cualquier texto */ '"'
```
