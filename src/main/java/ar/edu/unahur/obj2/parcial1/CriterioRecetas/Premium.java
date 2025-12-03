package ar.edu.unahur.obj2.parcial1.CriterioRecetas;

import java.util.ArrayList;
import java.util.List;
import ar.edu.unahur.obj2.parcial1.Receta;

public class Premium implements CriterioDeReceta {
    protected List<String> autoresPreferidos = new ArrayList<>();

    
    public Premium(List<String> autoresPreferidos) {
        this.autoresPreferidos = autoresPreferidos;
    }


    @Override
    public Boolean leGusta(Receta unaReceta) {
       return autoresPreferidos.contains(unaReceta.getAutor());
    }


}
