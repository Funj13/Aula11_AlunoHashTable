public class Main {
    public static void main(String[] args) {

        AlunoHashTable ht = new AlunoHashTable();

        System.out.println("Vazia? " + ht.isEmpty());
        System.out.println("Tamanho: " + ht.size());

        Aluno a1 = new Aluno("João",   "Engenharia", 20, 8.5);
        Aluno a2 = new Aluno("Maria",  "Direito",    22, 9.1);
        Aluno a3 = new Aluno("Carlos", "Medicina",   21, 7.8);
        Aluno a4 = new Aluno("Ana",    "Arquitetura",19, 9.5);

        ht.put("João",   "Engenharia", 20, a1);
        ht.put("Maria",  "Direito",    22, a2);
        ht.put("Carlos", "Medicina",   21, a3);
        ht.put("Ana",    "Arquitetura",19, a4);

        System.out.println("\nApós 4 inserções:");
        System.out.println("Tamanho: " + ht.size());
        System.out.println("Vazia? " + ht.isEmpty());

        System.out.println("\nBusca João: " + ht.get("João", "Engenharia", 20));
        System.out.println("Busca inexistente: " + ht.get("Pedro", "TI", 25));

        System.out.println("\nContém Maria? "
                + ht.containsKey("Maria", "Direito", 22));
        System.out.println("Contém Pedro? "
                + ht.containsKey("Pedro", "TI", 25));

        Aluno a1Atualizado = new Aluno("João", "Engenharia", 20, 9.9);
        ht.put("João", "Engenharia", 20, a1Atualizado);
        System.out.println("\nJoão após atualização: "
                + ht.get("João", "Engenharia", 20));
        System.out.println("Tamanho após update: " + ht.size());

        boolean removido = ht.remove("Carlos", "Medicina", 21);
        System.out.println("\nCarlos removido? " + removido);
        System.out.println("Tamanho após remoção: " + ht.size());
        System.out.println("Carlos ainda existe? "
                + ht.containsKey("Carlos", "Medicina", 21));

        boolean naoExistia = ht.remove("Pedro", "TI", 25);
        System.out.println("Remover Pedro (inexistente): " + naoExistia);

        System.out.println("\nInserindo 20 alunos para forçar redimensionamento...");
        for (int i = 0; i < 20; i++) {
            ht.put("Aluno" + i, "Curso" + i, i,
                   new Aluno("Aluno" + i, "Curso" + i, i, 5.0 + i * 0.1));
        }
        System.out.println("Tamanho após inserções em massa: " + ht.size());

        ht.clear();
        System.out.println("\nApós clear:");
        System.out.println("Tamanho: " + ht.size());
        System.out.println("Vazia? " + ht.isEmpty());

        AlunoHashTable htPequena = new AlunoHashTable(4);
        htPequena.put("A", "X", 1, new Aluno("A", "X", 1, 7.0));
        htPequena.put("B", "Y", 2, new Aluno("B", "Y", 2, 8.0));
        htPequena.put("C", "Z", 3, new Aluno("C", "Z", 3, 9.0));
        System.out.println("\nEstrutura interna:\n" + htPequena);
    }
}