import java.awt.Color;

public class Colors {
    public static final Color darkGrey = new Color(26, 31, 40);
    public static final Color green = new Color(47, 230, 23);
    public static final Color red = new Color(232, 18, 18);
    public static final Color orange = new Color(226, 116, 17);
    public static final Color yellow = new Color(237, 234, 4);
    public static final Color purple = new Color(166, 0, 247);
    public static final Color cyan = new Color(21, 204, 209);
    public static final Color blue = new Color(13, 64, 216);
    public static final Color white = new Color(255, 255, 255);
    public static final Color darkBlue = new Color(44, 44, 127);
    public static final Color lightBlue = new Color(59, 85, 162);
    
    public static Color[] getCellColors() {
        return new Color[]{
            darkGrey,   // 0: Fundo (célula vazia)
            green,      // 1: Bloco verde
            red,        // 2: Bloco vermelho  
            orange,     // 3: Bloco laranja
            yellow,     // 4: Bloco amarelo
            purple,     // 5: Bloco roxo
            cyan,       // 6: Bloco ciano
            blue        // 7: Bloco azul
        };
    }
}