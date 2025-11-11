package padroescomportamentais.strategy;

public class PercentualAcerto implements TipoArremesso {

    public float calcularPontuacao(float arremessos, float conversoes) {
        if (arremessos == 0) {
            throw new IllegalArgumentException("Divisão por zero");
        }
        return (conversoes / arremessos) * 100;
    }
}
