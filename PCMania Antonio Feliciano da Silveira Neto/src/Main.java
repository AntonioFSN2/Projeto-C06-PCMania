import br.inatel.Cliente.Cliente;
import br.inatel.Computadores.Computador;
import br.inatel.Computadores.HardwareBasico;
import br.inatel.Computadores.MemoriaUSB;
import br.inatel.Computadores.SistemaOperacional;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        //Cadastrando os PCs
        HardwareBasico listahardware1[] = {
                new HardwareBasico("Pentium Core i3", 2200),
                new HardwareBasico("8Gb de Memoria Ram",8),
                new HardwareBasico("500Gb de HD", 500),
        };
        SistemaOperacional so1 = new SistemaOperacional("macOS sequoia", 64);
        MemoriaUSB memoria1 = new MemoriaUSB("Pen-drive de 16Gb", 16);
        Computador promo1 = new Computador("Apple",2122, so1, listahardware1);
        promo1.addMemoriaUSB(memoria1);

        HardwareBasico listahardware2[] = {
                new HardwareBasico("Pentium Core i5", 3370),
                new HardwareBasico("16 Gb de Memoria Ram",16),
                new HardwareBasico("1Tb de HD", 1000),
        };
        SistemaOperacional so2 = new SistemaOperacional("Windows 8", 64);
        MemoriaUSB memoria2 = new MemoriaUSB("Pend-drive de 32Gb", 32);
        Computador promo2 = new Computador("Samsung",3356, so2, listahardware2);//2122+1234 = 3356
        promo2.addMemoriaUSB(memoria2);

        HardwareBasico listahardware3[] = {
                new HardwareBasico("Pentium Core i7", 4500),
                new HardwareBasico("32Gb de Memoria Ram",32),
                new HardwareBasico("2Tb de HD", 2000),
        };
        SistemaOperacional so3 = new SistemaOperacional("Windows 10", 64);
        MemoriaUSB memoria3 = new MemoriaUSB("Hd externo de 1Tb",1000);
        Computador promo3 = new Computador("Dell",7800, so3, listahardware3);//2122+5678=7800
        promo3.addMemoriaUSB(memoria3);


        //Cadastra o cliente
        String nomeCliente = "Antonio Feliciano da Silveira Neto";
        String cpfCliente = "2122";
        Cliente cliente = new Cliente(nomeCliente, cpfCliente);

        Computador[] carrinho = new Computador[100];
        int qtdComprada = 0;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nDigite quais promoções deseja comprar (0 para finalizar):");
            System.out.println("\n1 - Promoção 1:");
            promo1.mostraPCConfigs();
            System.out.println("2 - Promoção 2:");
            promo2.mostraPCConfigs();
            System.out.println("3 - Promoção 3:");
            promo3.mostraPCConfigs();
            System.out.println("0 - Finalizar compra");
            System.out.print("Opção: ");

            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    carrinho[qtdComprada++] = promo1;
                    System.out.println("Promoção 1 adicionada.");
                    break;
                case 2:
                    carrinho[qtdComprada++] = promo2;
                    System.out.println("Promoção 2 adicionada.");
                    break;
                case 3:
                    carrinho[qtdComprada++] = promo3;
                    System.out.println("Promoção 3 adicionada.");
                    break;
                case 0:
                    if(qtdComprada >= 2){
                        break;
                    } else{
                        System.out.println("Você deve comprar no minimo 2 computadores!");
                        opcao = 1;
                        continue;
                    }
                default:
                    System.out.println("Opção inválida.");
            }
        }

        cliente.setComprados(carrinho);
        ProcessarPedido.enviarPedido(carrinho);

        float total = cliente.calculaTotalCompra();
        System.out.println("\nTotal da Compra: R$ " + total);

    }
}
