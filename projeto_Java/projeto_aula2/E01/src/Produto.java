public class Produto {
    private int codigo;
    private String nome;

    public Produto(int cod, String nom) {
        codigo = cod;
        nome = nom;

    }
    
    public String getNome() {
        return nome;

    }

    public int getCodigo() {
        return codigo;
    }
}