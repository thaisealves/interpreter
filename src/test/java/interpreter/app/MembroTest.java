package interpreter.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MembroTest {

    @Test
    void deveCalcularPontuacaoComFormulaDoClube() {
        Membro membro = new Membro();
        membro.setLivrosLidos(4);
        membro.setResenhas(3);

        assertEquals(11.0, membro.calcularPontuacao());
    }
}
