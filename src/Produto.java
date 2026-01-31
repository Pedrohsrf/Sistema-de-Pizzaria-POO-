package Pizzaria;

public abstract class Produto {
	private String Tipo;
	private double Preço;
	public Produto(String Tipo, double Preço) {
		this.Tipo = Tipo;
		this.Preço = Preço;
	}
	public String getTipo() {
		return Tipo;
	}
	public void setTipo(String tipo) {
		Tipo = tipo;
	}
	public double getPreço() {
		return Preço;
	}
	public void setPreço(double preço) {
		Preço = preço;
	}
	@Override
	public String toString() {
		return "Produto Tipo = " + Tipo + "| Preço = " + Preço;
	}
}
