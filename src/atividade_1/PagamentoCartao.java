package atividade_1;

public class PagamentoCartao implements Pagamento{
    @Override
    public void processarPagamento(double valor) {
        valor = valor + (valor * 0.15);
        System.out.printf("atividade_1.Pagamento concluído com cartão no valor de R$%.2f\n", valor);
    }
}
