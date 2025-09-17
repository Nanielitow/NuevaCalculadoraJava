import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraApp {
    public static void main(String[] args) {

        Scanner scanner  = new Scanner(System.in);

        while(true) {
            System.out.println("**** Aplicacion calculadora ****");
            mostrarMenu();
            try{
                int opcion = scanner.nextInt();
                if (opcion >= 1 && opcion <= 4) {
                    ejecutarOperacion(opcion,scanner);
                } else if (opcion == 5) {
                    System.out.println("Hasta pronto... ");
                    break;
                } else {
                    System.out.println("Opcion erronea: " + opcion);
                }
                System.out.println();
            }
            catch (InputMismatchException e){
                System.out.println("Ocurrio un error : " + e.getMessage());
                scanner.nextLine(); // Limpiar el buffer para que no se quede atascado
            }
        }
    }

    private static void mostrarMenu(){
        System.out.println("1. Suma \n2. Resta \n3. Multiplicacion \n4. Division \n5. Salir...");
        System.out.println("Ingrese la operacion a realizar: ");
    }

    private static void ejecutarOperacion(int opcion , Scanner scanner){
        System.out.print("Proporciona valor operando 1: ");
        float operando1 = scanner.nextFloat();
        System.out.print("Proporciona valor operando 2: ");
        float operando2 = scanner.nextFloat();
        float resultado;
        switch (opcion) {
            case 1 -> {
                resultado = operando1 + operando2;
                System.out.println("Resultado suma = " + resultado);
            }
            case 2 -> {
                resultado = operando1 - operando2;
                System.out.println("Resultado resta = " + resultado);
            }
            case 3 -> {
                resultado = operando1 * operando2;
                System.out.println("Resultado multiplicacion = " + resultado);
            }
            case 4 -> {
                if (operando2 == 0){
                    System.out.println("ERROR : No se puede divivir por cero");
                }
                else {
                    resultado = operando1 / operando2;
                    System.out.println("Resultado division = " + resultado);
                }
            }
            default -> System.out.println("Opcion erronea: " + opcion);
        }
    }
}
