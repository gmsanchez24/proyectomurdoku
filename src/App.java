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
        int y=0;
        int selector;
        reiniciarTablero();
        mostrarTablero();
        do {
            System.out.println("Selecciona una acción:");
            System.out.println("    1. Colocar personaje");
            System.out.println("    2. Quitar personaje");
            selector = sc.nextInt();
            sc.nextLine();
            switch (selector) {
                case 1:
                    mostrarTablero();
                    personajesNoColocados();
                    System.out.println("----------------------------------------------------");
                    mostrarPistas();
                    System.out.println("----------------------------------------------------");
                    do {
                        System.out.println("Introduce la inicial del personaje que deseas colocar");
                        colocar = sc.next().charAt(0);
                    } while (!personajeColocado(colocar) && !personajeExiste(colocar));
                    
                    System.out.println("----------------------------------------------------");
                    do {
                       System.out.println("Introduce la fila donde deseas colocarlo");
                        x = sc.nextInt();
                        sc.nextLine();
                        if ((x-1>=0 && x-1<TAM)) {
                            System.out.println("Introduce la columna donde deseas colocarlo");
                            y = sc.nextInt();
                            sc.nextLine();
                        }else{}
                        if (limites(x, y)) {
                            if (contienePersonaje(x, y)) {
                                if (esTransitable(x, y)) {
                                    if (personajeFila(x)) {
                                        if (personajeColumna(y)) {
                                            pistasPersonajes(colocar, x, y);
                                        }
                                    }
                                }
                            }
                        }
                         
                    } while ((x<0 && x>TAM+1) || (y<0 && y>TAM+1));
                    
                    break;
                case 2:
                    if (hayPersonaje()) {
                        mostrarTablero();
                        System.out.println("----------------------------------------------------");
                        System.out.println("Personajes colocados:");
                        personajesColocados();
                        System.out.println("Introduce la inicial del personaje que deseas quitar");
                        colocar = sc.next().charAt(0);
                        if ( colocados[lugarPersonajeIntroducido(colocar)] == true) {
                            quitarPersonaje(colocar);
                            colocados[lugarPersonajeIntroducido(colocar)] = false;
                        } else{System.out.println("El personjae introducido aun no ha sido colocado.");}
                        
                    }else{System.out.println("Todavia no hay ningun personaje en el tablero.");}

                    break;
            
                default:
                    break;
            }
        } while (!finalizado());   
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

        return elemento == VACIO
            || elemento == SILLA
            || elemento == ALFOMBRA;

    }

    public static void reiniciarTablero(){
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                tablero[i][j] = simboloElemento(elementos[i][j]);
            }
        }
    }

    public static void mostrarTablero(){
        for (int i = 0; i < TAM; i++) {
            if (i==0) {
                    System.out.println("---------");
                }
                System.out.print("|");
            for (int j = 0; j < TAM; j++) {
                System.out.print(tablero[i][j]);
            }
            System.out.print("|");
            System.out.println();
            if (i==tablero.length-1) {
                    System.out.println("---------");
            }
        }
    }

    public static void personajesNoColocados(){
        System.out.println("Personajes restantes");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==false) {
                System.out.print(nombres[i] + " | ");
            }
        }
        System.out.println();
    }


     public static void personajesColocados(){
        System.out.println("Personajes colocados");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                System.out.print(nombres[i] + " | ");
            }
        }
        System.out.println();
    }


    public static boolean finalizado(){
        boolean finalizado = true;
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                finalizado = true;
            } else{ return false;}
        }
        return finalizado;
    }

    public static void mostrarPistas(){
        System.out.println("Pistas:");
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==false) {
                System.out.println(nombres[i] + ": " + pistas[i]);
            }
        }
    }

    public static boolean hayPersonaje(){
        for (int i = 0; i < colocados.length; i++) {
            if (colocados[i]==true) {
                return true;
            }
        }
        return false;
    }

    public static void quitarPersonaje(char quitar){
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (String.valueOf(tablero[i][j]).equalsIgnoreCase(String.valueOf(quitar))) {
                    tablero[i][j] = simboloElemento(elementos[i][j]);
                }
            }
        }
    }

    public static boolean contienePersonaje(int x, int y){
        boolean contienePersonaje = false;
        for (int i = 0; i < letras.length; i++) {
            if (String.valueOf(tablero[x-1][y-1]).equalsIgnoreCase(String.valueOf(letras[i]))) { 
                System.out.println("La casilla ya contiene otro personaje: " + tablero[x-1][y-1]);             
            } else{ contienePersonaje=true;}
        }
        return contienePersonaje;
    }

    public static boolean limites(int x, int y){
        if (x-1>=0 && y-1>=0 && x-1<TAM && y-1<TAM){
            return true;
        } else{System.out.println("La coordenada introducida no entra en los limites del tablero");
            return false;
        }
    }

    public static boolean personajeFila(int x){
        
        boolean personajeFila = true;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < letras.length; j++) {
                if (tablero[x-1][i]== letras[j]) {
                System.out.println("En la fila de la condenada introducida ya hay un personaje");
                return false;
                }
            } 
        }
        return personajeFila;
    }

    public static boolean personajeColumna(int y){
        
        boolean personajeColumna = true;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < letras.length; j++) {
                if (tablero[i][y-1]== letras[j]) {
                System.out.println("En la fila de la condenada introducida ya hay un personaje");
                return false;
                }
            } 
        }
        return personajeColumna;
    }

    public static int lugarPersonajeIntroducido(char letra){
        int lugarPersonaje=0;
        for (int i = 0; i < letras.length; i++) {
            if (letra==letras[i]) {
                lugarPersonaje=i;
            }
        }
        return lugarPersonaje;
    }

    public static boolean personajeColocado(char colocar){
        if (colocados[lugarPersonajeIntroducido(colocar)]==false) {
            return true;
        }else{
            System.out.println("El personaje ya ha sido colocado");
            return false;
        }
    }

    public static boolean personajeExiste(char colocar){
        for (int i = 0; i < letras.length; i++) {
            if (colocar==letras[i]) {
                return true;
            }
        }
        return false;
    }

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
                if (zonas[x - 1][y - 1] == CENADOR) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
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
                if (zonas[x - 1][y - 1] == FLORES) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }

                if (zonas[x - 1][y - 1] == ARBOL) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }

                break;

            case 'E':
                if (zonas[x - 1][y - 1] == SILLA) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }
                break;

            case 'F':
                if (zonas[x - 1][y - 1] == ESTANQUE) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                } else {
                    System.out.println("El personaje" + " " + colocar + " " + "no cumple la condición.");
                }
                break;

            case 'V':

                if (vicky() == true) {
                    tablero[x - 1][y - 1] = colocar;
                    colocados[lugarPersonajeIntroducido(colocar)] = true;
                }

                break;

            default:
                break;
        }
    }

    public static boolean vicky() {
        for (int i = 0; i < colocados.length - 1; i++) {
            if (colocados[i] = true) {
            } else {
                return false;
            }
        }
        return true;
    }
}
