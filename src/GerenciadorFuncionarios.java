import java.util.HashMap;

public class GerenciadorFuncionarios {
    private HashMap<Integer, Funcionario> funcionarios;

    public GerenciadorFuncionarios() {
        this.funcionarios = new HashMap<>();
    }

    public void adicionarFuncionario(int id,
                                     String nome,
                                     double salario) {
        Funcionario funcionario = new Funcionario(id,
                nome,
                salario);

        funcionarios.put(id, funcionario);
    }

    public void exibirFuncionarios() {
        if (funcionarios.isEmpty()) {
            IO.println("Nenhum funcionário está cadastrado no sistema");
        } else {
            funcionarios.forEach((key, value) -> {
                IO.println(String.format("%s", value));
            });

            for (Funcionario f : funcionarios.values()) {
                IO.println(String.format("%s", f));
            }
        }
    }

    public Funcionario removerFuncionario(int id) {
        if(funcionarios.containsKey(id)) {
            Funcionario f = funcionarios.remove(id);
            return f;
        } else {
            return null;
        }
    }
}
