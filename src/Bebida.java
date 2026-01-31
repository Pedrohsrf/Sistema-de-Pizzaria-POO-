package Pizzaria;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Bebida extends Produto implements Avaliação{
    private String CSVFile = "C:\\Users\\Pedro\\Documents\\DadosBebida.csv";
	private String Nome, Tamanho, Avaliação;

	public Bebida(String Tipo,String Nome, String Tamanho, double Preço) {
		super(Tipo, Preço);
		this.Nome = Nome;
		this.Tamanho = Tamanho;
		EscreverArquivo(CSVFile);
		LerArquivo(CSVFile);
	}
	public String getNome() {
		return Nome;
	}
	public void setNome(String nome) {
		Nome = nome;
	}
	public String getTamanho() {
		return Tamanho;
	}
	public void setTamanho(String tamanho) {
		Tamanho = tamanho;
	}

	@Override
	public void Avaliar(String Avaliação) {
		this.Avaliação = Avaliação;
	}

	@Override
	public String getNota() {
		return Avaliação;
	}
	public void EscreverArquivo(String caminho) {
        FileWriter writer = null;
        try {
            String separador = ";";
            writer = new FileWriter(caminho);
            writer.append(Nome+";");
            writer.append(Tamanho+";");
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
                System.out.println("Nome: " + dados[0] +
                                   "\nTamanho " + dados[1]);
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
}
