package com.mycompany.projeto;

public class Executivo extends Aluguel implements Avaliavel {
    private int quilometragem;
    private String motorista;
    private int avaliacao
    
    public Executivo(String motorista, int avaliacao, int quilometragem, Veiculo veiculo, String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(veiculo, nomeCliente, quantidadeDias, valorTotal, status);
        this.quilometragem = quilometragem;
        this.motorista = motorista;
        this.avaliacao = avaliacao;
    }

    /**
     * @return the quilometragem
     */
    public int getQuilometragem() {
        return quilometragem;
    }

    /**
     * @param quilometragem the quilometragem to set
     */
    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }
    
    /**
     * @return the motorista
     */
    public String getMotorista() {
        return motorista;
    }

    /**
     * @param motorista the motorista to set
     */
    public void setMotorista(String motorista) {
        this.motorista = motorista;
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
    public boolean possuiSeguroIncluso() {
        return (true);
    }
    
    @Override
    public void exibirDetalhes() {
        System.out.println("Sem tempo para escrever");
    }
    
}
