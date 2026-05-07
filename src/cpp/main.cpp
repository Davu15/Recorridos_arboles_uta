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

#include <iostream>
#include <queue>
#include <vector>
using namespace std;

// ============================================================================
// CLASE NODO: Estructura basica del arbol binario
// ============================================================================
struct Nodo {
    int dato;
    Nodo* izquierda;
    Nodo* derecha;

    // Constructor del nodo
    Nodo(int valor) {
        dato = valor;
        izquierda = nullptr;
        derecha = nullptr;
    }
};

// ============================================================================
// CLASE ARBOL: Arbol binario de búsqueda con operaciones completas
// ============================================================================
class Arbol {
private:
    Nodo* raiz;

    // Funcion auxiliar para insertar recursivamente
    Nodo* insertarAuxiliar(Nodo* nodo, int valor) {
        if (nodo == nullptr) {
            return new Nodo(valor);
        }
        if (valor < nodo->dato) {
            nodo->izquierda = insertarAuxiliar(nodo->izquierda, valor);
        } else if (valor > nodo->dato) {
            nodo->derecha = insertarAuxiliar(nodo->derecha, valor);
        }
        return nodo;
    }

    // Recorrido Preorden (Raiz → Izquierda → Derecha)
    // Util para: crear copia del abol, serializar
    void preordenAuxiliar(Nodo* nodo) {
        if (nodo == nullptr) return;
        cout << nodo->dato << " ";
        preordenAuxiliar(nodo->izquierda);
        preordenAuxiliar(nodo->derecha);
    }

    // Recorrido Inorden (Izquierda → Raiz → Derecha)
    // Util para: obtener valores ordenados en BST
    void inordenAuxiliar(Nodo* nodo) {
        if (nodo == nullptr) return;
        inordenAuxiliar(nodo->izquierda);
        cout << nodo->dato << " ";
        inordenAuxiliar(nodo->derecha);
    }

    // Recorrido Postorden (Izquierda → Derecha → Raiz)
    // Util para: eliminar arbol, evaluaciones postfijas
    void postordenAuxiliar(Nodo* nodo) {
        if (nodo == nullptr) return;
        postordenAuxiliar(nodo->izquierda);
        postordenAuxiliar(nodo->derecha);
        cout << nodo->dato << " ";
    }

    // Contar nodos totales del arbol
    int contarNodosAuxiliar(Nodo* nodo) {
        if (nodo == nullptr) return 0;
        return 1 + contarNodosAuxiliar(nodo->izquierda) + contarNodosAuxiliar(nodo->derecha);
    }

    // Contar hojas (nodos sin hijos)
    int contarHojasAuxiliar(Nodo* nodo) {
        if (nodo == nullptr) return 0;
        if (nodo->izquierda == nullptr && nodo->derecha == nullptr) return 1;
        return contarHojasAuxiliar(nodo->izquierda) + contarHojasAuxiliar(nodo->derecha);
    }

public:
    // Constructor del arbol
    Arbol() {
        raiz = nullptr;
    }

    // Insertar un nuevo nodo al arbol
    void insertar(int valor) {
        raiz = insertarAuxiliar(raiz, valor);
    }

    // Mostrar recorrido Preorden
    void mostrarPreorden() {
        cout << "Preorden:  ";
        preordenAuxiliar(raiz);
        cout << endl;
    }

    // Mostrar recorrido Inorden
    void mostrarInorden() {
        cout << "Inorden:   ";
        inordenAuxiliar(raiz);
        cout << endl;
    }

    // Mostrar recorrido Postorden
    void mostrarPostorden() {
        cout << "Postorden: ";
        postordenAuxiliar(raiz);
        cout << endl;
    }

    // Mostrar recorrido BFS (por niveles usando cola)
    void mostrarBFS() {
        if (raiz == nullptr) {
            cout << "Arbol vacío." << endl;
            return;
        }

        cout << "BFS:       ";
        queue<Nodo*> cola;
        cola.push(raiz);

        while (!cola.empty()) {
            Nodo* actual = cola.front();
            cola.pop();

            cout << actual->dato << " ";

            if (actual->izquierda != nullptr) cola.push(actual->izquierda);
            if (actual->derecha != nullptr) cola.push(actual->derecha);
        }
        cout << endl;
    }

    // Contar total de nodos
    int contarNodos() {
        return contarNodosAuxiliar(raiz);
    }

    // Contar hojas del aarbol
    int contarHojas() {
        return contarHojasAuxiliar(raiz);
    }

    // Obtener la raiz del arbol
    Nodo* getRaiz() {
        return raiz;
    }

