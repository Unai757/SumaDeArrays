import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la dimension de los dos arrays");
        int dimension = sc.nextInt();
//Creamos los 3 arrays
        int[] array1 = new int[dimension];
        int[] array2 = new int[dimension];
        int[] array3 = new int[dimension];
        System.out.println("---------------Relleno del primer array---------------");
        for (int i = 0; i < dimension; i++) {
            System.out.println("Dime el valor del array " + (i + 1));
            array1[i] = sc.nextInt();
        }
        System.out.println("---------------Relleno del segundo array---------------");
        for (int i = 0; i < dimension; i++) {
            System.out.println("Dime el valor del array 2 " + (i + 1));
            array2[i] = sc.nextInt();
        }
        //Comprobamos que si uno de los dos datos del primer array o del segundo es menor que 0 que el resultado de array3 es 0
        for (int i = 0; i < dimension; i++) {
            if (array1[i] < 0 || array2[i] < 0) {
                array3[i] = 0;
            } else {
                array3[i] = array1[i] + array2[i];
            }
        }
        System.out.println("Array 3:");
        for (int i = 0; i < dimension; i++) {
            System.out.print(array3[i] + " ");
        }
    }
}
