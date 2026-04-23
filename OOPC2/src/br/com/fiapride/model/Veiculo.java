package br.com.fiapride.model;

	public class Veiculo {
	    private String placa;  
	    private double peso;  
	    
	    public Veiculo(String placa, double peso) {
	        this.placa = placa;
	        this.setPeso(peso);
	    }

	    // Getters
	    public String getPlaca() {
	        return placa;
	    }

	    public double getPeso() {
	        return peso;
	    }

	    public void setPeso(double peso) {
	        if (peso > 0) {
	            this.peso = peso;
	        } else {
	            this.peso = 0.0;
	        }
	    }

	    public void setPl(String pl) {
	        this.placa = placa;
	    }
	}


