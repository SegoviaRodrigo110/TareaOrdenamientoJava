import java.util.Scanner;
public class BurbujaNumeros {
    static Scanner sc = new Scanner(System.in);
    static int[] arr = new int[100];
    static int[] res = new int[arr.length];
    static int tamaño = 0;
    public static void main(String[] args) {
        proceso();
    }
    private static void proceso() {
        tamaño();
        lector();
        arreglo();
        pantalla();
        regreso();
    }
    private static void tamaño() {
        System.out.println("¿Cuantos valores quieres ordenar?");
        tamaño = sc.nextInt();//lee la cantidad de valores numéricos
        if(tamaño> arr.length||tamaño<1){//verifica que este dentro del tamaño del arreglo
            System.out.println("la catidad de valores debe estar entre 1 y "+arr.length);
            tamaño();
        }
    }
    private static void regreso() {
        System.out.print("\n");
        System.out.println("¿Deseas poner más valores?");
        System.out.println("1.Sí");
        System.out.println("2.No");
        int opcion = sc.nextInt();//lee la opción para saber si regresa
        switch(opcion){
            case 1: proceso();
                break;
            case 2:
                System.out.println("Gracias por utilizar el programa");
                return;
            default:
                System.out.println("opcion inválida");
                regreso();
                break;
        }
    }
    private static void pantalla() {
        System.out.println("En orden ascendente, los numeros quedarian:");
        for(int i = 0; i<tamaño;i++){//impresion de los valores
            System.out.print(res[i]+ ", ");
        }
    }
    private static void arreglo() {
        for(int i = 0; i<tamaño; i++){//acomoda en orden ascendente los valores numéricos
            res[i]=arr[i];
            for(int e = i; e<(tamaño-1); e++){
                if(res[i]>arr[e+1]){
                    res[i]=arr[e+1];
                    arr[e+1]=arr[i];
                    arr[i]=res[i];
                }
            }
        }
    }
    private static void lector() {
        for(int i = 0; i<tamaño; i++){//lee los valores numéricos uno por uno
            System.out.println("Dame el valor " + (i+1));
            arr[i]= sc.nextInt();
        }
    }
}