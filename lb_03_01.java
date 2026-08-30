class Estudiante {

    // Se defien los atributos de la clase, ene este caso son privados.
    private String nombre;
    private double nota1;
    private double nota2;

    // Constructor que recibe los 3 datos y los inicializa.
    public Estudiante(String nombre, double nota1, double nota2) {
        this.nombre = nombre;
        setNota1(nota1);
        setNota2(nota2);
    }

    // Constructor sobrecargado que recibe solo el nombre como atributo las notas se notas se inicializan en 0
    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    // Métodos Get y Set con validación estos nos permiten asegurar que se ingrese un dato correcto para las notas.
    public void setNota1(double nota1) {
        if (nota1 >= 0 && nota1 <= 20) {
            this.nota1 = nota1;
        }
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota2(double nota2) {
        if (nota2 >= 0 && nota2 <= 20) {
            this.nota2 = nota2;
        }
    }
    // Método Get y set simples para consultar de forma segura los valores de los atributos de la clase.
    public double getNota2() {
        return nota2;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Este método nos permite calcular el promedió de las notas.
    public double calcularPromedio() {
        return (nota1 + nota2) / 2.0;
    }
}


public class lb_03_01 {
    public static void main(String[] args) {
          Estudiante  est01 = new Estudiante("Marco",14,18);
          Estudiante est02 = new Estudiante("María", 17,18);

          System.out.println("Nota promedio de "+est01.getNombre()+" :"+est01.calcularPromedio());
          System.out.println("Nota promedio de "+est02.getNombre()+" :"+est02.calcularPromedio());
    }
}
