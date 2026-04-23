package Seubanco.contas;

public abstract class Conta {
	protected String cliente;
	protected double saldo;
	protected int número_conta;
	protected static int número_próx = 101;
	
	public Conta(String cliente) {
		this.cliente = cliente;
		saldo = 0.0;
		número_conta = número_próx++;
	}
	
	public String getCliente() {
		return cliente;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public int getNúmero_conta() {
		return número_conta;
	}
	
	public void depositar(double valor) {
		saldo += valor;
		System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
	}
	
	public abstract boolean sacar(double valor);
	public abstract void trasferir(Conta destino, double valor);
	
}
