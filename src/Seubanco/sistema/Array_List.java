package Seubanco.sistema;

import java.util.ArrayList;

import Seubanco.contas.Conta;
import Seubanco.contas.ContaCorrente;
import Seubanco.contas.ContaPoupança;
import Seubanco.contas.ITributavel;

public class Array_List {
	private ArrayList<Conta> contas = new ArrayList<>();
	
	public Conta criarConta(String cliente, int tipo) {
		Conta conta = null;
		if(tipo == 1) {
			conta = new ContaCorrente(cliente);
		} else if(tipo == 2) {
			conta = new ContaPoupança(cliente);
		} else {
			System.out.println("Tipo de conta inválida!");
		}
		
		contas.add(conta);
		System.out.println("Conta criada com sucesso!");
		return conta;
	}
	
	public Conta buscarConta(int número) {
	    for (Conta conta : contas) {
	        if (conta.getNúmero_conta() == número) {
	            return conta;
	        } else {
	        	System.out.printf("a conta de número %d não existe!\n", número);
	        }
	    }
	    return null;
	}
	
	public void realizarDeposito(int número, double valor) {
		if(contas.isEmpty()) {
			System.out.println("Não há contas cadastradas.");
		} else {
			Conta conta = buscarConta(número);
			if (conta != null) {
	            conta.depositar(valor);
	            System.out.printf("Saldo atual da conta %d: %.2f\n", número, conta.getSaldo());
			}
			
		}
		
	}
	
	public void realizarSaque(int número, double valor) {
		if(contas.isEmpty()) {
			System.out.println("Não há contas cadastradas.");
		} else {
			Conta conta = buscarConta(número);
			if (conta != null) {
		        boolean sucesso = conta.sacar(valor);
		        System.out.printf("Saldo atual da conta %d: %.2f\n", número, conta.getSaldo());
		        if(!sucesso) {
		        	System.out.println("Saldo insuficiente.");
		        }
		        
			}
			
		}
		
	}
	
	public void realizarTransferencia(int origem_num, int destino_num, double valor) {
		if(contas.isEmpty()) {
			System.out.println("Não há contas cadastradas.");
		} else {
			Conta origem = buscarConta(origem_num);
	        Conta destino = buscarConta(destino_num);
	        if (origem != null && destino != null) {
	            origem.trasferir(destino, valor);
	            System.out.printf("Saldo atual da conta %d: %.2f\n", origem_num, origem.getSaldo());
	            System.out.printf("Saldo atual da conta %d: %.2f\n", destino_num, destino.getSaldo());
	        }
	        
		}
		
	}
	
	public void listarContas() {
	    if (contas.isEmpty()) {
	        System.out.println("Não há contas cadastradas.");
	    } else {
	        System.out.println("Gerando a lista de Contas......");
			
			//pausa de 2 segundos para imprimir os pedidos
			try {
				Thread.sleep(2000);
			} catch(InterruptedException e) {
				System.out.println("Erro na pausa");
			}
	        
	        for (Conta conta : contas) {
	        	System.out.println("\n---------------------");
	            System.out.printf(" Conta nº " + conta.getNúmero_conta() +
	                "\n Cliente: " + conta.getCliente() + 
	                "\n Saldo: R$" + "%.2f\n", conta.getSaldo());
	            System.out.println("---------------------");
	        }
	    }
	}
	
	public void calcularTributos() {
		if (contas.isEmpty()) {
	        System.out.println("Não há contas cadastradas.");
	    } else {
	    	 double totalTributos = 0.0;
	         for (Conta conta : contas) {
	             if (conta instanceof ITributavel) {
	                 ITributavel  contaTributavel = (ITributavel) conta;
	                 totalTributos +=  contaTributavel.calcularTributos();
	             }
	         }
	         System.out.println("\n========================================"); 
	         System.out.printf("Total de tributos a recolher: R$ %.2f\n", totalTributos); 
	         System.out.println("========================================"); 
	         
	    }
       
    }
	
}
