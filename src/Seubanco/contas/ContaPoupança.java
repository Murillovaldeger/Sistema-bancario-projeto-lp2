package Seubanco.contas;

public class ContaPoupança extends Conta{

	public ContaPoupança(String cliente) {
		super(cliente);
	}

	@Override
	public boolean sacar(double valor) {
		if(saldo >= valor) {
			saldo -= valor;
			System.out.println("Saque de R$" + valor + " realizado com sucesso!");
			return true;
		} else {
			System.out.println("Saldo insuficiente para o saque!");
			return false;
		}
		
	}

	@Override
	public void trasferir(Conta destino, double valor) {
		if(saldo >= valor) {
			saldo -= valor;
			destino.depositar(valor);
			System.out.println("Transferência de R$" + valor + " realizada com sucesso!");
		} else {
			System.out.println("Saldo insuficiente para a transferência!");
		}
		
	}

}
