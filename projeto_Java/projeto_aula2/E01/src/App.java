public class App {
    
    public static void main(String[] args) throws Exception {
        Produto p;
        p = new Produto(14, "Computador MSX Expert");
        System.out.println("Dados do produto: ");
        System.out.println("codigo: " + p.getCodigo());
        System.out.println("nome: " + p.getNome());
    }
}
