package minesweeper;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GamesSimulator {

	public static Player createBot(Tabla tabla) {
		return new Player(tabla);
	}
	public static void main(String[] args) {
		
		try {
			BufferedWriter writer = new BufferedWriter(
									new FileWriter("matches.csv"));
			writer.write("MatchId,BotType,Result,TimeMs,TotalClicks");
			writer.newLine();
			
			for(int matchId = 1; matchId <= 1000 ; matchId++) {
				Tabla tabla = new Tabla(8,6);
				Player bot = createBot(tabla);
				long startTime = System.currentTimeMillis();
				GameOutcome rezultat;
				do {
					rezultat = bot.playTurn();
				}while(rezultat == GameOutcome.IN_PROGRESS);
				long endTime = System.currentTimeMillis();
				long timeMs = endTime - startTime;
				int totalClicks = brojPoteza(bot.getIstorijaPoteza());
				writer.write(matchId + "," + "RandomBot" + "," + rezultat + "," + timeMs + "," + totalClicks);
				writer.newLine();
				System.out.println("Mec" + matchId + "zavrsen");
			}
			writer.close();
			System.out.println("CSV fajl je napravljen");
		}catch(IOException e) {
			 System.out.println("Greska pri radu sa fajlom.");
		}
	}
	private static int brojPoteza(MyLinkedList lista) {
		
		int brojac = 0;
		NodeMove trenutni = lista.getGlava();
		while(trenutni!=null) {
			brojac++;
			trenutni = trenutni.next;
		}
		return brojac;
	}
}
