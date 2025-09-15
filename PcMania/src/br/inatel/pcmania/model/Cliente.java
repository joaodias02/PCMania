package br.inatel.pcmania.model;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador[] computadoresComprados;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.computadoresComprados = new Computador[10]; // Limite de 10 computadores por compra
    }

    public void adicionarComputador(Computador computador) {
        for (int i = 0; i < computadoresComprados.length; i++) {
            if (computadoresComprados[i] == null) {
                computadoresComprados[i] = computador;
                break;
            }
        }
    }

    public float calculaTotalCompra() {
        float total = 0.0f;
        for (Computador computador : computadoresComprados) {
            if (computador != null) {
                total += computador.getPreco();
            }
        }
        return total;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public Computador[] getComputadoresComprados(){
        return this.computadoresComprados;
    }
}