public class App {
    public static void main(String[] args) throws Exception {

        /**
         * Suma de enteros consecutivos
         * 
         * Vamos a llamar a un met recursivo
         * sumaEnteros(num)
         * 
         * 5-> 5+4+3+2+1= 25
         */

        private static void runEjemplo1() {
            int num = 5;
            int res = sumaEnteros(num);
            System.out.println();

        }
           
        
        private static int sumaEnteros(int num) {
            if (num == 0)
                return 1;
            return num + sumaEnteros(num-1);
        }
    }
}
