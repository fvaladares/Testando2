void main() {
    GerenciadorFuncionarios gf = new GerenciadorFuncionarios();

    String input = IO.readln("Informe o nome do funcionário: ");
    String nome = input;
    input = IO.readln("Informe o ID: ");
    Integer id = Integer.parseInt(input);
    input = IO.readln("Informe o salário: ");
    double salario = Double.parseDouble(input);

    gf.adicionarFuncionario(id, nome, salario);

    gf.exibirFuncionarios();

    Funcionario f = gf.removerFuncionario(101);
    if (f != null) {
        IO.println(String.format("%s removido com sucesso", f));
    } else  {
        IO.println("Registro não encontrado");
    }
}