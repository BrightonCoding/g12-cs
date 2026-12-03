package Hangman;
import java.util.*;

public class WordGuessingGame{
    private String answer;
    StringBuffer partial = new StringBuffer();
    StringBuffer tried = new StringBuffer();

    public WordGuessingGame(String word){
        answer = word;

        for(int i = 0; i < answer.length(); i++){
            partial.append("-");
        }
    }

    public String getWord(){
        return answer;
    }

    public String getGuessed(){
        return partial.toString();
    }

    public String getTried(){
        return tried.toString();
    }

    public int tryLetter(char letter){

        for (int i = 0; i < answer.length(); i++){
            if (letter == answer.charAt(i)){
                if (getTried().indexOf(letter) >= 0){
                    return 0;
                }
            tried.append(letter);
        for (int k = 0; k < answer.length(); k++){
            if (letter == answer.charAt(k)){
                partial.setCharAt(k, letter);
            }
        }
            return 1;
        }
    }
            tried.append(letter);
            return -1;
}
}


