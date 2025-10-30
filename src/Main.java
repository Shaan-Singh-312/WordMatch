import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        System.out.println(read());
    }
    public static int read() throws FileNotFoundException{
        File f = new File("Guesses.txt");
        Scanner s = new Scanner(f);
        int score = 0;
        for (int i = 0; i < 1000; i++){
            String word = s.next();
            System.out.print(word);
            WordMatch w = new WordMatch(word);
            int x = w.scoreGuess(s.next());
            int y = w.scoreGuess(s.next());
            System.out.println(" ("+ x + " " + y + ")");
            if (x > y) score += x;
            else score += y;
            System.out.println(score);
        }
        return score;
    }
}
