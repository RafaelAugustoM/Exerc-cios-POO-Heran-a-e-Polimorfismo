package entities;

public class PessoaFísica extends Contribuinte{
	
	private double gastosSaude;

	public PessoaFísica() {
		super();
	}
	
	public PessoaFísica(String name, double rendaAnual, double gastosSaude) {
		super(name, rendaAnual);
		this.gastosSaude = gastosSaude;
	}

	public double getGastosSaude() {
		return gastosSaude;
	}

	public void setGastosSaude(double gastosSaude) {
		this.gastosSaude = gastosSaude;
	}

	@Override
	public double impostoPg() {
		
		//double imposto = (getRendaAnual() < 20000.00) ? getRendaAnual() * 0.15 : getRendaAnual() * 0.25;
		
		if (getRendaAnual() < 20000) {
			return (getRendaAnual() * 0.15) - (gastosSaude * 0.5);
		}
		else {
			return (getRendaAnual() * 0.25) - (gastosSaude * 0.5);
		}
	}
}
