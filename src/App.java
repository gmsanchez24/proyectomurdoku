import java.util.Scanner;

public class App {

    static final int TAM = 7;

    // Identificadores de las zonas
    static final int PICNIC = 1;
    static final int JARDIN = 2;
    static final int ESTANQUE = 3;
    static final int CENADOR = 4;

    // Identificadores de los elementos
    static final int VACIO = 0;
    static final int SILLA = 1;
    static final int ALFOMBRA = 2;
    static final int ARBOL = 3;
    static final int FLORES = 4;
    static final int PIEDRA = 5;
    static final int MESA = 6;

    static Scanner sc = new Scanner(System.in);

    // Tablero donde se colocan los personajes
    static char[][] tablero = new char[TAM][TAM];

    // Elementos fijos del escenario
    static int[][] elementos = {
        {0, 1, 1, 0, 4, 0, 4},
        {3, 2, 2, 0, 0, 0, 4},
        {0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 5, 0, 0, 3},
        {1, 0, 0, 0, 0, 0, 1},
        {0, 0, 0, 0, 0, 0, 1},
        {2, 2, 1, 0, 1, 6, 0}
    };

    // Zona a la que pertenece cada casilla
    static int[][] zonas = {
        {1, 1, 1, 1, 2, 2, 2},
        {1, 1, 1, 1, 2, 2, 2},
        {1, 1, 3, 3, 2, 2, 2},
        {1, 1, 3, 3, 3, 2, 2},
        {1, 1, 3, 3, 4, 4, 4},
        {1, 1, 1, 3, 4, 4, 4},
        {1, 1, 1, 1, 4, 4, 4}
    };

    // Datos de los personajes
    static String[] nombres = {
        "Avery", "Bruno", "Christian",
        "Daphne", "Ethan", "Fabian", "Vicky"
    };

    static char[] letras = {
        'A', 'B', 'C', 'D', 'E', 'F', 'V'
    };

    // Indica qué personajes ya están colocados
    static boolean[] colocados = new boolean[7];

    static String[] pistas = {
        "Estaba sobre una alfombra",
        "Estaba sentado en una silla en el Cenador",
        "Estaba en la Zona de picnic",
        "Estaba junto a unas flores y junto a un árbol",
        "Estaba sentado en una silla",
        "Estaba en el Estanque. Estaba al norte de Ethan",
        "Era la víctima. Estaba sola con el asesino"
    };

    public static void main(String[] args) {
        char colocar;
        int x;
        int y;
        int selector;
        boolean resuelto = false;
        reiniciarTablero();
        mostrarTablero();
        do {
            System.out.println("Selecciona una acción:");
            System.out.println("    1. Colocar personaje");
            System.out.println("    2. Quitar personaje");
            System.out.println("    3. Intentar finalizar la partida");
            System.out.println("    4. Ver mapa de zonas");
            selector = leerEntero();
            switch (selector) {
                case 1:
                    if (finalizado()) {
                        System.out.println("Todos los personajes están ya colocados.");
                        break;
                    }
                    mostrarTablero();
                    personajesNoColocados();
                    System.out.println("----------------------------------------------------");
                    mostrarPistas();
                    System.out.println("----------------------------------------------------");
                    boolean valido;
                    do {
                        System.out.println("Introduce la inicial del personaje que deseas colocar");
                        colocar = leerLetra();
                        valido = personajeExiste(colocar);
                        if (!valido) {
                            System.out.println("Ese personaje no existe.");
                        } else {
                            valido = personajeColocado(colocar);
                        }
                    } while (!valido);

                    System.out.println("----------------------------------------------------");
                    System.out.println("Introduce la fila donde deseas colocarlo");
                    x = leerEntero();
                    System.out.println("Introduce la columna donde deseas colocarlo");
                    y = leerEntero();
                    if (limites(x, y) && !contienePersonaje(x, y) && esTransitable(x, y)
                            && personajeFila(x) && personajeColumna(y)) {
                        pistasPersonajes(colocar, x, y);
                    }
                    break;

                case 2:
                    if (hayPersonaje()) {
                        mostrarTablero();
                        System.out.println("----------------------------------------------------");
                        personajesColocados();
                        System.out.println("Introduce la inicial del personaje que deseas quitar");
                        colocar = leerLetra();
                        if (personajeExiste(colocar) && colocados[lugarPersonajeIntroducido(colocar)]) {
                            quitarPersonaje(colocar);
                            colocados[lugarPersonajeIntroducido(colocar)] = false;
                        } else {
                            System.out.println("El personaje introducido no existe o aún no ha sido colocado.");
                        }
                    } else {
                        System.out.println("Todavia no hay ningun personaje en el tablero.");
                    }
                    break;

                case 3:
                    resuelto = casoResuelto();
                    break;

                case 4:
                    mostrarZonas();
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }
            mostrarTablero();
        } while (!resuelto);
    }

