package atividade_1;

public class PagamentoBoleto implements Pagamento{
    @Override
    public void processarPagamento(double valor) {
        valor = valor + (valor * 0.05);
        System.out.printf("atividade_1.Pagamento concluído com boleto no valor de R$%.2f\n", valor);
    }
}
