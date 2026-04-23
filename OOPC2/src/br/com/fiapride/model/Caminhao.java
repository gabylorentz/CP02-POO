package br.com.fiapride.model;

public class Caminhao extends Veiculo {
	private int eixos;
	
	public Caminhao(String placa, double peso, int eixos) {
		super(placa, peso);
		
		this.setEixos(eixos);	
	}
		public int getEixos() {
		return this.eixos;
}
		private void setEixos(int eixos) {
			this.eixos = eixos;
		}
}
