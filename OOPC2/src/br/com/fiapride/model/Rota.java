package br.com.fiapride.model;

public class Rota {
    private Pacote p1; 
    private Veiculo v1;
    
    public Rota(Pacote pacoteInformado, Veiculo veiculoInformado) {
        this.p1 = pacoteInformado;
        this.v1 = veiculoInformado;
    }

    public void iniciarViagem() {
  
        if (p1.getCarga() <= v1.getPeso()) {
            System.out.println("Veículo " + v1.getPlaca() + " comporta a carga.");
             
            p1.atualizarStatus("POSTADO");
            p1.atualizarStatus("EM_TRANSITO"); 
            
            exibirResumo();
        } else {
            System.out.println("ALERTA: O pacote " + p1.getCodigo() + " (" + p1.getCarga() + "kg) " +
                               "excede a capacidade de " + v1.getPeso() + "kg do veículo " + v1.getPlaca());
            
            System.out.println("Status atual permanece: " + p1.getStatus());
        }
    }

    private void exibirResumo() {
        System.out.println("Relatório de Viagem:");
        System.out.println("-> Código: " + p1.getCodigo());
        System.out.println("-> Veículo: " + v1.getPlaca());
        System.out.println("-> Status Final: " + p1.getStatus());
        System.out.println("----------------------------");
    }

    // Getters e Setters
    public void setP1(Pacote p1) { this.p1 = p1; }
    public void setV1(Veiculo v1) { this.v1 = v1; }
    public Pacote getP1() { return p1; }
    public Veiculo getV1() { return v1; }
}