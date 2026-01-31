package Pizzaria;

public abstract class Cliente {
	String Nome, Endereço, CPF;
	long Telefone;

    public Cliente(String Nome, String Endereço, String CPF) {
        this.Nome = Nome;
        this.Endereço = Endereço;
        this.CPF = CPF;
        this.Telefone = 0;
    }
    public Cliente(String Nome, String Endereço, long Telefone) {
        this.Nome = Nome;
        this.Endereço = Endereço;
        this.Telefone = Telefone;
        this.CPF = "Não Informado";
    }

	public String getNome() {
		return Nome;
	}

	public void setNome(String nome) {
		this.Nome = nome;
	}

	public String getEndereco() {
		return Endereço;
	}

	public void setEndereco(String endereco) {
		this.Endereço = endereco;
	}

	public String getCpf() {
		return CPF;
	}

	public void setCpf(String cpf) {
		this.CPF = cpf;
	}
	
	public double getDesconto() {
		return 0.0;
	}

	abstract void ExibirDados();

	@Override
	public String toString() {
		return "Cliente Nome = " + Nome + "| Endereço = " + Endereço + "| CPF = " + CPF + "| Telefone = " + Telefone;
	}

}
