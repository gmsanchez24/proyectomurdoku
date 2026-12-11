Murdoku: El caso del picnic

Versión simplificada del juego Murdoku hecha en Java y que se juega por consola. Se ha producido un asesinato durante un picnic: hay seis sospechosos y una víctima, y hay que reconstruir la escena para descubrir quién es el asesino.

Integrantes
- Gonzalo Morales
- Rodrigo Calero

¿En qué consiste?
    El escenario es un tablero de 7x7 dividido en cuatro zonas: Zona de picnic, Jardín, Estanque y Cenador. En él hay elementos fijos (sillas, alfombras, árboles, flores, una piedra y una mesa). Sillas y alfombras se pueden ocupar; el resto, no.

    El jugador debe colocar a los siete personajes (Avery, Bruno, Christian, Daphne, Ethan, Fabian y Vicky) en la casilla que les corresponde según su pista. Cuando todos están bien colocados, el caso se resuelve: el asesino es el único personaje que comparte zona con Vicky, la víctima.

Cómo se juega

    En cada turno se puede elegir entre:

        Colocar personaje: se escribe la inicial del personaje, y después la fila y la columna (de 1 a 7).
        Quitar personaje: para corregir una colocación anterior.
I       ntentar finalizar la partida: el programa comprueba si el caso está resuelto y, si es así, revela al asesino.

    El programa rechaza los movimientos que no son válidos y explica el motivo. Estas son las reglas:

        La casilla debe estar dentro del tablero.
        La casilla no puede tener ya otro personaje.
        La casilla debe poder ocuparse.
        No puede haber otro personaje en la misma fila ni en la misma columna.
        Cada personaje se coloca una sola vez.
        Se debe cumplir la pista del personaje.
        Vicky solo se puede colocar cuando los demás ya están colocados.

Símbolos del tablero
A, B, C, D, E, F, V	    Personajes
S	                    Silla
=	                    Alfombra
T	                    Árbol
*	                    Flores
P	                    Piedra
M	                    Mesa
.	                    Casilla vacía


Cómo ejecutarlo

    Necesitas tener instalado el JDK de Java.

    Clona o descarga el repositorio.
    Abre una terminal en la carpeta del proyecto.

    Compila el programa:
        javac App.java

    Ejecútalo:
        java App

También se puede abrir y ejecutar desde un editor como Visual Studio, Netbeans o Eclipse.
