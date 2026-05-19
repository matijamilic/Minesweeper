package minesweeper;

import java.util.Random;

public class Player {
	private Tabla tabla;
	private MyLinkedList istorijaPoteza;
	private Random random;

	public Player(Tabla tabla) {
		this.tabla = tabla;
		this.istorijaPoteza = new MyLinkedList();
		this.random = new Random();
	}
	
	public GameOutcome playTurn() {
		if(tabla.stanjeIgre() != GameOutcome.IN_PROGRESS) {
			return tabla.stanjeIgre();
		}
		int velicina = tabla.getVelicina();
		int red;
		int kolona;
		do {
			red = random.nextInt(velicina);
			kolona = random.nextInt(velicina);
		}while(!tabla.jeSkriveno(red, kolona));
		boolean sigurno =!tabla.jeMina(red, kolona);
		tabla.otkrijPolje(red, kolona);
		Move potez = new Move(red,kolona,sigurno);
		istorijaPoteza.insert(potez);
		
		return tabla.stanjeIgre();
	}
	public MyLinkedList getIstorijaPoteza() {
		return istorijaPoteza;
	}
	
}
