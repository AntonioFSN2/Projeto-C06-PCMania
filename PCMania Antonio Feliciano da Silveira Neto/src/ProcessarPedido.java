import br.inatel.Computadores.Computador;

public class ProcessarPedido {

    public static void enviarPedido(Computador[] carrinho) {
        if (carrinho== null || carrinho.length == 0) {
            System.out.println("Nenhum computador no pedido");
        } else {
            System.out.println("Pedido enviado...");
        }
    }
}
