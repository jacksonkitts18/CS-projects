public class PercolationUF implements IPercolate {

    private IUnionFind myFinder;
    private boolean[][] myGrid;
    private final int VTOP;
    private final int VBOTTOM;
    private int myOpenCount;

    public PercolationUF(IUnionFind finder, int size) {
        myGrid = new boolean[size][size];
        myOpenCount = 0;
        VTOP = size * size;
        VBOTTOM = size * size + 1;
        myFinder = finder;
        myFinder.initialize(size * size + 2);
    }

    private boolean inBounds(int row, int col) {
        return row >= 0 && row < myGrid.length && col >= 0 && col < myGrid[0].length;
    }

    private int toIndex(int row, int col) {
        return row * myGrid.length + col;
    }

    @Override
    public void open(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException("Index " + row + "," + col + " out of bounds");
        }
        if (myGrid[row][col]) return;

        myGrid[row][col] = true;
        myOpenCount++;

        int index = toIndex(row, col);

        if (row == 0) myFinder.union(index, VTOP);
        if (row == myGrid.length - 1) myFinder.union(index, VBOTTOM);

        int[] rd = {-1, 1, 0, 0};
        int[] cd = {0, 0, -1, 1};
        for (int k = 0; k < rd.length; k++) {
            int nr = row + rd[k];
            int nc = col + cd[k];
            if (inBounds(nr, nc) && myGrid[nr][nc]) {
                myFinder.union(index, toIndex(nr, nc));
            }
        }
    }

    @Override
    public boolean isOpen(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException("Index " + row + "," + col + " out of bounds");
        }
        return myGrid[row][col];
    }

    @Override
    public boolean isFull(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException("Index " + row + "," + col + " out of bounds");
        }
        return myFinder.connected(toIndex(row, col), VTOP);
    }

    @Override
    public boolean percolates() {
        return myFinder.connected(VTOP, VBOTTOM);
    }

    @Override
    public int numberOfOpenSites() {
        return myOpenCount;
    }
}