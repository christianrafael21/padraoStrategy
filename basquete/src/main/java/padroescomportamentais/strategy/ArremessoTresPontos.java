package padroescomportamentais.strategy;

public class ArremessoTresPontos implements TipoArremesso {

    public float calcularPontuacao(float arremessos, float conversoes) {
        return conversoes * 3;
    }
}
