package locadora;

public class Luxo extends Classificacao {
    @Override
    int getCodigoDoPreco() {
        return Automovel.LUXO;
    }

    @Override
    double getValorDaLocacao(int diasAlugado) {
        double valor = diasAlugado * 200.0;
        if (diasAlugado > 4) {
            valor *= 0.9; // 10% de desconto
        }
        return valor;
    }

    @Override
    int getPontosDeAlugadorFrequente(int diasAlugado) {
        // bônus de 2 pontos se alugado por mais de 2 dias
        return (diasAlugado > 2) ? 3 : 1;
    }
}
