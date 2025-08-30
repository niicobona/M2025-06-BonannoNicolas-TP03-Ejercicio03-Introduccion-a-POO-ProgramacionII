
package libros;


public class Libros {

 public static void main(String[] args) {
        Libro libro1 = new Libro();
        
        libro1.setTitulo("Harry Potter y La Piedra Filosofal");
        libro1.setAutor("J. K. Rowling");
        
        // AÑO INVALIDO
        libro1.setAnio(2026);
        
        //AÑO VALIDO
        libro1.setAnio(1997);
        
        
        System.out.println("Libro: " + libro1.getTitulo() + "\nAutor: " + libro1.getAutor() + "\nAnio: " + libro1.getAnio());
    }
    
}
