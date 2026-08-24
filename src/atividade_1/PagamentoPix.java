package atividade_1;

public class PagamentoPix implements Pagamento{
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("atividade_1.Pagamento concluído com pix no valor de R$%.2f\n", valor);
    }
}
