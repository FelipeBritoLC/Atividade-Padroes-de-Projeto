package locadora;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cliente {
    private String nome;
    private List<Locacao> itensAlugados = new ArrayList<Locacao>();

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionaLocacao(Locacao locacao) {
        itensAlugados.add(locacao);
    }

    // Calcula o valor total de todas as locações do cliente
    public double getValorTotal() {
        double valorTotal = 0.0;
        for (Locacao locacao : itensAlugados) {
            valorTotal += locacao.valorDeUmaLocacao();
        }
        return valorTotal;
    }

    // Calcula o total de pontos de locador frequente
    public int getPontosTotaisDeAlugadorFrequente() {
        int pontosTotais = 0;
        for (Locacao locacao : itensAlugados) {
            pontosTotais += locacao.getPontosDeAlugadorFrequente();
        }
        return pontosTotais;
    }

    // Gera o extrato do cliente com base nos métodos auxiliares
    public String extrato() {
        final String fimDeLinha = System.getProperty("line.separator");
        int sequencia = 0;

        Iterator<Locacao> locacoes = itensAlugados.iterator();
        String resultado = "Registro de Locações de " + getNome() + fimDeLinha;
        resultado += String.format("Seq Automóvel             Ano  Diárias   Valor Pago" + fimDeLinha);
        resultado += String.format("=== ==================== ===== ========= ===========" + fimDeLinha);

        while (locacoes.hasNext()) {
            Locacao cada = locacoes.next();

            double valor = cada.valorDeUmaLocacao();

            sequencia++;
            resultado += String.format(
                "%02d. %-20s  %4d    %2d     R$ %8.2f" + fimDeLinha,
                sequencia,
                cada.getItem().getDescricao(), 
                cada.getItem().getAno(),       
                cada.getDiasAlugado(),
                valor
            );
        }

        double valorTotal = getValorTotal();
        int pontosTotais = getPontosTotaisDeAlugadorFrequente();

        resultado += "====================================================" + fimDeLinha;
        resultado += String.format("Valor Acumulado em diárias............:  R$ %8.2f" + fimDeLinha, valorTotal);
        resultado += "Você acumulou " + pontosTotais + " pontos de locador frequente";

        return resultado;
    }

    public String extratoHTML() {
        final String fimDeLinha = System.getProperty("line.separator");
        int sequencia = 0;
        
        Iterator<Locacao> locacoes = itensAlugados.iterator();

        String resultado = "<html><body>" + fimDeLinha;
        resultado += String.format("<H2>Registro de Locacoes de <EM>%s</EM></H2>", getNome()) + fimDeLinha;
        resultado += "<table border=\"1\"><tr><th>Seq</th><th>Automóvel</th><th>Ano</th><th>Diárias</th><th>Valor</th></tr>" + fimDeLinha;
        
        while (locacoes.hasNext()) {
            Locacao cada = locacoes.next();
            sequencia++;
            resultado += String.format(
                "<tr><th>%02d.</th><th>%s</th><th>%4d</th><th>%2d</th><th>R$%8.2f</th></tr>" + fimDeLinha,
                sequencia,
                cada.getItem().getDescricao(), 
                cada.getItem().getAno(),       
                cada.getDiasAlugado(),
                cada.valorDeUmaLocacao()
            );
        }

        resultado += String.format(
            "<tfoot><tr><td colspan=\"4\">Valor Acumulado em diárias:</td><td><EM>R$ %8.2f</EM></td></tr></tfoot></table>" + fimDeLinha,
            getValorTotal()
        );

        resultado += "<P>Você acumulou <EM>" +
            getPontosTotaisDeAlugadorFrequente() +
            "</EM> pontos de alugador frequente</p></body></html>";

        return resultado;
    }
}
