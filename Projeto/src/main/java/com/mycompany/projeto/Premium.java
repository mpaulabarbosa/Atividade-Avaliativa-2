package com.mycompany.projeto;

public class Premium extends Aluguel {
    private int quilometragem;
    
    public Premium(int quilometragem, Veiculo veiculo, String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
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
        return (true);
    }
    
    @Override
    public void exibirDetalhes() {
        System.out.println("Sem tempo para escrever");
    }
}
