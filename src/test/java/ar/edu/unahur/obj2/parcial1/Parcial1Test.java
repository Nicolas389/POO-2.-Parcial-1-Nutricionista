package ar.edu.unahur.obj2.parcial1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;

import java.util.List;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.parcial1.CriterioRecetas.AltoValorNutricional;
import ar.edu.unahur.obj2.parcial1.CriterioRecetas.Combinados;
import ar.edu.unahur.obj2.parcial1.CriterioRecetas.CriterioDeReceta;
import ar.edu.unahur.obj2.parcial1.CriterioRecetas.Premium;
import ar.edu.unahur.obj2.parcial1.CriterioRecetas.Tradicional;

public class Parcial1Test {
    // recetas
    Receta receta1 = new Receta("Ensalada de pollo", "Dumas", 120, 21);
    Receta receta2 = new Receta("Milanesa con pure", "Francis", 350, 15);
    Receta receta3 = new Receta("Pastel de papas", "Martitegui", 250, 50);
    Receta receta4 = new Receta("Guiso de lentejas", "Martitegui", 180, 51);
    Receta receta5 = new Receta("Empanadas de atum", "Paulina", 100, 5);
    Receta receta6 = new Receta("Ensalada de tomate", "Dumas", 50, 50);

    // nutricionista
    List<Receta> listaNutri = new ArrayList<>(List.of(receta1,receta2,receta3,receta4,receta5,receta6));
    Nutricionista nutri = new Nutricionista("Pedro", listaNutri);

    // clientes
    Cliente cliente1 = new Cliente(15321512); 
    Cliente cliente2 = new Cliente(15321513);
    Cliente cliente3 = new Cliente(15321514);
    Cliente cliente4 = new Cliente(15321515);
    Cliente cliente5 = new Cliente(15321516);

    // criterios
    CriterioDeReceta alto1 = new AltoValorNutricional(200);
    List<String> autores = new ArrayList<>(List.of("Paulina","Francis"));
    CriterioDeReceta premium1 = new Premium(autores);
    CriterioDeReceta tradicional1 = new Tradicional();
    List<CriterioDeReceta> compuesta1 = new ArrayList<>(List.of(alto1,tradicional1));
    CriterioDeReceta combinada1 = new Combinados(compuesta1);


    @Test
    void testEjemplo() {
        assertEquals("2025s2-Unahur-obj2-Parcial1", Parcial1.detalle);
    }

    @Test
    void seVisitaACliente1CometuttiYSeAgregaReceta1ASuLista(){
        
        nutri.VisitarUnCliente(cliente1);

        assertEquals(receta1.getValorNutricional(), cliente1.getListaRecetas().getFirst().getValorNutricional());
        assertNotEquals(2, cliente1.getListaRecetas().size()); // para ver que si se le agrego una receta

    }

    @Test
    void seCambiaCriterioCliente2ACombinadoYSeLoVisita(){
        cliente2.setCriterio(combinada1);
        nutri.VisitarUnCliente(cliente2);

        assertEquals(receta3.getNombre(), cliente2.getListaRecetas().getFirst().getNombre());
    }

    @Test
    void seCambiaCriterioCliente3APremiumYSeLoVisita(){
        cliente3.setCriterio(premium1);
        nutri.VisitarUnCliente(cliente3);
        assertEquals(cliente3.getCriterio(), premium1);
        assertEquals(receta2.getAutor(), cliente3.getListaRecetas().getFirst().getAutor());
        
    }      

    @Test
    void getDniDeCLiente5(){
        assertEquals(15321516, cliente5.getDNI());
    }

}
