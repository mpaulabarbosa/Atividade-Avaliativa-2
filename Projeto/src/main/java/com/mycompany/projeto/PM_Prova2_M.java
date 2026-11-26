package com.mycompany.projeto;

import static com.mycompany.projeto.StatusAluguel.ATIVO;
import static com.mycompany.projeto.StatusAluguel.CANCELADO;
import static com.mycompany.projeto.StatusVeiculo.DISPONIVEL;
import java.util.ArrayList;

public class PM_Prova2_M {
    
    public static ArrayList criarVeiculos() {
        Veiculo carro = new Carro(2, 4, "aaaa", "modelo1", 2026, 500.00, 42.0, DISPONIVEL);
        Veiculo van = new Van(5, 10, "aaaa", "modelo1", 2026, 500.00, 42.0, DISPONIVEL);
        Veiculo moto = new Moto(2, "aaaa", "modelo1", 2026, 500.00, 42.0, DISPONIVEL);
        
        ArrayList<Veiculo> veiculos = new ArrayList();
        veiculos.add(carro);
        veiculos.add(van);
        veiculos.add(moto);
        
        return (veiculos);
    }
    
    public static ArrayList criarAlugueis() {
        Aluguel carro = new Premium("julia", 30, 500.00, ATIVO, Carro, 50);
        Aluguel van = new Basico("alan", 15, 270.00, CANCELADO, Van, 100);
        
        ArrayList<Aluguel> alugueis = new ArrayList();
        alugueis.add(carro);
        alugueis.add(van);
        
        return (alugueis);
    }

    public static void main(String[] args) {Veiculo carro = new Carro(2, 4, "aaaa", "modelo1", 2026, 500.00, 42.0, DISPONIVEL);
        ArrayList<Veiculo> veiculos = new ArrayList();
        ArrayList<Aluguel> alugueis = new ArrayList();
        
        veiculos = criarVeiculos();
        alugueis = criarAlugueis();
       
    }
    
}
