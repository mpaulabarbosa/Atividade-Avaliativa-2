package com.mycompany.projeto;

public class Moto extends Veiculo implements Inspecionavel {
    private int cilindrada;
    private int avaliacao;
    
    public Moto(int cilindrada, String placa, String modelo, int anoFabricacao, double valorDiaria,double quilometragem, StatusVeiculo status) {

        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    /**
     * @return the cilindrada
     */
    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * @param cilindrada the cilindrada to set
     */
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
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
