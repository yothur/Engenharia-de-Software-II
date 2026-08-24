package atividade_1;

public class Main {
    public static void main(String[] args) {

        PagamentoPix pagamentoPix = new PagamentoPix();
        PagamentoCartao pagamentoCartao = new PagamentoCartao();
        PagamentoBoleto pagamentoBoleto = new PagamentoBoleto();

        pagamentoPix.processarPagamento(200);
        pagamentoCartao.processarPagamento(200);
        pagamentoBoleto.processarPagamento(200);
    }
}
