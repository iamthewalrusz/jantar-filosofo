import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JantarTest {

    private Jantar jantar;

    @BeforeEach
    void setUp() {
        jantar = new Jantar();
        jantar.iniciar();
    }

    @Test
    void testInicializacaoDosGarfos() {
        Garfo[] garfos = jantar.getGarfos();
        assertNotNull(garfos, "O array de garfos não deve ser nulo.");
        assertEquals(5, garfos.length, "Devem existir exatamente 5 garfos.");
        for (Garfo g : garfos) {
            assertNotNull(g, "Cada garfo deve ser instanciado.");
        }
    }

    @Test
    void testInicializacaoDosFilosofos() {
        Filosofo[] filosofos = jantar.getFilosofos();
        assertNotNull(filosofos, "O array de filósofos não deve ser nulo.");
        assertEquals(5, filosofos.length, "Devem existir exatamente 5 filósofos.");
        for (Filosofo f : filosofos) {
            assertNotNull(f, "Cada filósofo deve ser instanciado.");
            assertNotNull(f.getGarfoEsquerdo(), "O filósofo deve ter um garfo esquerdo atribuído.");
            assertNotNull(f.getGarfoDireito(), "O filósofo deve ter um garfo direito atribuído.");
        }
    }

    @Test
    void testCompartilhamentoDeGarfosEntreFilosofos() {
        Filosofo[] filosofos = jantar.getFilosofos();
        Garfo[] garfos = jantar.getGarfos();

        for (int i = 0; i < filosofos.length; i++) {
            Garfo garfoDireito = filosofos[i].getGarfoDireito();
            Garfo garfoEsquerdo = filosofos[i].getGarfoEsquerdo();

            // O garfo direito de um filósofo deve ser o garfo esquerdo do próximo
            Filosofo proximo = filosofos[(i + 1) % filosofos.length];
            assertEquals(garfoDireito, proximo.getGarfoEsquerdo(),
                    "O garfo direito de um filósofo deve ser o mesmo garfo esquerdo do próximo filósofo.");
        }
    }
}
