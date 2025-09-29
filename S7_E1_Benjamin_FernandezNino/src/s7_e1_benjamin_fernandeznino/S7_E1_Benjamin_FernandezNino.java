/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s7_e1_benjamin_fernandeznino;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author benja
 */
public class S7_E1_Benjamin_FernandezNino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        
        //Declarar variables
        final int FILAS = 5;
        final int COLUMNAS = 10;
        char[][] asientos = new char [FILAS][COLUMNAS];  //arreglo bidimencional (matriz), guarda el estado de los asientos, ocupado o libre.
        ArrayList<String> ventas = new ArrayList<>(); //ArrayList guarda las boletas que se van comprando, es el historial de ventas.
        int contadorBoletas = 1;
        double ingresosTotales = 0;
        
        // Inicializar asientos como libres
        for (int i = 0; i < FILAS; i++){
            for (int j = 0; j < COLUMNAS; j++){
            asientos[i][j] = 'O';
        }
    }
        int opcion;
        
        // Bucle principal del menu
        do{
            System.out.println("\n===== MENU TEATRO MORO ======");
            System.out.println("1. Venta de entradas");
            System.out.println("2. Visualizar resumen de ventas");
            System.out.println("3. Generar boletas");
            System.out.println("4. Calcular ingresos totales");
            System.out.println("5. Salir");
            
            opcion = leerEntero(tc, "selecciones opcion:");
            switch (opcion){
                case 1 -> {
                    // Mostrar plano del teatro
                    System.out.println("\n****** PLANO DEL TEATRO ******");
                    for (int i = 0; i < FILAS; i++){
                        for (int j = 0; j < COLUMNAS; j++){
                            System.out.print("[" + asientos[i][j] + "]");
                        }
                        String tipoFila = switch (i){
                            case 0 -> "VIP $20000";
                            case 1, 2 -> "(Platea $15000)";
                            case 3, 4 -> "(Platea $10000)";
                            default -> "";
                        };
                        System.out.println("<- Fila" + (i + 1) + "" + tipoFila);
                        } 
                    // Seleccion de asiento
                    int fila, columna;
                    while (true){
                        fila = leerEntero(tc, "Ingrese fila (1-5): ") - 1;
                        columna = leerEntero(tc, "Ingrese columna (1-10): ") - 1;
                        
                        if (fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS){
                            if (asientos[fila][columna] == 'O'){
                                asientos[fila][columna] = 'X';
                                break;
                            } else {
                                System.out.println("Asiento ocupado, elija otro.");
                            }
                        }else{
                            System.out.println("Posicion invalida.");
                        }
                    }
                    
                    // Determinar ubicacion y costo base segun la fila
                    String ubicacion;
                    double costoBase;
                    if (fila == 0){
                        ubicacion = "VIP";
                        costoBase = 20000;
                    }else if (fila == 1 || fila == 2){
                        ubicacion = "Platea";
                        costoBase = 15000;
                    }else{
                        ubicacion = "Balcon";
                        costoBase = 10000;
                    }
                   
                    // Aplicar descuento
                    System.out.println("Seleccione el descuento:");
                    System.out.println("1. Estudiante (10%)");
                    System.out.println("2. Tercera edad (15%)");
                    System.out.println("3. Ninguno");
                    int opcionDescuento = leerEntero(tc, "Ingrese opcion: ");
                    
                    int porcentajeDescuento = 0;
                    if (opcionDescuento == 1) porcentajeDescuento = 10;
                    else if (opcionDescuento == 2) porcentajeDescuento = 15;
                    
                    // Calcular costo final
                    double costoFinal = costoBase - (costoBase * porcentajeDescuento / 100.0);
                    
                    //Guardar la venta
                    ventas.add("Boleta N: " + contadorBoletas++ +
                            " | Ubicacion: " + ubicacion +
                            " | Fila: " + (fila + 1) +
                            " | Columna: " + (columna + 1) +
                            " | Costo Final: $" + (int) costoFinal +
                            " | Descuento: " + porcentajeDescuento + "%");
                    
                    ingresosTotales += costoFinal;
                    
                    //Imprimir boleta
                    System.out.println("\n====================================");
                    System.out.println("           TEATRO MORO");
                    System.out.println("====================================");
                    System.out.println("Boleta N: " + (contadorBoletas - 1));
                    System.out.println("Ubicacion: " + ubicacion);
                    System.out.println("Fila: " +(fila + 1)+ "| Columna: " + (columna + 1));
                    System.out.println("Costo base: $" + (int) costoBase);
                    System.out.println("Descuento Aplicado: " + porcentajeDescuento + "%");
                    System.out.println("Costo Final: $" + (int) costoFinal);
                    System.out.println("====================================");
                    System.out.println("Gracias por su visita al Teatro Moro!");
                    System.out.println("====================================");
                    }
                case 2 -> { // Mostrar resumen de ventas
                    if (ventas.isEmpty()){
                        System.out.println("No hay ventas registradas.");
                    }else{
                        for(String venta : ventas){
                            System.out.println(venta);
                        }
                    }
                }
                
                case 3 -> {//Generar boletas
                    if (ventas.isEmpty()){
                        System.out.println("No hay boletas para mostrar.");
                    }else{
                        System.out.println("\n=== BOLETAS GENERADAS ===");
                        for (String venta : ventas){
                            System.out.println(venta);
                        }
                    }
                }
                case 4 -> //Mostrar ingresos
                    System.out.println("Ingresos totales: $" + (int) ingresosTotales);
                
                case 5 -> { //Salir
                    System.out.println("Gracias por usar el sistema.");
                }
                default -> System.out.println("Opcion invalida."); 
            }
        }while (opcion!= 5);
        tc.close();
        }
    
    // Metodo auxiliar para solo leer enteros y evitar errores
    private static int leerEntero(Scanner tc, String mensaje) {
        while (true){
            try{
                System.out.println(mensaje);
                return tc.nextInt();
            } catch (InputMismatchException e){
                System.out.println("Error: debe ingresar un numero entero.");
                        tc.next();
           
            }
        }
    }
}

