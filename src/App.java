public class App {
    public static void main(String[] args) throws Exception {
       System.out.println("La suma de enteros del numero");
       runEjemplo1();
       System.out.println("-------------");
       System.out.println("La cantidad de Digitos");
       runEjemplo2();
       System.out.println("-------------");
       runEjemplo3();
       System.out.println("-------------");
       runEjemplo4();
    }

    /**
     * Suma de enteros consecutivos
     *
     * Vamos a llamar a un método recursivo
     * sumaEnteros(num)
     *
     * 5 -> 5 + 4 + 3 + 2 + 1 = 15
     */
    private static void runEjemplo1() {
        int num = 5;
        int res = sumaEnteros(num);
        System.out.println("La suma de enteros del numero " + num + " es " + res);
    }
    /**
     * Contar los digitos
     * Vamos a llamar a un met recursivo
     * contarDigitos(num)
     * 7351 -> 4
     */
      private static void runEjemplo2() {
        int num = 7351;
        int res = contarDigitos(num);
        System.out.println("La cantidad de Digitos " + num + " es " + res);

      }
      /**
       * Maxeo de un arreglo
       */
      private static void runEjemplo3() {
        int[] arr = new int [] {10,9,5,6,3,11,22,4};
        int indice = 0;
        int max = maximo(arr,indice);
        System.out.println("El numero maximo del arreglo es " + max );

      }
      /**
       * Metodo para validar un texto palindromo
       */
      private static void runEjemplo4() {
        String text = "radar";
        boolean res = isPalindromo(text,0, text.length()-1 );
        System.out.println("El texto es un palindromo" + (res ? "Si" : "No"));

      }

    private static boolean isPalindromo(String text, int inicio, int fin) {
        if(inicio >= fin)
            return true;
        if (text.charAt(inicio) != text.charAt(fin))
            return false;
        return isPalindromo(text,inicio + 1 , fin -1);

    }





    private static int maximo(int[] arr, int indice) {
        if (arr == null || arr.length == 0)
            throw new IllegalAccessError("arreglo no debe estar vacio");
        
        if (indice == arr.length -1) 
            return arr[indice];
        int maxRestante = maximo(arr, indice + 1);
        return Math.max(arr[indice], maxRestante);

       
    }

    private static int contarDigitos(int num) {
        if (num >= 0 && num < 10) 
            return 1;

        return 1 + contarDigitos(num/10);      
    }

    private static int sumaEnteros(int num) {
        if (num == 1) {
            return 1;
        }
        int res = num + sumaEnteros(num-1);
        System.out.println(res);
        return res;
    }
}
