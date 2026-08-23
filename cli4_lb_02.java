//CLASE LIBRO
class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private int numPg;

    public Libro(String titulo, String autor, String isbn, int numPg){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.numPg = numPg;
    }
    
    public void prestar(){
        System.out.println("Se presto el libro: "+titulo);
    }
    public void devolver(){
        System.out.println("Se devolvió el libro: "+titulo);
    }
    public void mostrarDatos(){
        System.out.println("---------------------------------------------------------------------");
        System.out.println("Libro: "+titulo +"\nAutor: "+autor+"\nisbn: "+isbn+"\nNúmero páginas: "+numPg);
        System.out.println("---------------------------------------------------------------------");
    }
}




public class cli4_lb_02 {
    public static void main(String[] args) {
        Libro l1 = new Libro("Cien años de soledad", "G. García Márquez", "12345", 400);
        Libro l2 = new Libro("Don Quijote", "Miguel de Cervantes", "67890", 800);
        Libro l3 = new Libro("El Principito", "Antoine de Saint-Exupéry", "54321", 100);

        l1.mostrarDatos();
        l2.mostrarDatos();
        l3.mostrarDatos();   
    }
}
