import java.text.DecimalFormat;
import java.util.Random;

public class ejer_07 {
    public static void main(String[] args) {
        DecimalFormat ft = new DecimalFormat("S/ #.00");
        Random random = new Random();

        double mot_asig = random.nextDouble(9000);
        double mot_juana = mot_asig*0.35;
        double mot_sofia = mot_asig*0.05;
        double mot_renato = mot_asig*0.45;
        double mot_hugo = mot_asig*0.15;

        System.out.println("Monto Acignado: "+ft.format(mot_asig));
        System.out.println("_______________________________");
        System.out.println("Juana (35%): "+ft.format(mot_juana));
        System.out.println("Sofia (5%): "+ft.format(mot_sofia));
        System.out.println("•Renato (45%): "+ft.format(mot_renato));
        System.out.println("Hugo (15%): "+ft.format(mot_hugo));
        System.out.println("_______________________________");
        System.out.println("Total Asignado: "+ft.format(mot_juana+mot_sofia+mot_renato+mot_hugo));

    }
}
