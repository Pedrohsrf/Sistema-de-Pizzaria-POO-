package Pizzaria;

public class ClienteNormal extends Cliente {

	public ClienteNormal(String Nome, String Endereço, String CPF) {
		super(Nome, Endereço, CPF);
	}
	public ClienteNormal(String Nome, String Endereço, long Telefone) {
		super(Nome, Endereço, Telefone);
	}
	public void ExibirDados() {
		System.out.println("Nome: "+Nome);
		System.out.println("Endereço: "+Endereço);
		System.out.println("CPF: "+CPF);
		System.out.println("Telefone: "+Telefone);
	}
	@Override
	public String toString() {
		return "ClienteNormal Nome = " + Nome + "| Endereço = " + Endereço + "| CPF = " + CPF + "| Telefone = " + Telefone;
	}
	
}
