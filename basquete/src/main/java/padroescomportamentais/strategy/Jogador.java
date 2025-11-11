package padroescomportamentais.strategy;

public class Jogador {

    private float pontuacao;

    public float getPontuacao() {
        return pontuacao;
    }

    public void calcularPontosTresPontos(float arremessos, float conversoes) {
        CalculadoraPontos calculadora = new CalculadoraPontos(arremessos, conversoes);
        this.pontuacao = calculadora.calcular(new ArremessoTresPontos());
    }

    public void calcularPontosDoisPontos(float arremessos, float conversoes) {
        CalculadoraPontos calculadora = new CalculadoraPontos(arremessos, conversoes);
        this.pontuacao = calculadora.calcular(new ArremessoDoisPontos());
    }

    public void calcularPontosLanceLivre(float arremessos, float conversoes) {
        CalculadoraPontos calculadora = new CalculadoraPontos(arremessos, conversoes);
        this.pontuacao = calculadora.calcular(new LanceLivre());
    }

    public void calcularPercentualAcerto(float arremessos, float conversoes) {
        CalculadoraPontos calculadora = new CalculadoraPontos(arremessos, conversoes);
        this.pontuacao = calculadora.calcular(new PercentualAcerto());
    }

    public void calcularMediaPontosPorJogo(float totalPontos, float totalJogos) {
        CalculadoraPontos calculadora = new CalculadoraPontos(totalPontos, totalJogos);
        this.pontuacao = calculadora.calcular(new MediaPontosPorJogo());
    }

}
