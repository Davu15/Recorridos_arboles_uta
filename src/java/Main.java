/*
    =============================================================================
    PROGRAMA: Recorridos de Arboles Binarios de Busqueda (BST)
    NOMBRE: David Israel Rodriguez Jimenez
    INSTITUCIÓN: Universidad Técnica de Ambato
    ASIGNATURA: Estructura de Datos - Tercero B
    TEMA: Recorridos DFS Inorden, Preorden, Postorden y BFS
    LENGUAJE: C++
    
    DESCRIPCIÓN:
    Este programa implementa un Arbol binario de búsqueda con funcionalidad para:
    - Insertar nodos dinámicamente
    - Realizar recorridos DFS: Preorden, Inorden, Postorden
    - Realizar recorrido BFS (por niveles)
    - Contar nodos totales y hojas
    
    =============================================================================
*/

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// ============================================================================
// CLASE NODO: Estructura basica del Arbol binario
// ============================================================================
class Nodo {
    int dato;
    Nodo izquierda;
    Nodo derecha;

    // Constructor del nodo
    public Nodo(int dato) {
        this.dato = dato;
        this.izquierda = null;
        this.derecha = null;
    }
}

// ============================================================================
// CLASE ARBOL: Arbol binario de busqueda con operaciones completas
// ============================================================================
class Arbol {
    private Nodo raiz;

    // Constructor del arbol
    public Arbol() {
        this.raiz = null;
    }

    // Funcion auxiliar para insertar recursivamente
    private Nodo insertarAuxiliar(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }
        if (valor < nodo.dato) {
            nodo.izquierda = insertarAuxiliar(nodo.izquierda, valor);
        } else if (valor > nodo.dato) {
            nodo.derecha = insertarAuxiliar(nodo.derecha, valor);
        }
        return nodo;
    }

    // Recorrido Preorden (Raiz → Izquierda → Derecha)
    // Util para: crear copia del arbol, serializar
    private void preordenAuxiliar(Nodo nodo) {
        if (nodo == null) return;
        System.out.print(nodo.dato + " ");
        preordenAuxiliar(nodo.izquierda);
        preordenAuxiliar(nodo.derecha);
    }

    // Recorrido Inorden (Izquierda → Raiz → Derecha)
    // Util para: obtener valores ordenados en BST
    private void inordenAuxiliar(Nodo nodo) {
        if (nodo == null) return;
        inordenAuxiliar(nodo.izquierda);
        System.out.print(nodo.dato + " ");
        inordenAuxiliar(nodo.derecha);
    }

    // Recorrido Postorden (Izquierda → Derecha → Raiz)
    // Util para: eliminar arbol, evaluaciones postfijas
    private void postordenAuxiliar(Nodo nodo) {
        if (nodo == null) return;
        postordenAuxiliar(nodo.izquierda);
        postordenAuxiliar(nodo.derecha);
        System.out.print(nodo.dato + " ");
    }

    // Contar nodos totales del arbol
    private int contarNodosAuxiliar(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodosAuxiliar(nodo.izquierda) + contarNodosAuxiliar(nodo.derecha);
    }

    // Contar hojas (nodos sin hijos)
    private int contarHojasAuxiliar(Nodo nodo) {
        if (nodo == null) return 0;
        if (nodo.izquierda == null && nodo.derecha == null) return 1;
        return contarHojasAuxiliar(nodo.izquierda) + contarHojasAuxiliar(nodo.derecha);
    }

    // Insertar un nuevo nodo al arbol
    public void insertar(int valor) {
        raiz = insertarAuxiliar(raiz, valor);
    }

    // Mostrar recorrido Preorden
    public void mostrarPreorden() {
        System.out.print("Preorden:  ");
        preordenAuxiliar(raiz);
        System.out.println();
    }

    // Mostrar recorrido Inorden
    public void mostrarInorden() {
        System.out.print("Inorden:   ");
        inordenAuxiliar(raiz);
        System.out.println();
    }

    // Mostrar recorrido Postorden
    public void mostrarPostorden() {
        System.out.print("Postorden: ");
        postordenAuxiliar(raiz);
        System.out.println();
    }

    // Mostrar recorrido BFS (por niveles usando cola)
    public void mostrarBFS() {
        if (raiz == null) {
            System.out.println("Arbol vacío.");
            return;
        }

        System.out.print("BFS:       ");
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            System.out.print(actual.dato + " ");

            if (actual.izquierda != null) cola.add(actual.izquierda);
            if (actual.derecha != null) cola.add(actual.derecha);
        }
        System.out.println();
    }

    // Contar total de nodos
    public int contarNodos() {
        return contarNodosAuxiliar(raiz);
    }

    // Contar hojas del arbol
    public int contarHojas() {
        return contarHojasAuxiliar(raiz);
    }

    // Obtener la raiz del arbol
    public Nodo getRaiz() {
        return raiz;
    }

    // Mostrar todos los recorridos
    public void mostrarTodosRecorridos() {
        System.out.println("\n" + repetir('-', 50));
        mostrarPreorden();
        mostrarInorden();
        mostrarPostorden();
        mostrarBFS();
        System.out.println(repetir('-', 50));
        System.out.println("Total de nodos: " + contarNodos() + " | Hojas: " + contarHojas());
        System.out.println(repetir('-', 50) + "\n");
    }

    // funcion auxiliar para repetir caracteres
    private String repetir(char c, int veces) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < veces; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}

