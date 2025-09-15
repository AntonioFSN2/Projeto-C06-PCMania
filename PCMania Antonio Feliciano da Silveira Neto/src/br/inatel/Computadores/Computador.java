package br.inatel.Computadores;

public class Computador {
    private String marca;
    private float preco;
    private SistemaOperacional sistema;
    private MemoriaUSB memoria;   // 0..1
    private HardwareBasico[] hardware; // 1..*


    public Computador(String marca, float preco, SistemaOperacional sistema, HardwareBasico[] hardware) {
        this.marca = marca;
        this.preco = preco;
        this.sistema = sistema;
        this.hardware = hardware;
    }

    public void mostraPCConfigs() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Preco: R$" + this.preco);
        System.out.println("Sistema: " + this.sistema.getNome());
        System.out.println("Memoria Externa: " + this.memoria.getNome());
        for(int i = 0; i < this.hardware.length; i++){
            System.out.println("Peça do Hardware: " + this.hardware[i].getNome());//
        }
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoria = musb;
    }

    public float getPreco() {
        return preco;
    }
}
