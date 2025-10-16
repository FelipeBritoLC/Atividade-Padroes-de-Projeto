package locadora;

public class Automovel {
    public static final int BASICO = 0;   // Carros hatch
    public static final int FAMILIA = 1;  // Carros Sedan ou SUV básico
    public static final int LUXO = 2;     // Carros padrão luxo

    private String descricao;
    private String placa;
    private int ano; // Ano de fabricação
    private int codigoDoPreco;

    public Automovel(String descricao, int ano, String placa, int codigoDoPreco) {
        this.descricao = descricao;
        this.placa = placa;
        this.ano = ano;
        this.codigoDoPreco = codigoDoPreco;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAno() {
        return ano;
    }

    public int getCodigoDoPreco() {
        return codigoDoPreco;
    }

    public void setCodigoDoPreco(int codigoDoPreco) {
        this.codigoDoPreco = codigoDoPreco;
    }

    //calcula o valor de uma locação, dado o número de dias
    public float valorDeUmaLocacao(int diasAlugado) {
        float valorDaLocacao = 0.0f;

        switch (codigoDoPreco) {
            case BASICO:
                valorDaLocacao += diasAlugado * 90.0;
                break;

            case FAMILIA:
                valorDaLocacao += diasAlugado * 130.0;
                break;

            case LUXO:
                valorDaLocacao += diasAlugado * 200.0;
                if (diasAlugado > 4) {
                    valorDaLocacao *= 0.9; // desconto de 10%
                }
                break;
        }

        return valorDaLocacao;
    }

    //calcula pontos de locador frequente com base no tipo de carro e dias
    public int getPontosDeLocadorFrequente(int diasAlugado) {
        int pontos = 1;

        // bônus: carro de luxo alugado por pelo menos 3 dias
        if (codigoDoPreco == LUXO && diasAlugado > 2) {
            pontos += 2;
        }

        return pontos;
    }
}
