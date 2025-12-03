package ar.edu.unahur.obj2.parcial1.CriterioRecetas;

import ar.edu.unahur.obj2.parcial1.Receta;

public class ComeTutti implements CriterioDeReceta {
    @Override
    public Boolean leGusta (Receta unaReceta){
        return true;
    }
}
