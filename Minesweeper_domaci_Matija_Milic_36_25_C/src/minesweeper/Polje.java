package minesweeper;

public class Polje {

    boolean mine;
    CellState stanje;
    int brojSusjednihMina;

    public Polje() {
        mine = false;
        stanje = CellState.HIDDEN;
        brojSusjednihMina = 0;
    }
}
