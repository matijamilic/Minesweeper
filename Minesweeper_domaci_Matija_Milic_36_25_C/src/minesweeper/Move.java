package minesweeper;

public class Move {
int red;
int kolona;
boolean wasSafe;

public Move(int red,int kolona ,boolean wasSafe) {
	this.red=red;
	this.kolona=kolona;
	this.wasSafe = wasSafe;
}
}
