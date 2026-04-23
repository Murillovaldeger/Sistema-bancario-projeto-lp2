package Seubanco.contas;

public class ContaCorrente extends Conta implements ITributavel{
	
	public ContaCorrente(String cliente) {
		super(cliente);
	}

	@Override
	public boolean sacar(double valor) {
		double total = valor + (valor * 0.05);
		if(saldo >= total) {
			saldo -= total;
			return true;
		} else {
			System.out.println("Saldo insuficiente para o saque!");
			return false;
		}
		
	}

	@Override
	public void trasferir(Conta destino, double valor) {
		double total = valor + (valor * 0.05);
		if(saldo >= total) {
			saldo -= total;
			destino.depositar(valor);
		} else {
			System.out.println("Saldo insuficiente para a transferência!");
		}

	}

	@Override
	public double calcularTributos() {
		return saldo * 0.01;
		
	}

}
