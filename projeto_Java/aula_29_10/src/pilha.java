public class pilha {
    private final Object[] conteudo;
    private int indice;

    public pilha(int tamanho) {
        if (tamanho <= 0) {
            throw new IllegalArgumentException("O tamanho da pilha deve ser maior que zero.");
        }

        conteudo = new Object[tamanho];
        indice = 0;
    }

    public void acrescenta(Object o) throws PilhaCheiaException {
        if (indice == conteudo.length) {
            throw new PilhaCheiaException("A pilha está cheia.");
        }

        conteudo[indice] = o;
        indice++;
    }

    public Object retira() throws PilhaVaziaException {
        if (indice == 0) {
            throw new PilhaVaziaException("A pilha está vazia.");
        }

        indice--;
        Object elemento = conteudo[indice];
        conteudo[indice] = null;
        return elemento;
    }
}
