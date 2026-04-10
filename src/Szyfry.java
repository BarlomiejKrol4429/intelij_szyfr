import java.lang.reflect.Array;
import java.util.ArrayList;

public class Szyfry {
    public static String szyfruj(String slowo){
        String zaszyfrowaneSlowo = "";
        for (int i = 0; i < slowo.length()-1; i = i+2){
            zaszyfrowaneSlowo = zaszyfrowaneSlowo+slowo.charAt(i+1)+slowo.charAt(i);
        }
        if(slowo.length()%2!=0){
            zaszyfrowaneSlowo = zaszyfrowaneSlowo+slowo.charAt(slowo.length()-1);
        }
        return zaszyfrowaneSlowo;
    }

    public static String szyfrujCezarem(String slowo, int key){
        String zaszyfrowaneSlowo = "";
        ArrayList<Character> alphabet = new ArrayList<>();
        for(char c = 'a'; c <= 'z'; c++){
            alphabet.add(c);
        }


        return zaszyfrowaneSlowo;
    }
}
