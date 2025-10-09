public class Main {
    public static void main(String[] args) {

        //Test 1 for scoreGuess method
        WordMatch w = new WordMatch("mississippi");
        System.out.println(w.scoreGuess("i"));
        System.out.println(w.scoreGuess("iss"));
        System.out.println(w.scoreGuess("issipp"));
        System.out.println(w.scoreGuess("mississippi"));
        System.out.println();

        //Test 2 for scoreGuess method
        WordMatch m = new WordMatch("aaaabb");
        System.out.println(m.scoreGuess("a"));
        System.out.println(m.scoreGuess("aa"));
        System.out.println(m.scoreGuess("aaa"));
        System.out.println(m.scoreGuess("aabb"));
        System.out.println(m.scoreGuess("c"));
        System.out.println();

        //Test for findBetterGuess method
        WordMatch game = new WordMatch("concatenation");
        System.out.println(game.scoreGuess("ten"));
        System.out.println(game.scoreGuess("nation"));
        System.out.println(game.findBetterGuess("ten","nation"));
        System.out.println(game.scoreGuess("con"));
        System.out.println(game.scoreGuess("cat"));
        System.out.println(game.findBetterGuess("con","cat"));

    }
}
