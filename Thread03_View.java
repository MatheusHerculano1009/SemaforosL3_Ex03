package view;

import java.util.concurrent.Semaphore;
import controller.Thread03;

public class Thread03_View {

	public static void main(String[] args) {
		
		int permissoes = 1;
		Semaphore semaforo = new Semaphore(permissoes);
		Semaphore semaforo2 = new Semaphore(permissoes);
		for (int transacao = 1; transacao <= 20; transacao++) {
			Thread03 t = new Thread03(transacao, semaforo, semaforo2);
			t.start();
		}

	}

}