// ============================================================================
// CLASE PRINCIPAL: Menu y ejecucion de ejercicios
// ============================================================================
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("\n" + repetir('=', 70));
        System.out.println("        RECORRIDOS DE ARBOLES BINARIOS - ESTRUCTURA DE DATOS");
        System.out.println("                   Universidad Tecnica de Ambato ");
        System.out.println(repetir('=', 70) + "\n");

        do {
            System.out.println("MENU PRINCIPAL:");
            System.out.println("1. Ejercicio 1 - Arbol base (10, 5, 15, 2, 7, 12, 20)");
            System.out.println("2. Ejercicio 2 - Arbol con nodos adicionales (1, 3, 18, 25)");
            System.out.println("3. Ejercicio 3 - Contar nodos totales");
            System.out.println("4. Ejercicio 4 - Contar hojas");
            System.out.println("5. Ejercicio 5 - Sistema Web (Modulos)");
            System.out.println("6. Arbol personalizado (insercion manual)");
            System.out.println("0. Salir");
            System.out.print("\nSeleccione opcion: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                // ================================================================
                // EJERCICIO 1: Arbol binario base
                // Estructura:        10
                //                    /  \
                //                   5    15
                //                  / \   / \
                //                 2   7 12 20
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("EJERCICIO 1: Arbol Binario Base");
                System.out.println(repetir('=', 70));
                System.out.println("\nEstructura del Arbol:");
                System.out.println("        10");
                System.out.println("       /  \\");
                System.out.println("      5    15");
                System.out.println("     / \\   / \\");
                System.out.println("    2   7 12  20\n");

                Arbol arbol1 = new Arbol();
                arbol1.insertar(10);
                arbol1.insertar(5);
                arbol1.insertar(15);
                arbol1.insertar(2);
                arbol1.insertar(7);
                arbol1.insertar(12);
                arbol1.insertar(20);

                arbol1.mostrarTodosRecorridos();

                System.out.println("EXPLICACIÓN DE RECORRIDOS:");
                System.out.println("• Preorden (raiz-Izq-Der): Procesa la raiz primero - Util para copiar Arboles.");
                System.out.println("• Inorden (Izq-raiz-Der): Proporciona elementos ordenados en BST.");
                System.out.println("• Postorden (Izq-Der-raiz): Procesa hojas primero - Util para eliminar Arboles.");
                System.out.println("• BFS (Por niveles): Recorre nivel por nivel usando cola.\n");
            }
            else if (opcion == 2) {
                // ================================================================
                // EJERCICIO 2: Arbol con nodos adicionales
                // Se añaden: 1, 3, 18, 25
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("EJERCICIO 2: Arbol con Nodos Adicionales");
                System.out.println(repetir('=', 70));
                System.out.println("\nNodos originales: 10, 5, 15, 2, 7, 12, 20");
                System.out.println("Nodos adicionales: 1, 3, 18, 25\n");

                Arbol arbol2 = new Arbol();
                // Nodos originales
                arbol2.insertar(10);
                arbol2.insertar(5);
                arbol2.insertar(15);
                arbol2.insertar(2);
                arbol2.insertar(7);
                arbol2.insertar(12);
                arbol2.insertar(20);
                // Nodos adicionales
                arbol2.insertar(1);
                arbol2.insertar(3);
                arbol2.insertar(18);
                arbol2.insertar(25);

                arbol2.mostrarTodosRecorridos();
            }
            else if (opcion == 3) {
                // ================================================================
                // EJERCICIO 3: Contar nodos totales
                // Implementa funcion recursiva que cuente todos los nodos
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("EJERCICIO 3: Contar Nodos Totales");
                System.out.println(repetir('=', 70));
                System.out.println("\nfuncion: int contarNodos()");
                System.out.println("Proposito: Contar recursivamente todos los nodos del Arbol\n");

                Arbol arbol3 = new Arbol();
                arbol3.insertar(10);
                arbol3.insertar(5);
                arbol3.insertar(15);
                arbol3.insertar(2);
                arbol3.insertar(7);
                arbol3.insertar(12);
                arbol3.insertar(20);

                arbol3.mostrarTodosRecorridos();
                System.out.println("RESULTADO: El Arbol contiene " + arbol3.contarNodos() + " nodos totales.\n");
            }
            else if (opcion == 4) {
                // ================================================================
                // EJERCICIO 4: Contar hojas
                // Una hoja es un nodo sin hijo izquierdo ni derecho
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("EJERCICIO 4: Contar Hojas del Arbol");
                System.out.println(repetir('=', 70));
                System.out.println("\nfuncion: int contarHojas()");
                System.out.println("Proposito: Contar nodos sin hijos (hojas)\n");

                Arbol arbol4 = new Arbol();
                arbol4.insertar(10);
                arbol4.insertar(5);
                arbol4.insertar(15);
                arbol4.insertar(2);
                arbol4.insertar(7);
                arbol4.insertar(12);
                arbol4.insertar(20);

                arbol4.mostrarTodosRecorridos();
                System.out.println("ANALISIS:");
                System.out.println("- Nodos hoja: Son aquellos sin hijo izquierdo ni derecho");
                System.out.println("- En este Arbol: 2, 7, 12, 20 son hojas");
                System.out.println("- RESULTADO: " + arbol4.contarHojas() + " hojas encontradas.\n");
            }
            else if (opcion == 5) {
                // ================================================================
                // EJERCICIO 5: Aplicación a Sistema Web
                // Arbol de módulos:
                //          Sistema Web
                //         /           \
                //   Usuarios      Inventario
                //    /    \        /      \
                // Registrar Buscar Productos Reportes
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("EJERCICIO 5: Aplicación al Proyecto Final - Sistema Web");
                System.out.println(repetir('=', 70));
                System.out.println("\nEstructura de modulos:");
                System.out.println("            Sistema Web (1)");
                System.out.println("           /              \\");
                System.out.println("      Usuarios(2)      Inventario(3)");
                System.out.println("      /    \\             /       \\");
                System.out.println("  Reg(4) Buscar(5)  Prod(6)  Report(7)\n");

                Arbol arbol5 = new Arbol();
                // Insertamos con valores numericos (1-7 para claridad)
                arbol5.insertar(1);    // Sistema Web (raiz)
                arbol5.insertar(2);    // Usuarios
                arbol5.insertar(3);    // Inventario
                arbol5.insertar(4);    // Registrar
                arbol5.insertar(5);    // Buscar
                arbol5.insertar(6);    // Productos
                arbol5.insertar(7);    // Reportes

                System.out.println("ANALISIS DE RECORRIDOS PARA MENU:\n");
                System.out.println("1. Para mostrar menu PRINCIPAL (modulos de nivel superior):");
                System.out.println("   → Usar BFS: Muestra nivel por nivel (primero raiz, luego Usuarios e Inventario)");
                System.out.print("   → Resultado: ");
                arbol5.mostrarBFS();

                System.out.println("\n2. Para procesar modulos INTERNOS primero (hojas → raiz):");
                System.out.println("   → Usar POSTORDEN: Procesa hojas antes que sus padres");
                System.out.print("   → Resultado: ");
                arbol5.mostrarPostorden();

                System.out.println("\n3. Para recorrer por NIVELES (mostrar navegacion jerarquia):");
                System.out.println("   → Usar BFS: Recorre nivel por nivel con cola");
                System.out.print("   → Resultado: ");
                arbol5.mostrarBFS();

                System.out.println("\nCONCLUSIÓN:");
                System.out.println("- PREORDEN: Ideal para mostrar estructura jerarquia de arriba hacia abajo");
                System.out.println("- POSTORDEN: Ideal para procesar submodulos antes de padres");
                System.out.println("- BFS: Ideal para menus navegables por niveles\n");
            }
            else if (opcion == 6) {
                // ================================================================
                // Arbol personalizado con insercion manual
                // ================================================================
                System.out.println("\n" + repetir('=', 70));
                System.out.println("Crear Arbol Personalizado");
                System.out.println(repetir('=', 70));

                Arbol arbolCustom = new Arbol();
                int valor;
                System.out.println("\nIngrese valores para insertar (-1 para terminar):");

                while (true) {
                    System.out.print("Valor: ");
                    valor = scanner.nextInt();
                    if (valor == -1) break;
                    arbolCustom.insertar(valor);
                }

                if (arbolCustom.contarNodos() > 0) {
                    arbolCustom.mostrarTodosRecorridos();
                } else {
                    System.out.println("Arbol vacio.");
                }
            }
            else if (opcion == 0) {
                System.out.println("\n¡Graciass por usar el programa! Hasta luego.\n");
                break;
            }
            else {
                System.out.println("Opcioon inválida. Intentar de nuevo.\n");
            }

        } while (opcion != 0);

        System.out.println(repetir('=', 70));
        scanner.close();
    }

    // funcion auxiliar para repetir caracteres
    private static String repetir(char c, int veces) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < veces; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}
