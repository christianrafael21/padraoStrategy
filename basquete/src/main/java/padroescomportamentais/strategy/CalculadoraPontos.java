package padroescomportamentais.strategy;

public class CalculadoraPontos {

    private float arremessos;
    private float conversoes;

    public CalculadoraPontos(float arremessos, float conversoes) {
        this.arremessos = arremessos;
        this.conversoes = conversoes;
    }

    public float calcular(TipoArremesso tipoArremesso) {
        return tipoArremesso.calcularPontuacao(arremessos, conversoes);
    }
}
