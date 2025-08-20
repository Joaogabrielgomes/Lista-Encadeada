public class ListaEncadeada<T> {

    private No<T> inicio;
    private No<T> ultimo;
    private int tamanho = 0;

    public int getTamanho() {
        return tamanho;
    }

    // Adicionar no fim da lista
    public void adicionar(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (tamanho == 0) {
            inicio = novoNo;
            ultimo = novoNo;
        } else {
            ultimo.setProximo(novoNo);
            ultimo = novoNo;
        }
        tamanho++;
    }

    // Adicionar em uma posição específica
    public void adicionar(int posicao, T elemento) {
        if (posicao < 0 || posicao > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }

        if (posicao == 0) {
            No<T> novoNo = new No<>(elemento, inicio);
            inicio = novoNo;
            if (tamanho == 0) ultimo = novoNo;
        } else if (posicao == tamanho) {
            adicionar(elemento);
            return;
        } else {
            No<T> anterior = getNo(posicao - 1);
            No<T> novoNo = new No<>(elemento, anterior.getProximo());
            anterior.setProximo(novoNo);
        }
        tamanho++;
    }

    // Buscar elemento por posição
    public T buscar(int posicao) {
        return getNo(posicao).getElemento();
    }

    // Buscar nó auxiliar (interno)
    private No<T> getNo(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }

        No<T> atual = inicio;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }
        return atual;
    }

    // Remover primeiro elemento
    public void removerInicio() {
        if (tamanho == 0) throw new IllegalStateException("Lista vazia!");

        inicio = inicio.getProximo();
        tamanho--;
        if (tamanho == 0) ultimo = null;
    }

    // Remover último elemento
    public void removerFim() {
        if (tamanho == 0) throw new IllegalStateException("Lista vazia!");

        if (tamanho == 1) {
            inicio = null;
            ultimo = null;
        } else {
            No<T> penultimo = getNo(tamanho - 2);
            penultimo.setProximo(null);
            ultimo = penultimo;
        }
        tamanho--;
    }

    // Remover em posição específica
    public void remover(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }

        if (posicao == 0) {
            removerInicio();
        } else if (posicao == tamanho - 1) {
            removerFim();
        } else {
            No<T> anterior = getNo(posicao - 1);
            anterior.setProximo(anterior.getProximo().getProximo());
            tamanho--;
        }
    }

    // Exibir elementos (A -> B -> C -> null)
    public void exibir() {
        if (tamanho == 0) {
            System.out.println("Lista vazia.");
            return;
        }

        No<T> atual = inicio;
        while (atual != null) {
            System.out.print(atual.getElemento() + " -> ");
            atual = atual.getProximo();
        }
        System.out.println("null");
    }
}
