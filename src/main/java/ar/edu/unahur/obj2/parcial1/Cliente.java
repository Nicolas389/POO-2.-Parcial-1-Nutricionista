package ar.edu.unahur.obj2.parcial1;


import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.parcial1.CriterioRecetas.ComeTutti;
import ar.edu.unahur.obj2.parcial1.CriterioRecetas.CriterioDeReceta;

public class Cliente {
    private Integer DNI;
    private List<Receta> listaRecetasCli = new ArrayList<>();;
    private CriterioDeReceta criterio = new ComeTutti();
    

    public Cliente(Integer dNI) {
        DNI = dNI;
    }

    public void setCriterio(CriterioDeReceta criterio) {
        this.criterio = criterio;
    }

    public Integer getDNI() {
        return DNI;
    }
    
    public Boolean leGusta(Receta unaReceta){
        return criterio.leGusta(unaReceta);
    }
        
    
    public void AgregarReceta( Receta unaReceta){
        listaRecetasCli.add(unaReceta);
    }

    public List<Receta> getListaRecetas() {
        return listaRecetasCli;
    }

    public CriterioDeReceta getCriterio() {
        return criterio;
    }

    
    
}
