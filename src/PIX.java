package Pizzaria;

public class PIX implements Pagamento{
	double Valor;
	
	public PIX(double Valor) {
		this.Valor = Valor;
	}
	@Override
	public void CalcularPreçoFinal() {
		double ValorFinal = this.Valor * 0.05;
		System.out.println("Valor final pelo PIX R$ "+ValorFinal);
	}
	@Override
	public String toString() {
		return "PIX Valor " + Valor;
	}
	

}
