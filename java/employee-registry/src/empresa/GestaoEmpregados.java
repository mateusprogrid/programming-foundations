package empresa;
public class GestaoEmpregados {
    public static void main(String[] args) {
        Empregado e1 = new Empregado("Paulo Silva", "Gerente Financeiro", 15400.00);

        Empregado e2 = new Empregado();
        e2.setNome("Ana Paula");
        e2.setCargo("Analista de Sistemas Senior");
        e2.setSalario(10700.00);

        System.out.println("---- Empregado e1 ----");
        e1.ImprimeEmpregado();

        System.out.println("---- Empregado e2 ----");
        e2.ImprimeEmpregado();

        Empregado.TotalEmpregados();
    }
}
