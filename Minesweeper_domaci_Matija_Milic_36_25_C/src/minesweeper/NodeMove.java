package minesweeper;

public class NodeMove {
Move move;
NodeMove next;

public NodeMove(Move move) {
	this.move = move;
	this.next=null;
}
}
