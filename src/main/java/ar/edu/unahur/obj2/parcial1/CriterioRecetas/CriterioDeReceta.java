package ar.edu.unahur.obj2.parcial1.CriterioRecetas;

import ar.edu.unahur.obj2.parcial1.Receta;

public interface CriterioDeReceta { // strategy
   public Boolean leGusta(Receta unaReceta);
}
