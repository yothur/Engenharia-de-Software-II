package padroes_de_projeto.criacionais.padrao_prototype;

public class Categoria {
    private String nome;
    private String nivel;

    public Categoria(String nivel, String nome) {
        this.nivel = nivel;
        this.nome = nome;
    }
    public Categoria(){}

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "nome='" + nome + '\'' +
                ", nivel='" + nivel + '\'' +
                '}';
    }
}
