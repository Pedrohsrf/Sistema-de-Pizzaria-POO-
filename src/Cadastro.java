package Pizzaria;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

import javax.swing.JOptionPane;

public class Cadastro {
	private String CSVFile = "C:\\Users\\Pedro\\Documents\\DadosdoCadastro.csv";
	private String Email, Senha, Nome, Endereço, CPF;
	private long Telefone;
	static HashMap<String, String> EmaileSenhaDoCliente = new HashMap<>();
	static HashMap<String,ClienteNormal> ClientesCadastradosNormais = new HashMap<>();
	static HashMap<String,ClientePlus> ClientesCadastradosPlus = new HashMap<>();
	
	public Cadastro(String Email, String Senha, String Nome, String Endereço, String CPF) {
		this.Email = Email;
		this.Senha = Senha;
		this.Nome = Nome;
		this.Endereço = Endereço;
		this.CPF = CPF;
	}
	public Cadastro(String Email, String Senha, String Nome, String Endereço, long Telefone) {
		this.Email = Email;
		this.Senha = Senha;
		this.Nome = Nome;
		this.Endereço = Endereço;
		this.Telefone = Telefone;
	}
	
	public void Cadastrar() {
		if(EmaileSenhaDoCliente.containsKey(Email)) {
			System.out.println("Email já cadastrado");
			JOptionPane.showMessageDialog(null, "Email já cadastrado");
		}
		else {
			EmaileSenhaDoCliente.put(Email, Senha);
			ClienteNormal Cliente = new ClienteNormal(Nome, Endereço, CPF);
			ClientesCadastradosNormais.put(Email, Cliente);
			System.out.println("Cadastro cliente NORMAL realizado com sucesso!");
	        JOptionPane.showMessageDialog(null, "\nCliente NORMAL realizado com sucesso!\n"+Cadastro.ClientesCadastradosNormais );
	        new EscolhaPizzaNormal(Cliente).setVisible(true);
	        new InterfaceGrafica().dispose();
		    EscreverArquivo(CSVFile);
		    LerArquivo(CSVFile);
		}
	}
	public void CadastrarPlus() {
		if(EmaileSenhaDoCliente.containsKey(Email)) {
			System.out.println("Email já cadastrado");
			JOptionPane.showMessageDialog(null, "Email já cadastrado");
		}
		else {
			EmaileSenhaDoCliente.put(Email, Senha);
			ClientePlus Cliente = new ClientePlus(Nome, Endereço, CPF);
			ClientesCadastradosPlus.put(Email, Cliente);
			System.out.println("Cadastro cliente PLUS realizado com sucesso!");
	        JOptionPane.showMessageDialog(null, "\nCliente PLUS realizado com sucesso!\n"+Cadastro.ClientesCadastradosPlus);
	        new EscolhaPizzaPlus(Cliente).setVisible(true);
	        new InterfaceGrafica().dispose();
		    EscreverArquivo(CSVFile);
		    LerArquivo(CSVFile);
		}
	}
	
	
	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getSenha() {
		return Senha;
	}

	public void setSenha(String senha) {
		Senha = senha;
	}
	public void EscreverArquivo(String caminho) {
        FileWriter writer = null;
        try {
        	String separador = ";";
            writer = new FileWriter(caminho);
            writer.append(Email+";");
            writer.append(Senha+";");
            writer.append(Nome+";");
            writer.append(Endereço+";");
            writer.append(CPF+";");
            System.out.println("Arquivo CSV criado com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (writer != null) writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void LerArquivo(String caminho) {
    	BufferedReader reader = null;
    	String linha = "";
    	String separador = ";";

    	try {
    	    reader = new BufferedReader(new FileReader(caminho));
    	    while ((linha = reader.readLine()) != null) {
    	        String[] dados = linha.split(separador);
    	        if (dados.length < 5) {
    	            System.out.println("Linha mal formatada: " + linha);
    	            continue;
    	        }
        	        System.out.println("Email: " + dados[0] +
        	                           "\nSenha: " + dados[1] +
        	                           "\nNome: " + dados[2] +
        	                           "\nEndereço: " + dados[3] +
        	                           "\nCPF: " + dados[4] + "\n");
    	    }
    	} catch (IOException e) {
    	    e.printStackTrace();
    	} finally {
    	    if (reader != null) {
    	        try {
    	            reader.close();
    	        } catch (IOException e) {
    	            e.printStackTrace();
    	        }
    	    }
    	}
    }

	@Override
	public String toString() {
		return " ClientesCadastrados = " + ClientesCadastradosNormais + "Clientes Existentes = "+ ClientesCadastradosPlus +"]";
	}
	
}

