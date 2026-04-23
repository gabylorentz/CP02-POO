package br.com.fiapride.main;

import br.com.fiapride.model.Pacote;
import br.com.fiapride.model.Caminhao;
import br.com.fiapride.model.Rota;

public class SistemaPrincipal {
    public static void main(String[] args) {
        
    	//Dados do Veiculo
        Caminhao caminhao_1 = new Caminhao("ABC1234", 1000.0, 3);
        //Dados do pacote
        Pacote pacote_1 = new Pacote("BR999", 10.5);
        //Criando a rota
        Rota r = new Rota(pacote_1, caminhao_1);

        r.iniciarViagem(); 
    }
}