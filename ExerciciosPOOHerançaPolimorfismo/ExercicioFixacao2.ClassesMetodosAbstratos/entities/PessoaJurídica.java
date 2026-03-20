package entities;

public class PessoaJurídica extends Contribuinte{
	
	private int numeroFunc;
	
	public PessoaJurídica() {
		super();
	}

	public PessoaJurídica(String name, double rendaAnual, int numeroFunc) {
		super(name, rendaAnual);
		this.numeroFunc = numeroFunc;
	}

	public int getNumeroFunc() {
		return numeroFunc;
	}

	public void setNumeroFunc(int numeroFunc) {
		this.numeroFunc = numeroFunc;
	}

	@Override
	public double impostoPg() {
		if (numeroFunc > 10) { 
			return getRendaAnual() * 0.14;
		}
		else {
			return getRendaAnual() * 0.16;
		}
	}
}
