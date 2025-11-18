import java.awt.*;

public class Grid {
    private int numRows = 20;
    private int numCols = 10;
    private int cellSize = 30;
    private int[][] grid;
    private Color[] colors;
    
    public Grid() {
        this.grid = new int[numRows][numCols];
        this.colors = Colors.getCellColors();
        reset();
    }
    
    public boolean isInside(int row, int column) {
        return row >= 0 && row < numRows && column >= 0 && column < numCols;
    }
    
    public boolean isEmpty(int row, int column) {
        return grid[row][column] == 0;
    }
    
    private boolean isRowFull(int row) {
        for (int column = 0; column < numCols; column++) {
            if (grid[row][column] == 0) {
                return false;
            }
        }
        return true;
    }
    
    private void clearRow(int row) {
        for (int column = 0; column < numCols; column++) {
            grid[row][column] = 0;
        }
    }
    
    private void moveRowDown(int row, int numRows) {
        for (int column = 0; column < numCols; column++) {
            grid[row + numRows][column] = grid[row][column];
            grid[row][column] = 0;
        }
    }
    
    public int clearFullRows() {
        int completed = 0;
        for (int row = numRows - 1; row >= 0; row--) {
            if (isRowFull(row)) {
                clearRow(row);
                completed++;
            } else if (completed > 0) {
                moveRowDown(row, completed);
            }
        }
        return completed;
    }
    
    public void reset() {
        for (int row = 0; row < numRows; row++) {
            for (int column = 0; column < numCols; column++) {
                grid[row][column] = 0;
            }
        }
    }
    
    public void draw(Graphics g) {
        for (int row = 0; row < numRows; row++) {
            for (int column = 0; column < numCols; column++) {
                int cellValue = grid[row][column];
                int x = column * cellSize + 11;
                int y = row * cellSize + 11;
                int width = cellSize - 1;
                int height = cellSize - 1;
                
                g.setColor(colors[cellValue]);
                g.fillRect(x, y, width, height);
            }
        }
    }
    
    public void setCell(int row, int column, int value) {
        if (isInside(row, column)) {
            grid[row][column] = value;
        }
    }
}