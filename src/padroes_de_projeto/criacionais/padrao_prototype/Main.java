package padroes_de_projeto.criacionais.padrao_prototype;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Categoria categoria = new Categoria();
        categoria.setNome("Esportivo");
        categoria.setNivel("3");


        Carro carro = new Carro();
        carro.setAcessorios(Arrays.asList("Banco de couro", "painel touch"));
        carro.setAutomatico(true);
        carro.setCor("prata");
        carro.setModelo("Fiat");
        carro.setMotor("2.0");
        carro.setCategoria(categoria);

        Categoria novaCategoria = new Categoria();
        novaCategoria.setNome("Comum");
        novaCategoria.setNivel("1");

        Carro clonado = carro.copiar();
        clonado.setCor("azul");
        clonado.setMotor("1.2");
        clonado.setCategoria(novaCategoria);

        System.out.println(carro);
        System.out.println(clonado);
    }
}
