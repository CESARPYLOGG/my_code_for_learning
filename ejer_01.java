public class ejer_01{
    public static void main(String[] args) {
        int[] promedio = {18,20,12,9,12,14,5,18,13,11};
        for (int elem : promedio) {
            if (elem <= 11) {
                System.out.println("Promedio:"+elem+" => E");
            } else if(elem<=13) {
                System.out.println("Promedio:"+elem+" => D");
            }else if (elem < 18) {
                System.out.println("Promedio:"+elem+" => C");
            }else if (elem < 20) {
                System.out.println("Promedio:"+elem+" => B");
            }else{
                System.out.println("Promedio:"+elem+" => A");
            }
        }    
    }
}