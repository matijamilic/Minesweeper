package minesweeper;

public class CoordinateQueue {
	private static class CoordinateNode{
		int red;
		int kolona;
		CoordinateNode sledeci;
		public CoordinateNode(int red, int kolona) {
			super();
			this.red = red;
			this.kolona = kolona;
			this.sledeci = null;
		}
	}
	private CoordinateNode pocetak;
	private CoordinateNode kraj;
	public CoordinateQueue() {
		pocetak = null;
		kraj = null;
	}
	public boolean isEmpty() {
		return pocetak==null;
	}
	public void enqueue(int red,int kolona) {
		CoordinateNode novi = new CoordinateNode(red,kolona);
		if(isEmpty()) {
			pocetak = novi;
			kraj = novi;
		}
		else {
			kraj.sledeci=novi ; 
			kraj = novi;
		}
	}
	public int getKolona() {
		return pocetak.kolona;
	}
	public int getRed() {
		return pocetak.red;
	}
	public void dequeue() {
		if(isEmpty()) {
			return;
		}
		pocetak = pocetak.sledeci;
		
		if(pocetak==null) {
			kraj = null;
		}
	}
	
	
}
