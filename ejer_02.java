import java.text.DecimalFormat;
import java.util.Random;

public class ejer_02 {
    public static void main(String[] args) {
        DecimalFormat frt = new DecimalFormat("S/ #.00");
        Random random = new Random();
        int num_trj = random.nextInt(60);
        double imp_cmp = random.nextDouble(3000.0);
        double descuento;
        double imp_cmp_fnl;
        if (num_trj>50 && num_trj%2 == 0) {
            descuento = imp_cmp*0.12;
        }else{
            descuento = imp_cmp*0.08;
        }
        imp_cmp_fnl = imp_cmp-descuento;
        System.err.println("Importe sin descuento: "+frt.format(imp_cmp));
        System.err.println("Número de la tarjeta: "+num_trj);
        System.out.println("EL descuento es de: "+frt.format(descuento));
        System.out.println("___________________________");
        System.out.println("Importe a pagar: "+frt.format(imp_cmp_fnl));
    }
}
