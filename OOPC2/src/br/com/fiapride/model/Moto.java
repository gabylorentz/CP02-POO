package br.com.fiapride.model;

	public class Moto extends Veiculo {
	    
	    private boolean bau;

	    public Moto(String placa, double peso, boolean bau) {
	        super(placa, peso);         
	        this.bau = bau;
	    }

	    public boolean bau() {
	        return this.bau;
	    }
	}

