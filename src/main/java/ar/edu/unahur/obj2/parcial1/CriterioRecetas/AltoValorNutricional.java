package ar.edu.unahur.obj2.parcial1.CriterioRecetas;

import ar.edu.unahur.obj2.parcial1.Receta;

public class AltoValorNutricional implements CriterioDeReceta{
    Integer minimoCalorias;
    
    public AltoValorNutricional(Integer minimoCalorias) {
        this.minimoCalorias = minimoCalorias;
    }

    @Override
    public Boolean leGusta(Receta unaReceta) {
        return minimoCalorias < unaReceta.getValorNutricional();
    }

}
