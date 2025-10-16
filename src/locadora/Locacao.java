package locadora;

public class Locacao {
    private Automovel carro;
    private int diasAlugado;

    public Locacao(Automovel carro, int diasAlugado) {
        this.carro = carro;
        this.diasAlugado = diasAlugado;
    }

    public Automovel getCarro() {
        return carro;
    }

    public int getDiasAlugado() {
        return diasAlugado;
    }

    //Agora apenas delega para Automovel
    public float valorDeUmaLocacao() {
        return carro.valorDeUmaLocacao(diasAlugado);
    }

    //Também delega
    public int getPontosDeLocadorFrequente() {
        return carro.getPontosDeLocadorFrequente(diasAlugado);
    }
}
