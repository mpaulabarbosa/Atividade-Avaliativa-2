package com.mycompany.projeto;

public class Basico extends Aluguel {
    private int quilometragem;
    
    public Basico(int quilometragem, Veiculo veiculo, String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(veiculo, nomeCliente, quantidadeDias, valorTotal, status);
        this.quilometragem = quilometragem;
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
    
    @Override
    public boolean possuiSeguroIncluso() {
        return (false);
    }
    
    @Override
    public void exibirDetalhes() {
        System.out.println("Sem tempo para escrever");
    }
    
    public void quilometragemLimitada() {
        if (getQuilometragem() >= 100) 
            throw new QuilometragemAcimaException("Quilometragem acima do correto");     
    }
    
}
