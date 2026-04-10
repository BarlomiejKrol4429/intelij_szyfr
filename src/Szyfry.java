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
        String alphabet = "abcdefghijklmnopqrstuvwxyz";

        for(char c : slowo.toCharArray()){
            if(c == ' '){
                zaszyfrowaneSlowo += c;
            }else if(Character.isLetter(c)){
                int index = alphabet.indexOf(c);
                int new_index = (index + key) % 26;
                zaszyfrowaneSlowo += alphabet.charAt(new_index);
            }
        }

        return zaszyfrowaneSlowo;
    }
}
