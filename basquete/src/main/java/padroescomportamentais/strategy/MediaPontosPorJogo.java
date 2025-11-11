package padroescomportamentais.strategy;

public class MediaPontosPorJogo implements TipoArremesso {

    public float calcularPontuacao(float totalPontos, float totalJogos) {
        if (totalJogos == 0) {
            throw new IllegalArgumentException("Divisão por zero");
        }
        return totalPontos / totalJogos;
    }
}
