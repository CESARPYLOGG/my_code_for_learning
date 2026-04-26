import java.text.DecimalFormat;
import java.util.Scanner;

public class ejer_05 {
    public static void main(String[] args) {
        DecimalFormat ft = new DecimalFormat("S/ #.00");
        Scanner sc = new Scanner(System.in);
        String std ;
        double prs_kls = 3;

        double kls_rp;
        int cunt_clt = 0;
        double mt_final = 0;
        double imp_clt;

        while (true) {
            System.out.print("Ingresar nuevo cliente o (Salir) para finalizar: ");
            std = sc.next();
            if(std.equals("Salir")){
                sc.close();
                break;
            }
            System.out.print("Ingrese los Kilos de ropa: ");
            kls_rp = sc.nextInt();

            imp_clt = kls_rp*prs_kls;
            System.out.println("___________________");
            System.out.println("Cliente: "+std);
            System.out.println("Pago total: "+ft.format(imp_clt));
            System.out.println("___________________");
            mt_final = mt_final+imp_clt;
            cunt_clt = cunt_clt+1;
        }
        System.out.println("****************************");
        System.out.println("Total de clientes atendidos: "+cunt_clt);
        System.out.println("Total pagos: "+ft.format(mt_final));
        System.out.println("****************************");
    }
}