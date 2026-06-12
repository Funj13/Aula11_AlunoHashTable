public class AlunoHashTable {

    private static class Node {
        String chave;
        Aluno  valor;
        Node   proximo;

        Node(String chave, Aluno valor) {
            this.chave    = chave;
            this.valor    = valor;
            this.proximo  = null;
        }
    }

    private static final int    CAPACIDADE_INICIAL = 16;
    private static final double FATOR_DE_CARGA     = 0.75;

    private Node[] tabela;
    private int    tamanho;
    private int    capacidade;

    public AlunoHashTable() {
        this(CAPACIDADE_INICIAL);
    }

    public AlunoHashTable(int capacidadeInicial) {
        if (capacidadeInicial <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser > 0");
        }
        this.capacidade = capacidadeInicial;
        this.tabela     = new Node[this.capacidade];
        this.tamanho    = 0;
    }

    private int hashFunction(String chave, int tam) {
        long hash  = 0;
        long primo = 31;
        long pot   = 1;
        for (int i = 0; i < chave.length(); i++) {
            hash += chave.charAt(i) * pot;
            pot  *= primo;
        }
        return (int)(Math.abs(hash) % tam);
    }

    private String construirChave(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        if ((double)(tamanho + 1) / capacidade > FATOR_DE_CARGA) {
            redimensionar();
        }

        String chave  = construirChave(nome, curso, idade);
        int    indice = hashFunction(chave, capacidade);

        Node atual = tabela[indice];
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                atual.valor = aluno;
                return;
            }
            atual = atual.proximo;
        }

        Node novoNo    = new Node(chave, aluno);
        novoNo.proximo = tabela[indice];
        tabela[indice] = novoNo;
        tamanho++;
    }

    public Aluno get(String nome, String curso, int idade) {
        String chave  = construirChave(nome, curso, idade);
        int    indice = hashFunction(chave, capacidade);

        Node atual = tabela[indice];
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                return atual.valor;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean remove(String nome, String curso, int idade) {
        String chave  = construirChave(nome, curso, idade);
        int    indice = hashFunction(chave, capacidade);

        Node anterior = null;
        Node atual    = tabela[indice];

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                if (anterior == null) {
                    tabela[indice] = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual    = atual.proximo;
        }
        return false;
    }

    public boolean containsKey(String nome, String curso, int idade) {
        return get(nome, curso, idade) != null;
    }

    public int size() {
        return tamanho;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public void clear() {
        tabela    = new Node[capacidade];
        tamanho   = 0;
    }

    private void redimensionar() {
        int    novaCapacidade = capacidade * 2;
        Node[] novaTabela     = new Node[novaCapacidade];

        for (int i = 0; i < capacidade; i++) {
            Node atual = tabela[i];
            while (atual != null) {
                Node proximo   = atual.proximo;
                int  novoIndice = hashFunction(atual.chave, novaCapacidade);

                atual.proximo       = novaTabela[novoIndice];
                novaTabela[novoIndice] = atual;

                atual = proximo;
            }
        }

        tabela    = novaTabela;
        capacidade = novaCapacidade;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AlunoHashTable{tamanho=").append(tamanho)
          .append(", capacidade=").append(capacidade).append("}\n");

        for (int i = 0; i < capacidade; i++) {
            if (tabela[i] != null) {
                sb.append("  bucket[").append(i).append("]: ");
                Node atual = tabela[i];
                while (atual != null) {
                    sb.append("[").append(atual.chave).append(" -> ")
                      .append(atual.valor).append("]");
                    if (atual.proximo != null) sb.append(" -> ");
                    atual = atual.proximo;
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}