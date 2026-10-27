package padroes_de_projeto.estruturais.adapter;

public class Main {
    public static void main(String[] args) {

        VendaService service = new VendaService();

        PagamentoExterno externo = new PagamentoExterno();

        PagamentoAdapter adapter = new PagamentoAdapter(externo);

        service.realizarVenda(new PagamentoAvista(), 10);
        service.realizarVenda(adapter, 10);
    }
}
