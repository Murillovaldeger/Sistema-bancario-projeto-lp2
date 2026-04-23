package Seubanco.ui;

import java.util.Scanner;

import Seubanco.sistema.Array_List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("       Bem vindo ao Seu Banco!");
		
		Array_List banco = new Array_List();
		
		Scanner leitor = new Scanner(System.in);
		int n = 0;
		do {
			System.out.println("\n Menu Principal: \n"
					+ "1. Criar Conta. \n"
					+ "2. Realizar Depósito. \n"
					+ "3. Realizar Saque. \n"
					+ "4. Realizar Transferencia. \n"
					+ "5. Listar Contas. \n"
					+ "6. Calcular Total de Tributos. \n"
					+ "7. Sair.");
			System.out.println("--------------------------------------------------------------");
			System.out.println("  Qual ação deseja realizar (digite o número respectivo): ");
			System.out.println("--------------------------------------------------------------");
			n = leitor.nextInt();
			leitor.nextLine();
			
			int numero;
			double valor;
			
			switch(n){
			case 1:
				System.out.println("Digite o nome do cliente: ");
				String cliente = leitor.nextLine();
				
				System.out.println("Digite o tipo da conta:\n"
						+ "1 - Conta Corrente\n"
						+ "2 - Conta Poupança\n");
				int tipo = leitor.nextInt();
				
				banco.criarConta(cliente, tipo);
				
				break;
				
			case 2:
				System.out.println("Digite o número da conta:");
				numero = leitor.nextInt();
				
				System.out.println("Digite o valor do depósito:");
				valor = leitor.nextDouble();
				
				banco.realizarDeposito(numero, valor);
				
				break;
				
			case 3:
				System.out.println("Digite o número da conta:");
				numero = leitor.nextInt();
				
				System.out.println("Digite o valor do saque:");
				valor = leitor.nextDouble();
				
				banco.realizarSaque(numero, valor);
				
				break;
				
			case 4:
				System.out.println("Digite o número da conta (origem):");
				int origem_num =  leitor.nextInt();
				
				System.out.println("Digite o número da conta (destino):");
				int destino_num = leitor.nextInt();
				
				System.out.println("Digite o valor a ser transferido:");
				valor = leitor.nextDouble();
				
				banco.realizarTransferencia(origem_num, destino_num, valor);
				
				break;
				
			case 5:
				banco.listarContas();
				break;
				
			case 6:
				banco.calcularTributos();
				break;
				
			case 7:
				System.out.println("Encerrando sistema......");
				break;
				
			default:
					System.out.println("Número inválido. Digite um número que contenha uma ação!");
			}
		} while(n != 7);
		
		leitor.close();
		
	}
	
}
