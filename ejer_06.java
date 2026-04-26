import java.text.DecimalFormat;
import java.util.Random;

public class ejer_06 {
    public static void main(String[] args) {
        DecimalFormat ft = new DecimalFormat("S/ #.00");
        Random random = new Random();

        double mot_asig = random.nextDouble(9000);
        double mot_mnt = mot_asig*0.2;
        double mot_prq_jrd = mot_asig*0.45;
        double mot_rcl_rsd = mot_asig*0.2;
        double mot_lmp_pbl = mot_asig*0.15;

        System.out.println("Presupuesto Acignado: "+ft.format(mot_asig));
        System.out.println("_______________________________");
        System.out.println("Mantenimiento (20%): "+ft.format(mot_mnt));
        System.out.println("Parques y jardines (45%): "+ft.format(mot_prq_jrd));
        System.out.println("Recolección de residuos (20%): "+ft.format(mot_rcl_rsd));
        System.out.println("Limpieza pública (15%): "+ft.format(mot_lmp_pbl));
        System.out.println("_______________________________");
        System.out.println("Total asignado: "+ft.format(mot_mnt+mot_prq_jrd+mot_rcl_rsd+mot_lmp_pbl));

    }
}