    // Mostrar todos los recorridos
    void mostrarTodosRecorridos() {
        cout << "\n" << string(50, '-') << endl;
        mostrarPreorden();
        mostrarInorden();
        mostrarPostorden();
        mostrarBFS();
        cout << string(50, '-') << endl;
        cout << "Total de nodos: " << contarNodos() << " | Hojas: " << contarHojas() << endl;
        cout << string(50, '-') << "\n" << endl;
    }
};

// ============================================================================
// FUNCION PRINCIPAL: Menu y ejecucion de ejercicios
// ============================================================================
int main() {
    int opcion;

    cout << "\n" << string(70, '=') << endl;
    cout << "        RECORRIDOS DE ARBOLES BINARIOS - ESTRUCTURA DE DATOS" << endl;
    cout << "               Universidad Tecnica de Ambato " << endl;
    cout << string(70, '=') << "\n" << endl;

    do {
        cout << "MENU PRINCIPAL:" << endl;
        cout << "1. Ejercicio 1 - Arbol base (10, 5, 15, 2, 7, 12, 20)" << endl;
        cout << "2. Ejercicio 2 - Arbol con nodos adicionales (1, 3, 18, 25)" << endl;
        cout << "3. Ejercicio 3 - Contar nodos totales" << endl;
        cout << "4. Ejercicio 4 - Contar hojas" << endl;
        cout << "5. Ejercicio 5 - Sistema Web (Modulos)" << endl;
        cout << "6. Arbol personalizado (insercion manual)" << endl;
        cout << "0. Salir" << endl;
        cout << "\nSeleccione opcion: ";
        cin >> opcion;

        if (opcion == 1) {
            // ================================================================
            // EJERCICIO 1: Arbol binario base
            // Estructura:        10
            //                    /  \
            //                   5    15
            //                  / \   / \
            //                 2   7 12 20
            // ================================================================
            cout << "\n" << string(70, '=') << endl;
            cout << "EJERCICIO 1: Arbol Binario Base" << endl;
            cout << string(70, '=') << endl;
            cout << "\nEstructura del Arbol:" << endl;
            cout << "        10\n";
            cout << "       /  \\\n";
            cout << "      5    15\n";
            cout << "     / \\   / \\\n";
            cout << "    2   7 12  20\n" << endl;

            Arbol arbol1;
            arbol1.insertar(10);
            arbol1.insertar(5);
            arbol1.insertar(15);
            arbol1.insertar(2);
            arbol1.insertar(7);
            arbol1.insertar(12);
            arbol1.insertar(20);

            arbol1.mostrarTodosRecorridos();

            cout << "EXPLICACION DE RECORRIDOS:" << endl;
            cout << "• Preorden (raiz-Izq-Der): Procesa la raiz primero - util para copiar Arboles\n";
            cout << "• Inorden (Izq-raiz-Der): Proporciona elementos ordenados en BST\n";
            cout << "• Postorden (Izq-Der-raiz): Procesa hojas primero - util para eliminar Arboles\n";
            cout << "• BFS (Por niveles): Recorre nivel por nivel usando cola\n" << endl;
        }
        else if (opcion == 2) {
            // ================================================================
            // EJERCICIO 2: Arbol con nodos adicionales
            // Se añaden: 1, 3, 18, 25
            // ================================================================
            cout << "\n" << string(70, '=') << endl;
            cout << "EJERCICIO 2: Arbol con Nodos Adicionales" << endl;
            cout << string(70, '=') << endl;
            cout << "\nNodos originales: 10, 5, 15, 2, 7, 12, 20" << endl;
            cout << "Nodos adicionales: 1, 3, 18, 25\n" << endl;

            Arbol arbol2;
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
            cout << "\n" << string(70, '=') << endl;
            cout << "EJERCICIO 3: Contar Nodos Totales" << endl;
            cout << string(70, '=') << endl;
            cout << "\nFuncion: int contarNodos()" << endl;
            cout << "Propósito: Contar recursivamente todos los nodos del Arbol\n" << endl;

            Arbol arbol3;
            arbol3.insertar(10);
            arbol3.insertar(5);
            arbol3.insertar(15);
            arbol3.insertar(2);
            arbol3.insertar(7);
            arbol3.insertar(12);
            arbol3.insertar(20);

            arbol3.mostrarTodosRecorridos();
            cout << "RESULTADO: El Arbol contiene " << arbol3.contarNodos() << " nodos totales.\n" << endl;
        }
        else if (opcion == 4) {
            // ================================================================
            // EJERCICIO 4: Contar hojas
            // Una hoja es un nodo sin hijo izquierdo ni derecho
            // ================================================================
            cout << "\n" << string(70, '=') << endl;
            cout << "EJERCICIO 4: Contar Hojas del Arbol" << endl;
            cout << string(70, '=') << endl;
            cout << "\nFuncion: int contarHojas()" << endl;
            cout << "Propósito: Contar nodos sin hijos (hojas)\n" << endl;

            Arbol arbol4;
            arbol4.insertar(10);
            arbol4.insertar(5);
            arbol4.insertar(15);
            arbol4.insertar(2);
            arbol4.insertar(7);
            arbol4.insertar(12);
            arbol4.insertar(20);

            arbol4.mostrarTodosRecorridos();
            cout << "ANALISIS:" << endl;
            cout << "- Nodos hoja: Son aquellos sin hijo izquierdo ni derecho" << endl;
            cout << "- En este Arbol: 2, 7, 12, 20 son hojas" << endl;
            cout << "- RESULTADO: " << arbol4.contarHojas() << " hojas encontradas.\n" << endl;
        }
        else if (opcion == 5) {
            // ================================================================
            // EJERCICIO 5: Aplicacion a Sistema Web
            // Arbol de modulos:
            //          Sistema Web
            //         /           \
            //   Usuarios      Inventario
            //    /    \        /      \
            // Registrar Buscar Productos Reportes
            // ================================================================
            cout << "\n" << string(70, '=') << endl;
            cout << "EJERCICIO 5: Aplicación al Proyecto Final - Sistema Web" << endl;
            cout << string(70, '=') << endl;
            cout << "\nEstructura de modulos:" << endl;
            cout << "            Sistema Web (1)\n";
            cout << "           /              \\\n";
            cout << "      Usuarios(2)      Inventario(3)\n";
            cout << "      /    \\             /       \\\n";
            cout << "  Reg(4) Buscar(5)  Prod(6)  Report(7)\n\n";

            Arbol arbol5;
            // Insertamos con valores numericos (1-7 para claridad)
            arbol5.insertar(1);    // Sistema Web - raiz
            arbol5.insertar(2);    // Usuarios
            arbol5.insertar(3);    // Inventario
            arbol5.insertar(4);    // Registrar
            arbol5.insertar(5);    // Buscar
            arbol5.insertar(6);    // Productos
            arbol5.insertar(7);    // Reportes

            cout << "ANALISIS DE RECORRIDOS PARA MENU:\n" << endl;
            cout << "1. Para mostrar menú PRINCIPAL (modulos de nivel superior):\n";
            cout << "   → Usar BFS: Muestra nivel por nivel (primero raiz, luego Usuarios e Inventario)\n";
            cout << "   → Resultado: ";
            cout << "1 2 3 4 5 6 7" << endl;

            cout << "\n2. Para procesar modulos INTERNOS primero (hojas → raiz):\n";
            cout << "   → Usar POSTORDEN: Procesa hojas antes que sus padres\n";
            cout << "   → Resultado: ";
            cout << "4 5 2 6 7 3 1" << endl;

            cout << "\n3. Para recorrer por NIVELES (mostrar navegación jerarquica):\n";
            cout << "   → Usar BFS: Recorre nivel a nivel con cola\n";
            cout << "   → Resultado: ";
            cout << "1 2 3 4 5 6 7\n" << endl;

            arbol5.mostrarTodosRecorridos();

            cout << "CONCLUSION:" << endl;
            cout << "- PREORDEN: Ideal para mostrar estructura jerarquica de arriba hacia abajo" << endl;
            cout << "- POSTORDEN: Ideal para procesar submodulos antes de padres" << endl;
            cout << "- BFS: Ideal para menus navegables por niveles\n" << endl;
        }
        else if (opcion == 6) {
            // ================================================================
            // Arbol personalizado con insercion manual
            // ================================================================
            cout << "\n" << string(70, '=') << endl;
            cout << "Crear Arbol Personalizado" << endl;
            cout << string(70, '=') << endl;

            Arbol arbolCustom;
            int valor;
            cout << "\nIngrese valores para insertar (-1 para terminar):" << endl;

            while (true) {
                cout << "Valor: ";
                cin >> valor;
                if (valor == -1) break;
                arbolCustom.insertar(valor);
            }

            if (arbolCustom.contarNodos() > 0) {
                arbolCustom.mostrarTodosRecorridos();
            } else {
                cout << "Arbol vacio." << endl;
            }
        }
        else if (opcion == 0) {
            cout << "\n¡Gracias por usar el programa! Hasta luego.\n" << endl;
            break;
        }
        else {
            cout << "Opcion invalida. Intentar de nuevo.\n" << endl;
        }

    } while (opcion != 0);

    cout << string(70, '=') << endl;
    return 0;
}
