public class Funcionario {
    private int id;
    private String nome;
    private double salarioBase;

    public Funcionario(int id,
                       String nome,
                       double salario) {
        this.nome = nome;
        this.id = id;
        this.salarioBase = salario;
    }
    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", id=" + id +
                ", salario=" + salarioBase +
                '}';
    }
}
