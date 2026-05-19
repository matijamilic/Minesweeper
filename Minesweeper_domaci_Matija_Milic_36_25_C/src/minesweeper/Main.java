package minesweeper;

public class Main {

    public static void main(String[] args) {

        Tabla t = new Tabla(5, 5);

        System.out.println("Cela tabla:");
        t.ispisiTablu();

        System.out.println();

        System.out.println("Vidljiva tabla pre klika:");
        t.ispisiVidljivuTablu();

        System.out.println();

        t.otkrijPolje(1, 0);
        t.otkrijPolje(1, 1);
        t.otkrijPolje(3, 0);

        System.out.println("Vidljiva tabla posle klika:");
        t.ispisiVidljivuTablu();

        System.out.println();

        System.out.println("Stanje igre: " + t.stanjeIgre());
    }
}