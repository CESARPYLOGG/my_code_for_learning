import java.text.DecimalFormat;
import java.util.Random;

public class ejer_04 {
    public static void main(String[] args) {
        Random random = new Random();
        DecimalFormat ft = new DecimalFormat("S/ #.00");

        double vt_total = random.nextDouble(7000);
        double sld_base = vt_total*0.35;
        int adc_sld;
        if((int) (vt_total-1900)/700 < 0){
            adc_sld = 0;
        }else{
            adc_sld=(int) (vt_total-1900)/700;
        }
        
        double sld_final = sld_base+adc_sld*60;

        System.out.println("Venta del trabajador : "+ft.format(vt_total));
        System.out.println("El sueldo base del trabajador es: "+ft.format(sld_base));
        System.out.println("Adicionales: "+ft.format(adc_sld*60));
        System.out.println("El sueldo del trabajador es: "+ft.format(sld_final));
    }
}
