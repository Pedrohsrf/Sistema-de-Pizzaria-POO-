package Pizzaria;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Pedido implements Entrega {
	private String csvFile = "C:\\Users\\Pedro\\Documents\\DadosdoCadastro.csv";
    public List<Produto> Carrinho = new ArrayList<>();
    Cliente Cliente;

    public Pedido(Cliente Cliente) {
    	this.Cliente = Cliente;
    }

    public void AdicionarProduto(Produto NovoProduto) {
        Carrinho.add(NovoProduto);
    }
    public void LimparCarrinho() {
    	Carrinho.removeAll(Carrinho);
    }
    
    public double CalcularTotal() {
        double total = 0;
        for (Produto item : Carrinho) {
            total += item.getPreço();
        }
        total -= Cliente.getDesconto();
        return total;
    }
    public String ExibirPedido() {
        String Mensagem  = ("Itens do pedido:");
        for (Produto Itens : Carrinho) {
            Mensagem += ("\n- " + Itens.getTipo() + ": R$ " + Itens.getPreço());
        }
        Mensagem += ("\nTotal: R$" + CalcularTotal());
		return Mensagem;
    }
	@Override
	public double CalcularTaxaDeEntrega() {
		double PreçoComaEntrega = CalcularTotal() + Entrega.TaxaDeEntrega;
		return PreçoComaEntrega;
		
	}
	@Override
	public String LocaldeEntrega() {
		return Cliente.getEndereco();
		}
	
}
