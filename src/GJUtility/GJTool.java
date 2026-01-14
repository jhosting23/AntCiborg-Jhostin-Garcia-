package GJUtility;

public class GJTool {

    public static final String GJ_COLOR_RESET  = "\u001B[0m";
    public static final String GJ_COLOR_RED    = "\u001B[31m";

    /**
     * Método: gjShowSpinner
     * Muestra la animación en ROJO: \|/-| 100%
     */
    public static void gjShowSpinner() {
    
        int gjIndex;
        String gjColor = GJ_COLOR_RED; 
        String gjAnimation = "|/-\\"; 
        
        for (int gjI = 0; gjI <= 100; gjI++) {
            gjIndex = gjI % gjAnimation.length();
            System.out.print("\r" + gjColor + gjAnimation.charAt(gjIndex) + " " + gjI + "%");
            try {
                Thread.sleep(10); 
            } catch (InterruptedException gjException) {
                System.out.println(gjException.getMessage());
            }
        }
        System.out.print(GJ_COLOR_RESET + "\n");
    }
}
