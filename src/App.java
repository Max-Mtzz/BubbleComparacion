import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        BubbleSort bubble = new BubbleSort();

        System.out.println("========================");
        System.out.println("COMPARACIÓN DE ELEMENTOS");
        System.out.println("========================");
        
        System.out.print("¿Cuantos números quieres ingresar? (Solo enteros): ");
        int size = leer.nextInt();
        
        int[] valores = new int[size];//Arreglo del tamaño ingresado
        for (int i = 0; i < size; i++) {
            System.out.print("Ingresa el valor: ");//Pedimos al usuario los elementos del arreglo
            valores[i] = leer.nextInt(); //Las almacenamos
        }

        System.out.println("========================");
        System.out.println("Arreglo original: "+Arrays.toString(valores));//Imprimimos el arreglo original
        bubble.sort(valores);

        int min = valores[0];//Ya ordenamos asi que el minimo se encuentra en la posición 0
        //El máximo elemento se encuentra al final del arreglo
        int max = valores[valores.length - 1];//Se le resta uno por su posición indexada para encontrarlo
        int diff = max - min;//Realizamos la resta de los elementos

        //Imprimimos
        System.out.println("Valor mínimo: "+min);
        System.out.println("Valor máximo: "+max);
        System.out.println("La diferencia del elemento maximo y minimo es: "+diff);
    }
}
