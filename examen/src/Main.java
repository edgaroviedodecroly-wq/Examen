import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos numeros deseas almacenar?");
        int [] array = new int [sc.nextInt()];


        for (int i = 0; i < array.length; i++) {
            System.out.println("Indique los numeros: ");
            int numeroInsertado = sc.nextInt();
        }


        String opcion;



        do{
            sc = new Scanner(System.in);
            System.out.println("Escoja la opcion deseada: ");
            System.out.println("a. Insertar un numero en la ultima posicion.");
            System.out.println("b. Insterar un numero en una posicion expecifica. ");
            System.out.println("c. borrar ultimo numero.");
            System.out.println("d. modificar un numero.");
            System.out.println("e. mostrar estadisticas.");
            System.out.println("f. Aumentar la colección");
            System.out.println("g. Salir del menu");
            opcion = sc.nextLine();


            switch (opcion) {
                case "a":

                    sc = new Scanner(System.in);

                   int ultimaPosicion = 0;
                    for (int i = 0; i < array.length; i++){
                        if(array[i] == ultimaPosicion ){
                            System.out.println("Inserte el numero: ");
                            sc.nextInt();
                        }

                }
                    break;

                case "b":
                    sc = new Scanner(System.in);
                    System.out.println("Introduce la posicion donde quieras insertar el valor: ");
                    int posicion = sc.nextInt();
                    System.out.println("Introduce el valor");
                    int numNuevo = sc.nextInt();

                    for(int i = 0; i < array.length; i++){
                        if(array[i] == numNuevo){
                            System.out.println("Aparece en la posicion: " +i);
                        }
                    }

                    if(posicion < array.length && posicion >= 0){
                        array[posicion] = sc.nextInt();
                    }
                    else{
                        System.out.println("No se pueden insertar porque la posicion no coincide");
                    }
                    break;

                case "c":
                    break;

                case "d":
                    break;

                case "e":
                    sc = new Scanner(System.in);
                    int suma = 0;
                    System.out.println("Las estadisticas son las siguientes:");
                    double media = 0.0;

                    // Media de numeros y Suma de numeros
                    media =  (double) suma / array.length;
                    for (int i = 0; i < array.length; i++) {
                        suma += array.length;

                    }

                    // Maximo de la coleccion
                    double max = Double.MIN_VALUE;
                    for (int i = 0; i < array.length; i++) {
                        max = Math.max(array[i], max);
                    }

                    // Minimo de la coleccion
                    double min = Double.MAX_VALUE;
                    for (int i = 0; i < array.length; i++) {
                        max = Math.max(array[i], min);
                    }

                    // Prints
                    System.out.println("La media de los numeros es: " + media);
                    System.out.println("la suma de los numeros es: " + suma);
                    System.out.println("El maximo de la coleccio es: " + max);
                    System.out.println("El minimo de la coleccio es: " + min);
                    break;

                case "f":
                    break;

                case "g":
                    System.out.println("El menu se cerrara");
                    break;

                default:
                    System.out.println("Por favor escoja una opcion correcta");

            }

        }while(!opcion.equals("g"));
    }
}