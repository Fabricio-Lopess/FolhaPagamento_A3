package org.example;

public class colaborador {
    protected int matricula;
    protected String nome;
    protected double salarioBase;

    public colaborador(int matricula, String nome, double salarioBase)
    {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public double calcularSalarioFinal()
    {
        return salarioBase;
    }

    public void exibirDados()
    {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Salário Base: R$ " + salarioBase);
        System.out.println("Salário Final: R$ " + calcularSalarioFinal());
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double novoSalario) {
        this.salarioBase = novoSalario;
    }
}