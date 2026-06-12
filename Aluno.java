public class Aluno {
    private String nome;
    private String curso;
    private int idade;
    private double coeficiente;

    public Aluno(String nome, String curso, int idade, double coeficiente) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
        this.coeficiente = coeficiente;
    }

    public String getNome()       { return nome; }
    public String getCurso()      { return curso; }
    public int    getIdade()      { return idade; }
    public double getCoeficiente(){ return coeficiente; }

    @Override
    public String toString() {
        return "Aluno{nome='" + nome + "', curso='" + curso
                + "', idade=" + idade + ", coeficiente=" + coeficiente + "}";
    }
}
