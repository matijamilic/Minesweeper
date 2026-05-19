package minesweeper;
import java.util.Random;
public class Tabla {
Polje[][] tabla;
int velicina;
int brojMina;

public Tabla( int velicina, int brojMina) {
	super();
	if(velicina<=0) {
		throw new IllegalArgumentException("Velicina table mora biti pozitivna");
		
	}
	if(brojMina<0 || brojMina >=velicina*velicina) {
		throw new IllegalArgumentException("Broj mina nije validan");
	}
	this.velicina = velicina;
	this.brojMina = brojMina;
	tabla = new Polje[velicina][velicina];
	for(int i = 0; i < velicina; i++) {
	    for(int j = 0; j < velicina; j++) {
	        tabla[i][j] = new Polje();

	    }
	}
	postaviMine();
	izracunajSusjedneMine();
}
public int getVelicina() {
	return velicina;
}
public void postaviMine() {
	Random rnd = new Random();
	int postavljeneMine = 0 ;
	while(postavljeneMine < brojMina) {
		int red = rnd.nextInt(velicina);
		int kolona = rnd.nextInt(velicina);
		if(!tabla[red][kolona].mine) {
			tabla[red][kolona].mine = true ; 
			postavljeneMine++;
		}
	}
}
public void izracunajSusjedneMine() {
	int[] dx = {-1,-1,-1,0,0,1,1,1};
	int[] dy = {-1,0,1,-1,1,-1,0,1};
	for(int i = 0 ; i < velicina ; i++) {
		for(int j = 0 ; j < velicina ; j++) {
			if(tabla[i][j].mine) {
				continue;
			}
			int brojac = 0 ;
			for(int k=0;k<8;k++){
				int noviRed = i+dx[k];
				int novaKolona = j+dy[k];
				if(noviRed >=0 && noviRed < velicina && novaKolona>=0&& novaKolona<velicina&&tabla[noviRed][novaKolona].mine) {
				brojac++;	
					
				}
			}
			tabla[i][j].brojSusjednihMina = brojac;
		}
	}
}
public void ispisiTablu() {
	for(int i = 0 ; i < velicina ; i++) {
		for(int j = 0 ; j < velicina ; j++) {
			if(tabla[i][j].mine) {
				System.out.print("* ");
				
			}
			else {
				System.out.print(tabla[i][j].brojSusjednihMina + " ");
			}
		}
		System.out.println();
	}
}
public GameOutcome stanjeIgre() {
	for(int i = 0 ; i < velicina ; i++){
		for(int j = 0 ; j < velicina ;j++) {
			if(tabla[i][j].mine && tabla[i][j].stanje == CellState.REVEALED) {
				return GameOutcome.DEFEAT;
			}
		}
	}
	for(int i = 0 ; i < velicina ; i++){
		for(int j = 0 ; j < velicina ;j++) {
			if(!tabla[i][j].mine && tabla[i][j].stanje != CellState.REVEALED) {
				return GameOutcome.IN_PROGRESS;
			}
		}
	}
	return GameOutcome.VICTORY;
		}
public void otkrijPolje(int red, int kolona) {

    if(red < 0 || red >= velicina || kolona < 0 || kolona >= velicina) {
        return;
    }

    if(tabla[red][kolona].stanje == CellState.REVEALED) {
        return;
    }

    tabla[red][kolona].stanje = CellState.REVEALED;
    
    if(tabla[red][kolona].mine) {
    	return;
    }
    if(tabla[red][kolona].brojSusjednihMina!=0) {
    	return;
    }
    CoordinateQueue queue = new CoordinateQueue();
    
    queue.enqueue(red, kolona);
    
    int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
    
    while(!queue.isEmpty()) {
    	int trenutniRed = queue.getRed();
    	int trenutnaKolona = queue.getKolona();
    	
    	queue.dequeue();
    	
    	for(int k = 0 ; k < 8 ; k++) {
    		int noviRed = trenutniRed + dx[k];
    		int novaKolona = trenutnaKolona + dy[k];
    		if(noviRed>=0 && noviRed < velicina && novaKolona >=0 && novaKolona < velicina && tabla[noviRed][novaKolona].stanje == CellState.HIDDEN && !tabla[noviRed][novaKolona].mine) {
    			tabla[noviRed][novaKolona].stanje = CellState.REVEALED;
    			
    			if(tabla[noviRed][novaKolona].brojSusjednihMina==0) {
    				queue.enqueue(noviRed, novaKolona);
    			}
    		}
    	}
    }
}
public void ispisiVidljivuTablu() {

    for(int i = 0; i < velicina; i++) {

        for(int j = 0; j < velicina; j++) {

            if(tabla[i][j].stanje == CellState.HIDDEN) {

                System.out.print("# ");

            } else if(tabla[i][j].mine) {

                System.out.print("* ");

            } else {

                System.out.print(tabla[i][j].brojSusjednihMina + " ");
            }
        }

        System.out.println();
    }
}
public boolean jeSkriveno(int red,int kolona) {
	return tabla[red][kolona].stanje == CellState.HIDDEN;
}
public boolean jeMina(int red,int kolona) {
	return tabla[red][kolona].mine;
}

}



