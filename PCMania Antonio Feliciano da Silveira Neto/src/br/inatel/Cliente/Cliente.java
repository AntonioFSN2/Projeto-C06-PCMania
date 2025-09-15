package br.inatel.Cliente;
import br.inatel.Computadores.Computador;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador[] comprados;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void setComprados(Computador[] comprados) {
        this.comprados = comprados;
    }

    public float calculaTotalCompra(){
        float total = 0;
        for(int i = 0; i < comprados.length; i++){
            if(comprados[i] != null){
                total += comprados[i].getPreco();
            }
        }
        return total;
    }
}
