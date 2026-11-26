package com.mycompany.projeto;

public class Carro extends Veiculo implements Avaliavel {
    private int quantidadePortas;
    private int avaliacao;

    public Carro(int avaliacao, int quantidadePortas, String placa, String modelo, int anoFabricacao, double valorDiaria,double quilometragem, StatusVeiculo status) {

        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.avaliacao = avaliacao;
        this.quantidadePortas = quantidadePortas;
    }
    /**
     * @return the quantidadePortas
     */
    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    /**
     * @param quantidadePortas the quantidadePortas to set
     */
    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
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
    public void avaliar(int nota) {
        this.avaliacao = nota;
    }
    
    @Override
    public void exibirDetalhes(){
        System.out.println("Placa: " + getPlaca() + "Modelo: " + getModelo() + "Ano fabricação: " + getAnoFabricacao() + "Diaria: " + getValorDiaria() + "Quilometragem: " + getQuilometragem() + "Status:" + getStatus() + "Quantidade Portas:" + getQuantidadePortas() + "Avaliacao" + getAvaliacao() );
    }
    
}
