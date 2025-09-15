package br.inatel.pcmania.model;

public class Computador {
    private String marca;
    private float preco;
    private SistemaOperacional sistemaOperacional;
    private HardwareBasico[] hardwaresBasicos;
    private MemoriaUSB memoriaUSB;

    public Computador(String marca, float preco, SistemaOperacional so, HardwareBasico[] hb) {
        this.marca = marca;
        this.preco = preco;
        this.sistemaOperacional = so;
        this.hardwaresBasicos = hb;
    }

    public void mostraPCConfigs() {
        System.out.println("\n");
        System.out.println("Marca: " + this.marca);
        System.out.println("Preço: R$ " + String.format("%.2f", this.preco));
        System.out.println("Sistema Operacional: " + this.sistemaOperacional.getNome() + " (" + this.sistemaOperacional.getTipo() + " bits)");

        for (HardwareBasico hardware : hardwaresBasicos) {
            if (hardware.getNome().contains("Core")) {
                System.out.println("Processador: " + hardware.getNome() + " (" + (int) hardware.getCapacidade() + " Mhz)");
            } else if (hardware.getNome().contains("RAM")) {
                System.out.println("Memória RAM: " + (int) hardware.getCapacidade() + " Gb");
            } else if (hardware.getNome().contains("HD")) {
                if (hardware.getCapacidade() < 1000) {
                    System.out.println("Armazenamento: " + (int) hardware.getCapacidade() + " Gb de HD");
                } else {
                    System.out.println("Armazenamento: " + (int) (hardware.getCapacidade() / 1000) + " Tb de HD");
                }
            }
        }

        if (memoriaUSB != null) {
            System.out.println("Acompanha: " + this.memoriaUSB.getNome() + " de " + this.memoriaUSB.getCapacidade() + "Gb");
        }
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoriaUSB = musb;
    }

    public float getPreco() {
        return preco;
    }
}