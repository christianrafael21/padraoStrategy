package padroescomportamentais.strategy;

public class ArremessoDoisPontos implements TipoArremesso {

    public float calcularPontuacao(float arremessos, float conversoes) {
        return conversoes * 2;
    }
}
