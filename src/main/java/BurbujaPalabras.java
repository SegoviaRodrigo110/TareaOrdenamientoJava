import java.util.Scanner;
public class BurbujaPalabras {
    static Scanner sc = new Scanner(System.in);
    static String[] palabras = new String[100];//palabras
    static int[] palabrapos = new int[palabras.length];//longitud de las palabras
    static char[] lectura = new char[palabras.length*10];//las palabras transformadas a char
    static char[] acomodo = new char[palabras.length*10];
    static int tamaño = 0;//cantidad de palabras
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

    private static void lector() {
        int contador = 0;//para indicar posición del arreglo al terminar la palabara en la posición "n"
        int caracteres=0;//sirve para identificar si solo hay letras o si hay más caracteres
        for(int i = 0; i<tamaño; i++) {
            int k = 0;//cambia el "CharAt al leer la cadena"
            int contador2 = contador;
            System.out.println("¿De cuantas letras va ser tu palabra " + (i + 1) + "?");
            palabrapos[i] = sc.nextInt();//longitud de las palabras
            if (palabrapos[i] < 1 || palabrapos[i] > 10) {//al tener un arreglo pensado para 10 letras verifica que la longitud de las palabras tenga sentido
                System.out.println("La palabra debe de contener entre 1 y 10 letras");
                i--;
            }else{
                System.out.println("Dame la palabra " + (i + 1));
                palabras[i] = sc.next();
                if (palabrapos[i] > palabras[i].length() || palabrapos[i] < palabras[i].length()) {//verifica que la longitud de la palabra coincida con la antes escrita
                    System.out.println("La palabra debe de ser de " + palabrapos[i] + " letras");
                    i--;
                } else {
                    for (int j = 0; j < palabrapos[i]; j++) {//verificador de que solo son letras
                        if (palabras[i].charAt(j) < 65 || palabras[i].charAt(j) > 122 || palabras[i].charAt(j) == 91 || palabras[i].charAt(j) == 92 || palabras[i].charAt(j) == 93 || palabras[i].charAt(j) == 94 || palabras[i].charAt(j) == 55 || palabras[i].charAt(j) == 96) {
                            caracteres++;
                            break;
                        }
                    }
                    if (caracteres == 1) {//regresa si hay caracteres
                        System.out.println("Tienen que ser puras letras sin espacios");
                        caracteres--;
                        i--;
                    } else{
                        for (int j = contador; j < (palabrapos[i] + contador2); j++) {//lee la palabra y la transforma en chars
                            lectura[j] = palabras[i].charAt(k);
                            k++;
                            contador++;
                        }
                    }
                }
            }
        }
    }
    private static void tamaño() {
        System.out.println("¿Cuantas palabras quieres ordenar?");
        tamaño = sc.nextInt();//lee la cantidad de palabras
        if(tamaño> palabras.length||tamaño<1){//verifica que este dentro del tamaño del arreglo
            System.out.println("la cantidad de palabras debe estar entre 1 y "+palabras.length);
            tamaño();
        }
    }
    private static void regreso() {
        System.out.print("\n");
        System.out.println("¿Deseas poner más palabras?");
        System.out.println("1.Sí");
        System.out.println("2.No");
        int opcion = sc.nextInt();
        switch(opcion){//lee la opción para saber si regresa
            case 1: proceso();
                break;
            case 2:
                System.out.println("Gracias por utilizar el programa");
                return;
            default:
                System.out.println("Opción inválida");
                regreso();
                break;
        }
    }
    private static void pantalla() {
        int contador = 0;
        System.out.println("En orden ascendente (abecedario, primero mayúsculas y después minúsculas)");
        for(int i = 0; i<tamaño; i++) {//impresion palabra por palabra
            System.out.print("\n");
            int contador2 = contador;
            System.out.println("La palabra " + (i + 1) +" '"+palabras[i]+"'"+ " quedaria:");
            for(int j = contador; j<(palabrapos[i]+contador2); j++){
                System.out.print(acomodo[j]+", ");
                contador++;
            }
        }
    }
    private static void arreglo() {
        int contador = 0;
        for(int i = 0; i<tamaño; i++) {
            int contador2 = contador;//acomoda en orden alfabético las palabras
            for (int j = contador; j < (palabrapos[i]+contador2); j++) {
                acomodo[j] = lectura[j];
                for (int e = contador; e < (palabrapos[i] + contador2 - 1); e++) {
                    if (acomodo[j] > lectura[e + 1]) {
                        acomodo[j] = lectura[e + 1];
                        lectura[e + 1] = lectura[j];
                        lectura[j] = acomodo[j];
                    }
                }
                contador++;
            }
        }
    }
}