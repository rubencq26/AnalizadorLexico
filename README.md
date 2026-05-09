
# Analizador Sintáctico (Parser)

Este proyecto ilustra el funcionamiento de un **Analizador Sintáctico**, el segundo componente fundamental en la construcción de un compilador o intérprete de lenguajes de programación.

## 📖 ¿Qué es un Analizador Sintáctico?

El Analizador Sintáctico, también conocido como **Parser**, es la fase que recibe la secuencia de tokens generada por el Analizador Léxico (Scanner) y verifica que dicha secuencia siga las reglas gramaticales definidas por el lenguaje.

Mientras que el analizador léxico se ocupa de la "ortografía" (¿existe esta palabra?), el sintáctico se ocupa de la "gramática" (¿está esta frase bien construida?).

## 🚀 ¿Para qué sirve?

1. **Validación Estructural:** Comprueba que las sentencias tengan sentido (ej: que un `if` tenga su correspondiente condición y cuerpo).
2. **Construcción del AST:** Genera un **Árbol de Sintaxis Abstracta (AST)**, una estructura jerárquica que representa la lógica del programa de forma que la computadora pueda entenderla.
3. **Reporte de Errores:** Identifica fallos como paréntesis sin cerrar o asignaciones invertidas (ej: `10 = x;`).

## ⚙️ ¿Cómo funciona?

El Parser utiliza una **Gramática Independiente del Contexto (GIC)**, que suele definirse mediante la notación BNF (Backus-Naur Form).

En nuestro ejemplo de "Asignaciones Matemáticas", la regla sería:

* `<Asignacion> ::= <ID> "=" <Expresion> ";"`
* `<Expresion> ::= <NUM> | <ID>`

El Parser consume los tokens uno a uno. Si el token actual no coincide con lo que la gramática espera, lanza un **Error Sintáctico**.

---

## 🤖 El Autómata: Autómata a Pila (Pushdown Automaton)

A diferencia del Analizador Léxico (que usa un Autómata Finito), el Analizador Sintáctico utiliza un **Autómata a Pila**.

### Definición Formal ($M$):

Un autómata a pila se define por la 7-tupla $M = (Q, \Sigma, \Gamma, \delta, q_0, Z_0, F)$:

* **$Q$**: Conjunto de estados (ej: buscando ID, esperando igual, esperando valor).
* **$\Sigma$**: Alfabeto de entrada (nuestro `enum TipoToken`: `ID`, `NUM`, `OP_ASIG`, `PC`).
* **$\Gamma$**: Alfabeto de la pila (símbolos que guardamos para recordar dónde estamos en estructuras anidadas).
* **$\delta$**: Función de transición (basada en el token actual y el tope de la pila).
* **$q_0$**: Estado inicial.
* **$Z_0$**: Símbolo inicial de la pila.
* **$F$**: Estados de aceptación (donde la sentencia es válida).

**¿Por qué una pila?** Porque necesitamos memoria para manejar estructuras que se abren y cierran (como los paréntesis o las llaves `{ }`), algo que un autómata simple no puede hacer.

---

## 💻 Ejemplo en Concreto

Para el código de entrada: `posicion = 100 ;`

1. **Entrada Léxica:** `[ID: "posicion", OP_ASIG: "=", NUM: "100", PUNTO_COMA: ";"]`
2. **Proceso Sintáctico:**
* ¿Viene un `ID`? **Sí** (pila: `[Asignación]`).
* ¿Viene un `OP_ASIG`? **Sí**.
* ¿Viene un `NUM` o `ID`? **Sí** (es un `NUM`).
* ¿Viene un `PUNTO_COMA`? **Sí**.


3. **Resultado:** `SENTENCIA VÁLIDA`.



