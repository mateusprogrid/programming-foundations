package empresa;
public class Empregado {
    private static int proximoCodigo = 1;
    private static int totalEmpregados = 0;

    private int codigo;
    private String nome;
    private String cargo;
    private double salario;

    public Empregado() {
        this.codigo = proximoCodigo++;
        totalEmpregados++;
    }

    public Empregado(String nome, String cargo, double salario) {
        this.codigo = proximoCodigo++;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        totalEmpregados++;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setSalario(double salario) { this.salario = salario; }

    public void ImprimeEmpregado() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: R$ " + salario);
    }

    public static void TotalEmpregados() {
        System.out.println("Total de empregados: " + totalEmpregados);
    }
}
