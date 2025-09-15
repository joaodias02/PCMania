package br.inatel.pcmania.main;

import br.inatel.pcmania.model.Cliente;
import br.inatel.pcmania.model.Computador;
import br.inatel.pcmania.model.HardwareBasico;
import br.inatel.pcmania.model.MemoriaUSB;
import br.inatel.pcmania.model.SistemaOperacional;
import br.inatel.pcmania.util.ProcessarPedido;
import java.util.Scanner;

public class PCMania {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Cliente cliente = new Cliente("Bebel", "1236969");


        float precoPromo1 = 458.00f;
        float precoPromo2 = 458.00f + 1234.00f;
        float precoPromo3 = 458.00f + 5678.00f;


        // Promocao 1
        HardwareBasico[] hb1 = {
                new HardwareBasico("Pentium Core i3", 2200),
                new HardwareBasico("Memoria RAM", 8),
                new HardwareBasico("HD", 500)
        };
        SistemaOperacional so1 = new SistemaOperacional("macOS Sequoia", 64);
        Computador promo1 = new Computador("Apple", precoPromo1, so1, hb1);
        promo1.addMemoriaUSB(new MemoriaUSB("Pen-drive", 16));

        // Promocao 2
        HardwareBasico[] hb2 = {
                new HardwareBasico("Pentium Core i5", 3370),
                new HardwareBasico("Memoria RAM", 16),
                new HardwareBasico("HD", 1000) // 1Tb = 1000Gb
        };
        SistemaOperacional so2 = new SistemaOperacional("Windows 8", 64);
        Computador promo2 = new Computador("Samsung", precoPromo2, so2, hb2);
        promo2.addMemoriaUSB(new MemoriaUSB("Pen-drive", 32));

        // Promocao 3
        HardwareBasico[] hb3 = {
                new HardwareBasico("Pentium Core i7", 4500),
                new HardwareBasico("Memoria RAM", 32),
                new HardwareBasico("HD", 2000) // 2Tb = 2000Gb
        };
        SistemaOperacional so3 = new SistemaOperacional("Windows 10", 64);
        Computador promo3 = new Computador("Dell", precoPromo3, so3, hb3);
        promo3.addMemoriaUSB(new MemoriaUSB("HD Externo", 1000)); // 1Tb


        int opcao;
        System.out.println("Escolha sua promocao!");
        promo1.mostraPCConfigs();
        promo2.mostraPCConfigs();
        promo3.mostraPCConfigs();

        do {
            System.out.print("\nDigite o numero da promocao desejada (1, 2 ou 3) ou 0 para finalizar a compra: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    cliente.adicionarComputador(promo1);
                    System.out.println("Promocao 1 adicionada ao carrinho!");
                    break;
                case 2:
                    cliente.adicionarComputador(promo2);
                    System.out.println("Promocao 2 adicionada ao carrinho!");
                    break;
                case 3:
                    cliente.adicionarComputador(promo3);
                    System.out.println("Promocao 3 adicionada ao carrinho!");
                    break;
                case 0:
                    System.out.println("Compra finalizada.");
                    break;
            }
        } while (opcao != 0);

        System.out.println("Resumo da compra");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("\nComputadores Adquiridos:");

        for(Computador c : cliente.getComputadoresComprados()){
            if(c != null){
                c.mostraPCConfigs();
            }
        }

        System.out.println(String.format("TOTAL DA COMPRA: R$ %.2f", cliente.calculaTotalCompra()));
        ProcessarPedido.enviar(cliente.getComputadoresComprados());
        scanner.close();
    }
}