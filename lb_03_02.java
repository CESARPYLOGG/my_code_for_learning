class Calculadora {

    // Suma dos números enteros.
    public int sumar(int a, int b) {
        return a + b;
    }

    // Suma dos números con decimales (double). Cambia el tipo de dato de los parámetros.
    public double sumar(double a, double b) {
        return a + b;
    }

    // Suma tres números enteros. Cambia la cantidad de parámetros.
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Permite ejecutar y verificar cada versión de la sobrecarga.
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Suma de dos enteros (5 + 10): " + calc.sumar(5, 10));
        System.out.println("Suma de dos decimales (4.5 + 3.2): " + calc.sumar(4.5, 3.2));
        System.out.println("Suma de tres enteros (2 + 4 + 6): " + calc.sumar(2, 4, 6));
    }
}

public class lb_03_02 {
    Calculadora cal01 = new Calculadora();
}
