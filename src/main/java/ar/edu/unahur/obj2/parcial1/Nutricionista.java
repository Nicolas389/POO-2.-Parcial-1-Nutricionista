package ar.edu.unahur.obj2.parcial1;

import java.util.List;

public class Nutricionista { 
    private String nombre;
    private List<Receta> listaRecetasNutri;      

    public Nutricionista(String nombre, List<Receta> listaRecetas) {
        this.nombre = nombre;
        this.listaRecetasNutri = listaRecetas;
    }

    private void SacarReceta(Receta unaReceta){
        listaRecetasNutri.remove(unaReceta);
    }

    private Receta batidoMagico(){
        return new Receta("batido magico", nombre,2000, 0);
    }

    public void VisitarUnCliente(Cliente unCliente){
        // busca una receta o crea el batido magico
        Receta recetaElegida = listaRecetasNutri.stream().filter(r -> unCliente.getCriterio().leGusta(r)).findFirst().orElse(this.batidoMagico());
        // se la agrega a la lista del cliente
        unCliente.AgregarReceta(recetaElegida);
        // lo elimina de su lista
        this.SacarReceta(recetaElegida);
    }
}
