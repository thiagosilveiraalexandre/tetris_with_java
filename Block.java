import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.awt.Graphics;

public class Block {
    protected int id;
    protected Map<Integer, List<Position>> cells;
    protected int cellSize;
    protected int currentRotation;
    protected int rowOffset;
    protected int colOffset;
    
    public Block(int id) {
        this.id = id;
        this.cellSize = 30;
        this.cells = new HashMap<Integer, List<Position>>();
        this.currentRotation = 0;
        this.rowOffset = 0;
        this.colOffset = 0;
    }
    
    public void move(int rows, int columns) {
        this.rowOffset += rows;
        this.colOffset += columns;
    }
    
    public List<Position> getCellPositions() {
        List<Position> currentCells = cells.get(currentRotation);
        List<Position> movedCells = new ArrayList<Position>();
        
        for (Position position : currentCells) {
            movedCells.add(new Position(
                position.row + rowOffset,
                position.column + colOffset
            ));
        }
        
        return movedCells;
    }
    
    public void rotate() {
        currentRotation = (currentRotation + 1) % cells.size();
    }
    
    public void undoRotation() {
        currentRotation = (currentRotation - 1) % cells.size();
        if (currentRotation < 0) {
            currentRotation += cells.size();
        }
    }
    
    public void draw(Graphics g, int offsetX, int offsetY) {
        List<Position> positions = getCellPositions();
        
        for (Position position : positions) {
            int x = offsetX + position.column * cellSize;
            int y = offsetY + position.row * cellSize;
            
            g.setColor(Colors.getCellColors()[id]);
            g.fillRect(x, y, cellSize - 1, cellSize - 1);
        }
    }
    
    public int getId() { 
        return id; 
    }
}