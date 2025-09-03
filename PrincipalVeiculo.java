package atividade2;

public class PrincipalVeiculo {

	public static void main(String[] args) {
		
		VeiculoCarro carro = new VeiculoCarro();
		VeiculoOnibus onibus = new VeiculoOnibus();
		
		carro.ligar();
		carro.desligar();
		carro.acelerar();
        carro.frear();
        carro.engatar();
        carro.manobrar();
        
        System.out.println("------------------------");
        
        onibus.ligar();
        onibus.desligar();
        onibus.acelerar();
        onibus.frear();
        onibus.engatar();
        onibus.manobrar();
        
        
	}

}
