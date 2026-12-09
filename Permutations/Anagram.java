package Permutations;
import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.*;

public class Anagram {


    private static ArrayList<String> words = new ArrayList<>();

    public static void main(String[] args) {
        readFile("Permutations/WordList.txt");
        StringBuffer anagram = new StringBuffer("retains");
        permutations(anagram, anagram.length());
    }

    public static void permutations(StringBuffer sb, int n){
        for (int i = 0; i < n; i++){
        if (n == 1){
            if (isValidWord(sb))
            System.out.println(sb.toString());

            return;
        } else{
            int j = n-1;
            swap(sb, i, j);
            permutations(sb, n-1);
            swap(sb, i, j);

        }

        }

    }

    private static void swap(StringBuffer sb, int i, int j){
        if (i == j){
            return;
        }
        char temp = sb.charAt(i);

        sb.setCharAt(i, sb.charAt(j));
        sb.setCharAt(j, temp);
    }

    private static boolean isValidWord(StringBuffer sb){
        int index = Collections.binarySearch(words, sb.toString());

        if (index >= 0){
            return true;
        }else{
            return false;
        }
    }


    private static void readFile(String fileName){
        try{
           words = new ArrayList<>(
                Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8)
            );
            
        } catch (IOException e){
            e.printStackTrace();
        }
    }


}
