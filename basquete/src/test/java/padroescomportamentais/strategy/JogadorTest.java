package padroescomportamentais.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class JogadorTest {

    @Test
    void deveCalcularPontosTresPontos() {
        Jogador jogador = new Jogador();
        jogador.calcularPontosTresPontos(10.0f, 5.0f);
        assertEquals(15.0f, jogador.getPontuacao());
    }

    @Test
    void deveCalcularPontosDoisPontos() {
        Jogador jogador = new Jogador();
        jogador.calcularPontosDoisPontos(15.0f, 10.0f);
        assertEquals(20.0f, jogador.getPontuacao());
    }

    @Test
    void deveCalcularPontosLanceLivre() {
        Jogador jogador = new Jogador();
        jogador.calcularPontosLanceLivre(8.0f, 6.0f);
        assertEquals(6.0f, jogador.getPontuacao());
    }

    @Test
    void deveCalcularPercentualAcerto() {
        Jogador jogador = new Jogador();
        jogador.calcularPercentualAcerto(20.0f, 10.0f);
        assertEquals(50.0f, jogador.getPontuacao());
    }

    @Test
    void naoDeveCalcularPercentualAcertoComZeroArremessos() {
        try {
            Jogador jogador = new Jogador();
            jogador.calcularPercentualAcerto(0.0f, 10.0f);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Divisão por zero", e.getMessage());
        }
    }

    @Test
    void deveCalcularMediaPontosPorJogo() {
        Jogador jogador = new Jogador();
        jogador.calcularMediaPontosPorJogo(100.0f, 5.0f);
        assertEquals(20.0f, jogador.getPontuacao());
    }

    @Test
    void naoDeveCalcularMediaPontosPorJogoComZeroJogos() {
        try {
            Jogador jogador = new Jogador();
            jogador.calcularMediaPontosPorJogo(100.0f, 0.0f);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Divisão por zero", e.getMessage());
        }
    }

}
