package locadora;

public class Automovel implements Alugavel {
    public static final int BASICO = 0;
    public static final int FAMILIA = 1;
    public static final int LUXO = 2;

    private String descricao;
    private String placa;
    private int ano;
    private Classificacao classificacao; 

    public Automovel(String descricao, int ano, String placa, int codigoDoPreco) {
        this.descricao = descricao;
        this.placa = placa;
        this.ano = ano;
        setCodigoDoPreco(codigoDoPreco); 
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
        return classificacao.getCodigoDoPreco();
    }

    public void setCodigoDoPreco(int codigoDoPreco) {
        switch (codigoDoPreco) {
            case BASICO:
                classificacao = new Basica();
                break;
            case FAMILIA:
                classificacao = new Familia();
                break;
            case LUXO:
                classificacao = new Luxo();
                break;
            default:
                throw new IllegalArgumentException("Código de preço inválido!");
        }
    }

    
    @Override
    public double getValorDaLocacao(int diasAlugado) {
        return classificacao.getValorDaLocacao(diasAlugado);
    }

    @Override
    public int getPontosDeAlugadorFrequente(int diasAlugado) {
        return classificacao.getPontosDeAlugadorFrequente(diasAlugado);
    }
}
