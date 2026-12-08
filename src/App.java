public class App {
    public static void main(String[] args) throws Exception {
        //runEjemplo();
        //runEjemplo2();
        runEjemplo3();
        System.out.println("Prueba JDK LInux");
    }

    /**
     * 
     * 
     * 
     */
    private static void runEjemplo(){
        int num = 5;
        int res = sumaEnteros(num);
        System.out.println("La suma de enteros del numero"
            + num + "es" + res);        
    }

    private static int sumaEnteros(int num){
        if (num == 1) 
            return 1;
        int res = num +sumaEnteros(num - 1);
        System.out.println(res);
        return num + sumaEnteros(num - 1);
    }

    /**
     * Contar los digitos
     * vamos a llamar a un met recursivo
     * contarDigitos(num)
     * 7351->4
     * 
     */
    public static void runEjemplo2(){
        int num = 7351;
        int res = contarDigitos(num);
        System.out.println("La cantidad de digitos de" + num + " es: " + res);
    }

    public static int contarDigitos(int num){
        if (num >= 0 && num < 10)
            return 1;    
        return 1 + contarDigitos(num/10);
    }


    /**
     * Maximo de un arreglo
     */
    public static void runEjemplo3(){
        int[] arr = new int[] {10, 9, 5, 6, 3, 11, 22, 4};
        int indice = 0;
        int max = maximo(arr, indice);
        System.out.println(max);
    }

    public static int maximo(int[] arr, int indice){
        if(arr == null || arr.length == 0){
            throw new IllegalAccessError("arreglo no debe estar vacio");
        }
        if (indice == arr.length - 1)
            return arr[indice];
        int maxRestante = maximo(arr, indice + 1);
        return Math.max(arr[indice], maxRestante);
    }
}
