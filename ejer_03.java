import java.text.DecimalFormat;
import java.util.Random;


public class ejer_03 {
    public static void main(String[] args) {
        Random ramdom = new Random();
        DecimalFormat ft = new DecimalFormat("S/ #.00");

        int ctd_prt = ramdom.nextInt(60);
        int[] cod_prt = {1001,1002,1003,1004};
        double[] cost_prt = {4.60,2.80,5.20,3.90};
        int slc_prt_cost = ramdom.nextInt(cod_prt.length-1);
        int cod_prt_slc = cod_prt[slc_prt_cost];
        double cost_prt_slc = cost_prt[slc_prt_cost];


        double imp_cmp = cost_prt_slc*ctd_prt;
        double imp_des;
        double imp_cmp_fnl;
        String obsq;
        if (ctd_prt>0 && ctd_prt<=10) {
            imp_des = imp_cmp*0.05;
        }else if(ctd_prt<=20){
            imp_des = imp_cmp*0.075;
        }else if(ctd_prt<=30){
            imp_des = imp_cmp*0.10;
        }else{
            imp_des = imp_cmp*0.125;
        }

        imp_cmp_fnl = imp_cmp-imp_des;

        if(imp_cmp>250){
            obsq = "Agenda 2024";
        }else{
            obsq = "Lapicero";
        }
        
        System.out.println("Producto seleccionado: "+ cod_prt_slc);
        System.out.println("Precio unidad: "+ ft.format(cost_prt_slc));
        System.out.println("Cantidad compra: "+ ctd_prt);
        System.out.println("________________________________");
        System.out.println("Importe de la compra: "+ ft.format(imp_cmp));
        System.out.println("Importe del descuento: "+ ft.format(imp_des));
        System.out.println("Importe a pagar: "+ ft.format(imp_cmp_fnl));
        System.out.println("________________________________");
        System.out.println("Usted se lleva un "+ obsq);
    }   
}