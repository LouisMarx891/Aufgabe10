package h1;

public class H1_main {

    public static void main(String[] args) {

        Cell[] startCells = {
            new Cell(0, 4),
            new Cell(1, 1),
            new Cell(2, 2),
            new Cell(2, 3),
            new Cell(3, 1),
            new Cell(3, 2)
        };

        Grid grid = new Grid(startCells, 4, 5);

        grid.computeGeneration(2);

    }
}
