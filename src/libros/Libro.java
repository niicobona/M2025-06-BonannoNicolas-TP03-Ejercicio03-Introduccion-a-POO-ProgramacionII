
package libros;


public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    
    public String getTitulo(){
        return titulo;
    }
    public void setTitulo (String titulo){
        this.titulo= titulo;
    }
    public String getAutor(){
        return autor;
    }
    public void setAutor (String autor){
        this.autor = autor;
    }
            
    public int getAnio(){
        return anioPublicacion;
    }
    public void setAnio (int anio){
        int anioactual = 2025;
        if (anio > 0 && anio <= anioactual){
        this.anioPublicacion = anio;
        } else {
            System.out.println(anio + ", Anio Invalido!!! " );
        }
    } 
}
