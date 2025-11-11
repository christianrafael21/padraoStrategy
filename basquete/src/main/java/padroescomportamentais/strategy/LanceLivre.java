package padroescomportamentais.strategy;

public class LanceLivre implements TipoArremesso {

    public float calcularPontuacao(float arremessos, float conversoes) {
        return conversoes * 1;
    }
}
