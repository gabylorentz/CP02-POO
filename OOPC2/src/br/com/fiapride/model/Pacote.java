package br.com.fiapride.model;

public class Pacote {
    private String codigo;
    private double carga;
    private String status;
    private String[] historico = new String[10]; // Suporta até 10 mudanças
    private int totalMudancas = 0;

    public Pacote(String codigo, double carga) {
        this.codigo = codigo;
        this.carga = carga;
        this.status = "PENDENTE";
        registrar("Pacote criado");
    }

    public void atualizarStatus(String novo) {
        String n = novo.toUpperCase();

        // Só permite mudar se seguir a ordem lógica
        if (this.status.equals("PENDENTE") && n.equals("POSTADO")) {
            mudar(n);
        } else if (this.status.equals("POSTADO") && n.equals("EM_TRANSITO")) {
            mudar(n);
        } else if (this.status.equals("EM_TRANSITO") && n.equals("ENTREGUE")) {
            mudar(n);
        } else {
            System.out.println("Mudanca de status invalida!");
        }
    }

    // Método auxiliar para efetivar a mudança
    private void mudar(String novoStatus) {
        this.status = novoStatus;
        registrar("Mudou para " + novoStatus);
    }

    // Registra no histórico sem precisar de List
    private void registrar(String texto) {
        if (totalMudancas < historico.length) {
            historico[totalMudancas] = texto;
            totalMudancas++;
        }
    }

    // Getters básicos
    public String getStatus() { return status; }
    public String getCodigo() { return codigo; }
    public double getCarga() { return carga; }
    
    public void imprimirHistorico() {
        for (int i = 0; i < totalMudancas; i++) {
            System.out.println("- " + historico[i]);
        }
    }
}