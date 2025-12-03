package ar.edu.unahur.obj2.parcial1.CriterioRecetas;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial1.Receta;

public class Combinados implements CriterioDeReceta{ // composite
    protected List<CriterioDeReceta> criterios = new ArrayList<>();

    public Combinados(List<CriterioDeReceta> criterios) {
        this.criterios = criterios;
    }

    @Override
    public Boolean leGusta(Receta unaReceta) {
        return criterios.stream().allMatch((c -> c.leGusta(unaReceta)));
    }

    
}
