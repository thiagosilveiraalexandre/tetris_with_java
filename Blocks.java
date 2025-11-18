import java.util.Arrays;

public class Blocks {
    public static class LBlock extends Block {
        public LBlock() {
            super(1);
            cells.put(0, Arrays.asList(
                new Position(0, 2), new Position(1, 0), 
                new Position(1, 1), new Position(1, 2)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 1), new Position(1, 1), 
                new Position(2, 1), new Position(2, 2)
            ));
            cells.put(2, Arrays.asList(
                new Position(1, 0), new Position(1, 1), 
                new Position(1, 2), new Position(2, 0)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 0), new Position(0, 1), 
                new Position(1, 1), new Position(2, 1)
            ));
            move(0, 3);
        }
    }

    public static class JBlock extends Block {
        public JBlock() {
            super(2);
            cells.put(0, Arrays.asList(
                new Position(0, 0), new Position(1, 0), 
                new Position(1, 1), new Position(1, 2)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 1), new Position(0, 2), 
                new Position(1, 1), new Position(2, 1)
            ));
            cells.put(2, Arrays.asList(
                new Position(1, 0), new Position(1, 1), 
                new Position(1, 2), new Position(2, 2)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 1), new Position(1, 1), 
                new Position(2, 0), new Position(2, 1)
            ));
            move(0, 3);
        }
    }

    public static class IBlock extends Block {
        public IBlock() {
            super(3);
            cells.put(0, Arrays.asList(
                new Position(1, 0), new Position(1, 1), 
                new Position(1, 2), new Position(1, 3)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 2), new Position(1, 2), 
                new Position(2, 2), new Position(3, 2)
            ));
            cells.put(2, Arrays.asList(
                new Position(2, 0), new Position(2, 1), 
                new Position(2, 2), new Position(2, 3)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 1), new Position(1, 1), 
                new Position(2, 1), new Position(3, 1)
            ));
            move(-1, 3);
        }
    }

    public static class OBlock extends Block {
        public OBlock() {
            super(4);
            cells.put(0, Arrays.asList(
                new Position(0, 0), new Position(0, 1), 
                new Position(1, 0), new Position(1, 1)
            ));
            move(0, 4);
        }
    }

    public static class SBlock extends Block {
        public SBlock() {
            super(5);
            cells.put(0, Arrays.asList(
                new Position(0, 1), new Position(0, 2), 
                new Position(1, 0), new Position(1, 1)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 1), new Position(1, 1), 
                new Position(1, 2), new Position(2, 2)
            ));
            cells.put(2, Arrays.asList(
                new Position(1, 1), new Position(1, 2), 
                new Position(2, 0), new Position(2, 1)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 0), new Position(1, 0), 
                new Position(1, 1), new Position(2, 1)
            ));
            move(0, 3);
        }
    }

    public static class TBlock extends Block {
        public TBlock() {
            super(6);
            cells.put(0, Arrays.asList(
                new Position(0, 1), new Position(1, 0), 
                new Position(1, 1), new Position(1, 2)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 1), new Position(1, 1), 
                new Position(1, 2), new Position(2, 1)
            ));
            cells.put(2, Arrays.asList(
                new Position(1, 0), new Position(1, 1), 
                new Position(1, 2), new Position(2, 1)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 1), new Position(1, 0), 
                new Position(1, 1), new Position(2, 1)
            ));
            move(0, 3);
        }
    }

    public static class ZBlock extends Block {
        public ZBlock() {
            super(7);
            cells.put(0, Arrays.asList(
                new Position(0, 0), new Position(0, 1), 
                new Position(1, 1), new Position(1, 2)
            ));
            cells.put(1, Arrays.asList(
                new Position(0, 2), new Position(1, 1), 
                new Position(1, 2), new Position(2, 1)
            ));
            cells.put(2, Arrays.asList(
                new Position(1, 0), new Position(1, 1), 
                new Position(2, 1), new Position(2, 2)
            ));
            cells.put(3, Arrays.asList(
                new Position(0, 1), new Position(1, 0), 
                new Position(1, 1), new Position(2, 0)
            ));
            move(0, 3);
        }
    }
}