import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.awt.Graphics;

public class Game {
    private Grid grid;
    private ArrayList<Block> blocks;
    private Block currentBlock;
    private Block nextBlock;
    private boolean gameOver;
    private int score;
    private Random random;
    
    public Game() {
        grid = new Grid();
        random = new Random();
        blocks = new ArrayList<Block>();
        reset();
    }
    
    public void reset() {
        grid.reset();
        initializeBlocks();
        currentBlock = getRandomBlock();
        nextBlock = getRandomBlock();
        gameOver = false;
        score = 0;
    }
    
    private void initializeBlocks() {
        blocks.clear();
        blocks.add(new Blocks.LBlock());
        blocks.add(new Blocks.JBlock());
        blocks.add(new Blocks.IBlock());
        blocks.add(new Blocks.OBlock());
        blocks.add(new Blocks.SBlock());
        blocks.add(new Blocks.TBlock());
        blocks.add(new Blocks.ZBlock());
    }
    
    private Block getRandomBlock() {
        if (blocks.isEmpty()) {
            initializeBlocks();
        }
        int index = random.nextInt(blocks.size());
        Block block = blocks.get(index);
        blocks.remove(index);
        return block;
    }
    
    public void updateScore(int linesCleared, int moveDownPoints) {
        switch (linesCleared) {
            case 1: score += 100; break;
            case 2: score += 300; break;
            case 3: score += 500; break;
        }
        score += moveDownPoints;
    }
    
    public void moveLeft() {
        if (gameOver) return;
        currentBlock.move(0, -1);
        if (!blockInside() || !blockFits()) {
            currentBlock.move(0, 1);
        }
    }
    
    public void moveRight() {
        if (gameOver) return;
        currentBlock.move(0, 1);
        if (!blockInside() || !blockFits()) {
            currentBlock.move(0, -1);
        }
    }
    
    public void moveDown() {
        if (gameOver) return;
        currentBlock.move(1, 0);
        if (!blockInside() || !blockFits()) {
            currentBlock.move(-1, 0);
            lockBlock();
        }
    }
    
    public void hardDrop() {
        if (gameOver) return;
        while (blockInside() && blockFits()) {
            currentBlock.move(1, 0);
        }
        currentBlock.move(-1, 0);
        lockBlock();
    }
    
    private void lockBlock() {
        List<Position> tiles = currentBlock.getCellPositions();
        for (Position position : tiles) {
            grid.setCell(position.row, position.column, currentBlock.getId());
        }
        
        currentBlock = nextBlock;
        nextBlock = getRandomBlock();
        
        int rowsCleared = grid.clearFullRows();
        if (rowsCleared > 0) {
            updateScore(rowsCleared, 0);
        }
        
        if (!blockFits()) {
            gameOver = true;
        }
    }
    
    public void rotate() {
        if (gameOver) return;
        currentBlock.rotate();
        if (!blockInside() || !blockFits()) {
            currentBlock.undoRotation();
        }
    }
    
    private boolean blockFits() {
        List<Position> tiles = currentBlock.getCellPositions();
        for (Position tile : tiles) {
            if (!grid.isInside(tile.row, tile.column) || !grid.isEmpty(tile.row, tile.column)) {
                return false;
            }
        }
        return true;
    }
    
    private boolean blockInside() {
        List<Position> tiles = currentBlock.getCellPositions();
        for (Position tile : tiles) {
            if (!grid.isInside(tile.row, tile.column)) {
                return false;
            }
        }
        return true;
    }
    
    public void draw(Graphics g) {
        grid.draw(g);
        currentBlock.draw(g, 11, 11);
        
        // Coordenadas fixas e simplificadas para o próximo bloco
        drawNextBlock(g);
    }
    
    private void drawNextBlock(Graphics g) {
        // Resetar o offset do próximo bloco para garantir que ele seja desenhado na posição correta
        nextBlock.rowOffset = 0;
        nextBlock.colOffset = 0;
        
        // Posição fixa no centro do painel "Next"
        int nextBlockX = 370; // Mais para a direita
        int nextBlockY = 280; // Mais para baixo
        
        // Pequenos ajustes baseados no tipo de bloco
        switch (nextBlock.getId()) {
            case 3: // IBlock - mais comprido
                nextBlockX = 360;
                nextBlockY = 290;
                break;
            case 4: // OBlock - quadrado
                nextBlockX = 375;
                nextBlockY = 285;
                break;
            default: // Outros blocos
                nextBlockX = 370;
                nextBlockY = 280;
                break;
        }
        
        nextBlock.draw(g, nextBlockX, nextBlockY);
    }
    
    public int getScore() { return score; }
    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }
}