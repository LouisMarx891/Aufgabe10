package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    // Konstruktor
    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    // Getter und Setter
    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    // Prüft, ob der nächste Zug aus dem Brett führen würde
    private boolean movesOut() {
        Feld aktuellesFeld = brett.getBrett()[currentRow][currentCol];
        char dir = aktuellesFeld.getDirection();

        int dim = brett.getDim();

        if (dir == 'U') return currentRow - 1 < 0;
        if (dir == 'D') return currentRow + 1 >= dim;
        if (dir == 'L') return currentCol - 1 < 0;
        if (dir == 'R') return currentCol + 1 >= dim;

        return false;
    }

    // Führt n Züge aus
    public void go(int n) {

        for (int i = 0; i < n; i++) {

            Feld aktuellesFeld = brett.getBrett()[currentRow][currentCol];

            // Wenn Feld böse ist → stehen bleiben
            if (aktuellesFeld.isBoese()) {
                continue;
            }

            // Wenn Zug aus dem Brett führen würde → stehen bleiben
            if (movesOut()) {
                continue;
            }

            // Bewegung
            switch (aktuellesFeld.getDirection()) {
                case 'U':
                    currentRow--;
                    break;
                case 'D':
                    currentRow++;
                    break;
                case 'L':
                    currentCol--;
                    break;
                case 'R':
                    currentCol++;
                    break;
            }
        }
    }
}

