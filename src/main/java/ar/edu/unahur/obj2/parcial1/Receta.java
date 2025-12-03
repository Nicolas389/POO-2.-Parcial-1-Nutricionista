package ar.edu.unahur.obj2.parcial1;

public class Receta {
    private String nombre;
    private String autor;
    private Integer valorNutricional;
    private Integer aniosTradicion;
       
    public Receta(String nombre, String autor, Integer valorNutricional, Integer aniosTradicion) {
        this.nombre = nombre;
        this.autor = autor;
        this.valorNutricional = valorNutricional;
        this.aniosTradicion = aniosTradicion;
    }    

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getValorNutricional() {
        return valorNutricional;
    }

    public Boolean esTradicional() {
       return aniosTradicion >= 20;
    }

}
