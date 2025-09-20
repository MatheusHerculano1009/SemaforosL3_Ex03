package controller;

import java.util.concurrent.Semaphore;
import java.text.DecimalFormat;
import java.util.Random;

public class Thread03 extends Thread{

	public Semaphore semaforo;
	public Semaphore semaforo2;
	double saldo = Math.random() * ((10000 - 5000 + 1) + 5000);
	double valorTransacao = Math.random() * ((3000 - 1500 + 1) + 1500);
	private int codConta;
	
	public Thread03(int transacao, Semaphore semaforo, Semaphore semaforo2) {
		codConta = transacao;
		this.semaforo = semaforo;
		this.semaforo2 = semaforo2;
	}
	
	public void run() {
		Transacao();
	}
	
	private void Transacao() {
		Random random = new Random();
		DecimalFormat f = new DecimalFormat("#.00");
		boolean disponivel = random.nextBoolean();
		if (disponivel) {
			try {
				semaforo.acquire();
				System.out.println("Conta " +codConta+ " | Saldo: R$ " +f.format(saldo)+ " vai realizar um SAQUE de R$" +f.format(valorTransacao));
				Saque();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				System.out.println("Conta " +codConta+ " terminou o SAQUE. Saldo: R$ " +f.format(saldo));
				semaforo.release();
			}			
		} else {
			try {
				semaforo2.acquire();
				System.out.println("Conta " +codConta+ " | Saldo: R$ " +f.format(saldo)+ " vai realizar um DEPOSITO de R$" +f.format(valorTransacao));
				Deposito();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				System.out.println("Conta " +codConta+ " terminou o DEPOSITO. Saldo: R$ " +f.format(saldo));
				semaforo2.release();
			}
		}
	}
	
	private void Saque() {
		saldo -= valorTransacao;
		try {
			sleep (1500);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void Deposito() {
		saldo += valorTransacao;
		try {
			sleep (1500);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
