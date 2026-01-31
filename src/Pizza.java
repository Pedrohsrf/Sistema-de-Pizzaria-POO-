package Pizzaria;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pizza extends Produto implements Avaliação {
    private String CSVFile = "C:\\Users\\Pedro\\Documents\\DadosPizza.csv";
    private String Nome, Borda, Ingredientes, Tamanho, Avaliação;
    private double Preço;
    ArrayList<String> IngredientesIncrementados = new ArrayList<>();

    public Pizza(String Tipo, String Nome, String Borda, String Ingredientes, String Tamanho, double Preço) {
        super(Tipo, Preço);
        this.Nome = Nome;
        this.Borda = Borda;
        this.Ingredientes = Ingredientes;
        this.Tamanho = Tamanho;
        this.Preço = Preço;
        EscreverArquivo(CSVFile);
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getBorda() {
        return Borda;
    }

    public void setBorda(String borda) {
        Borda = borda;
    }

    public String getIngredientes() {
        return Ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        Ingredientes = ingredientes;
    }

    public String getTamanho() {
        return Tamanho;
    }

    public void setTamanho(String tamanho) {
        Tamanho = tamanho;
    }

    public double getPreço() {
        return Preço;
    }

    public void setPreço(double preço) {
        Preço = preço;
    }

    public ArrayList<String> getIngredientesIncrementados() {
        return IngredientesIncrementados;
    }

    public void setIngredientesIncrementados(ArrayList<String> ingredientesIncrementados) {
        IngredientesIncrementados = ingredientesIncrementados;
    }

    public void AdicionarIngredientes(String NovoIngrediente) {
        if (IngredientesIncrementados.contains(NovoIngrediente)) {
            System.out.println("O Ingrediente já está contido na pizza!");
        } else {
            IngredientesIncrementados.add(NovoIngrediente);
            this.Preço = Preço + 3.00;
            System.out.println("Ingrediente adicionado!");
        }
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
            writer.append(Borda+";");
            writer.append(Ingredientes+";");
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
                if (dados.length < 3) {
                    System.out.println("Linha mal formatada: " + linha);
                    continue;
                }
                System.out.println("Nome: " + dados[0] +
                                   "\nBorda: " + dados[1] +
                                   "\nIngredientes: " + dados[2]);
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