package Pizzaria;

public class ClientePlus extends Cliente {
	double Desconto;
	
	public ClientePlus(String Nome, String Endereço, String CPF) {
		super(Nome, Endereço, CPF);
		this.Desconto = 10.00;
	}
	
	public ClientePlus(String Nome, String Endereço, long Telefone) {
		super(Nome, Endereço, Telefone);
		this.Desconto = 10.00;
	}
	
	public double getDesconto() {
		return Desconto;
	}

	@Override
	public void ExibirDados() {
		System.out.println("Nome: "+Nome);
		System.out.println("Endereço: "+Endereço);
		System.out.println("CPF: "+CPF);
		System.out.println("Telefone: "+Telefone);
		System.out.println("Desconto: R$ " + Desconto);
	}

	@Override
	public String toString() {
		return "ClientePlus Nome = " + Nome + "| Endereço = " + Endereço + "| CPF = " + CPF + "| Telefone = " + Telefone +"| Desconto = " +Desconto;
	}
}
