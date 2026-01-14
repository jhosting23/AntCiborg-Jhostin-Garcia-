package GJBusinessComponent.GJEntities; 

public class GJAutomata {
    static final Integer er = -10;
    static final Integer ok = 100;
    static final String  alfabeto ="a,b,c,d,t, "; 
    static final Integer[][] GJmt={//  a    b     c     d     t   
                                    {1   ,er   ,er   ,er   ,er }, // q0
                                    {1   ,2    ,er   ,er   ,er }, // q1 *
                                    {er  ,er   ,3    ,er   ,er }, // q2 *
                                    {er  ,er   ,er   ,er   ,er }, // q3
                                };

   
    private int getCharIndex(String character) {
        return alfabeto.indexOf(character);
    }

    public boolean GJcheckTipoArsenal(String arsenal) {
        int state = 0; 
        
        for (int i = 0; i < arsenal.length(); i++) {
            String letter = String.valueOf(arsenal.charAt(i));
            int index = getCharIndex(letter);
            
            if (index == -1 || GJmt[state][index].equals(er)) {
                return false;
            }
            state = GJmt[state][index];
        }
        
        return (state == 1 || state == 3);
    }
}