    // Lee un número entero por teclado, si el usuario escribe otra cosa, lo vuelve a pedir
    public static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
    }

    // Lee una letra por teclado y la devuelve en mayúscula
    public static char leerLetra() {
        String letra = sc.nextLine().trim();
        while (letra.isEmpty()) {
            System.out.println("Introduce una letra.");
            letra = sc.nextLine();
        }
        return Character.toUpperCase(letra.charAt(0));
    }

    // Devuelve el símbolo correspondiente a un elemento
    public static char simboloElemento(int elemento) {

        switch (elemento) {

            case SILLA:
                return 'S';

            case ALFOMBRA:
                return '=';

            case ARBOL:
                return 'T';

            case FLORES:
                return '*';

            case PIEDRA:
                return 'P';

            case MESA:
                return 'M';

            default:
                return '.';

        }

    }

    // Comprueba si una casilla puede ser ocupada 
    public static boolean esTransitable(int fila, int columna) {

        int elemento = elementos[fila-1][columna-1];

        boolean transitable = elemento == VACIO
            || elemento == SILLA
            || elemento == ALFOMBRA;

        if (!transitable) {
            System.out.println("La casilla contiene un elemento que no se puede ocupar.");
        }
        return transitable;

    }

    // Rellena el tablero con los símbolos de los elementos 
    public static void reiniciarTablero(){
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                tablero[i][j] = simboloElemento(elementos[i][j]);
            }
        }
    }

    // Muestra el mapa de zonas del escenario con su leyenda
    public static void mostrarZonas() {
        System.out.println("Mapa de zonas:");
        System.out.println("---------");
        for (int i = 0; i < TAM; i++) {
            System.out.print("|");
            for (int j = 0; j < TAM; j++) {
                System.out.print(zonas[i][j]);
            }
            System.out.println("|");
        }
        System.out.println("---------");
        System.out.println("1 = Zona de picnic | 2 = Jardín | 3 = Estanque | 4 = Cenador");
    }

    // Devuelve true si la fila tiene algún personaje
    public static boolean filaOcupada(int fila) {
        for (int j = 0; j < TAM; j++) {
            if (personajeExiste(tablero[fila][j])) {
                return true;
            }
        }
        return false;
    }

    // Devuelve true si la columna tiene algún personaje
    public static boolean columnaOcupada(int columna) {
        for (int i = 0; i < TAM; i++) {
            if (personajeExiste(tablero[i][columna])) {
                return true;
            }
        }
        return false;
    }

    // Muestra el tablero por consola. Las X se colocan aquí y no se guardan en la matriz
    public static void mostrarTablero(){
        for (int i = 0; i < TAM; i++) {
            if (i==0) {
                    System.out.println("---------");
                }
                System.out.print("|");
            for (int j = 0; j < TAM; j++) {
                // Se marca con X una casilla transitable (vacía, silla o alfombra) sin personaje
                // cuya fila o columna ya tiene un personaje
                int elem = elementos[i][j];
                boolean transitable = elem == VACIO || elem == SILLA || elem == ALFOMBRA;
                if (transitable && !personajeExiste(tablero[i][j]) && (filaOcupada(i) || columnaOcupada(j))) {
                    System.out.print('X');
                } else {
                    System.out.print(tablero[i][j]);
                }
            }
            System.out.print("|");
            System.out.println();
            if (i==tablero.length-1) {
                    System.out.println("---------");
            }
        }
    }

    // Muestra los nombres de los personajes que aún no están en el tablero
    public static void personajesNoColocados(){
        System.out.println("Personajes restantes");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==false) {
                System.out.print(nombres[i] + " | ");
            }
        }
        System.out.println();
    }

    // Muestra los nombres de los personajes que ya están en el tablero
    public static void personajesColocados(){
        System.out.println("Personajes colocados");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                System.out.print(nombres[i] + " | ");
            }
        }
        System.out.println();
    }

    // Devuelve true si los siete personajes están colocados
    public static boolean finalizado(){
        boolean finalizado = true;
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                finalizado = true;
            } else{ return false;}
        }
        return finalizado;
    }

    // Muestra la pista de cada personaje que aún no se ha colocado
    public static void mostrarPistas(){
        System.out.println("Pistas:");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==false) {
                System.out.println(nombres[i] + ": " + pistas[i]);
            }
        }
    }

    // Devuelve true si hay al menos un personaje colocado
    public static boolean hayPersonaje(){
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                return true;
            }
        }
        return false;
    }

    // Quita un personaje del tablero y deja en su casilla el símbolo del elemento
    public static void quitarPersonaje(char quitar){
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (String.valueOf(tablero[i][j]).equalsIgnoreCase(String.valueOf(quitar))) {
                    tablero[i][j] = simboloElemento(elementos[i][j]);
                }
            }
        }
    }

    // Devuelve true si la casilla ya tiene un personaje
    public static boolean contienePersonaje(int x, int y){
        if (personajeExiste(tablero[x-1][y-1])) {
            System.out.println("La casilla ya contiene otro personaje: " + tablero[x-1][y-1]);
            return true;
        }
        return false;
    }

    // Comprueba que las coordenadas estén dentro del tablero
    public static boolean limites(int x, int y){
        if (x-1>=0 && y-1>=0 && x-1<TAM && y-1<TAM){
            return true;
        } else{System.out.println("La coordenada introducida no entra en los limites del tablero");
            return false;
        }
    }

    // Devuelve true si la fila está libre de personajes
    public static boolean personajeFila(int x){

        boolean personajeFila = true;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < letras.length; j++) {
                if (tablero[x-1][i]== letras[j]) {
                System.out.println("En la fila introducida ya hay un personaje");
                return false;
                }
            }
        }
        return personajeFila;
    }

    // Devuelve true si la columna está libre de personajes
    public static boolean personajeColumna(int y){

        boolean personajeColumna = true;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < letras.length; j++) {
                if (tablero[i][y-1]== letras[j]) {
                System.out.println("En la columna introducida ya hay un personaje");
                return false;
                }
            }
        }
        return personajeColumna;
    }

    // Devuelve la posición de una letra en el array de personajes
    public static int lugarPersonajeIntroducido(char letra){
        int lugarPersonaje=0;
        for (int i = 0; i < letras.length; i++) {
            if (letra==letras[i]) {
                lugarPersonaje=i;
            }
        }
        return lugarPersonaje;
    }

    // Devuelve true si el personaje todavía no ha sido colocado
    public static boolean personajeColocado(char colocar){
        if (colocados[lugarPersonajeIntroducido(colocar)]==false) {
            return true;
        }else{
            System.out.println("El personaje ya ha sido colocado");
            return false;
        }
    }

    // Devuelve true si la letra corresponde a un personaje del juego
    public static boolean personajeExiste(char colocar){
        for (int i = 0; i < letras.length; i++) {
            if (colocar==letras[i]) {
                return true;
            }
        }
        return false;
    }

    // Comprueba la pista del personaje y, si se cumple, lo coloca en el tablero
    public static void pistasPersonajes(char colocar, int x, int y) {

        switch (colocar) {
            case 'A':
                if (tablero[x - 1][y - 1] == '=') {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }
                break;

            case 'B':
                if (zonas[x - 1][y - 1] == CENADOR && elementos[x - 1][y - 1] == SILLA) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición (silla en el Cenador).");
                }
                break;

            case 'C':
                if (zonas[x - 1][y - 1] == PICNIC) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }
                break;

            case 'D':
                if (estaJunto(x - 1, y - 1, FLORES) && estaJunto(x - 1, y - 1, ARBOL)) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición (junto a flores y a un árbol).");
                }
                break;

            case 'E':
                if (elementos[x - 1][y - 1] == SILLA
                        && (!colocados[5] || filaDe('F') < x)) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición (silla, y Fabian debe quedar al norte).");
                }
                break;

            case 'F':
                if (zonas[x - 1][y - 1] == ESTANQUE
                        && (!colocados[4] || x < filaDe('E'))) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición (Estanque, al norte de Ethan).");
                }
                break;

            case 'V':
                if (vicky()) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                }
                break;

            default:
                break;
        }
    }

    // Vicky solo puede colocarse cuando los otros seis personajes ya están colocados
    public static boolean vicky() {
        for (int i = 0; i < colocados.length - 1; i++) {
            if (!colocados[i]) {
                System.out.println("Vicky solo puede colocarse cuando los demás personajes estén colocados.");
                return false;
            }
        }
        return true;
    }

    // Comprueba si hay un elemento justo al lado 
    public static boolean estaJunto(int x, int y, int elemento) {
        int[] df = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nf = x + df[i];
            int nc = y + dc[i];
            if (nf >= 0 && nf < TAM && nc >= 0 && nc < TAM && elementos[nf][nc] == elemento) {
                return true;
            }
        }
        return false;
    }

    // Devuelve la fila  donde está un personaje, o -1 si no está en el tablero
    public static int filaDe(char letra) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (tablero[i][j] == letra) {
                    return i + 1;
                }
            }
        }
        return -1;
    }

    // Cuenta cuántos personajes hay dentro de una zona
    public static int personajesEnZona(int zona) {
        int total = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (zonas[i][j] == zona && personajeExiste(tablero[i][j])) {
                    total++;
                }
            }
        }
        return total;
    }

    // Devuelve la zona donde está Vicky, o -1 si no está en el tablero
    public static int zonaDeVicky() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (tablero[i][j] == 'V') {
                    return zonas[i][j];
                }
            }
        }
        return -1;
    }

    // Comprueba si el caso está resuelto (Vicky sola con otro personaje) y revela al asesino
    public static boolean casoResuelto() {
        if (!finalizado()) {
            System.out.println("Todavía no se han colocado todos los personajes.");
            return false;
        }
        int zona = zonaDeVicky();
        if (personajesEnZona(zona) != 2) {
            System.out.println("El caso no está resuelto: Vicky no está sola con otro personaje en su zona.");
            return false;
        }
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (zonas[i][j] == zona && personajeExiste(tablero[i][j]) && tablero[i][j] != 'V') {
                    System.out.println("¡Caso resuelto! El asesino es " + nombres[lugarPersonajeIntroducido(tablero[i][j])]);
                    return true;
                }
            }
        }
        return false;
    }
}