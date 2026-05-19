package minesweeper;

public class MyLinkedList {
private NodeMove glava;

public MyLinkedList() {
	glava = null;
}
public NodeMove getGlava() {
	return glava;
}

public void insert(Move move) {
	NodeMove novi = new NodeMove(move);
	if(glava==null) {
		glava = novi;
		return;
	}
	NodeMove trenutni = glava;
	while(trenutni.next!=null) {
		trenutni = trenutni.next;
	}
	trenutni.next = novi;
	
}


}
