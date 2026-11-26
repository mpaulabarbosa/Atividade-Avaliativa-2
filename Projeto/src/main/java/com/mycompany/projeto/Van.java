package com.mycompany.projeto;

public class Van extends Veiculo implements Inspecionavel, Avaliavel {
    private int quantidadeMaxima;
    private int avaliacao;
    
    public Van(int avaliacao, int quantidadeMaxima, String placa, String modelo, int anoFabricacao, double valorDiaria,double quilometragem, StatusVeiculo status) {

        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quantidadeMaxima = quantidadeMaxima;
        this.avaliacao = avaliacao;
    }

    /**
     * @return the quantidadeMaxima
     */
    public int getQuantidadeMaxima() {
        return quantidadeMaxima;
    }

    /**
     * @param quantidadeMaxima the quantidadeMaxima to set
     */
    public void setQuantidadeMaxima(int quantidadeMaxima) {
        this.quantidadeMaxima = quantidadeMaxima;
    }
    
    
    @Override
    public void avaliar(int nota) {
        this.setAvaliacao(nota);
    }

    /**
     * @return the avaliacao
     */
    public int getAvaliacao() {
        return avaliacao;
    }

    /**
     * @param avaliacao the avaliacao to set
     */
    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }
    
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Placa: " + getPlaca() + "Modelo: " + getModelo() + "Ano fabricação: " + getAnoFabricacao() + "Diaria: " + getValorDiaria() + "Quilometragem: " + getQuilometragem() + "Status:" + getStatus() );
    }
    
}
