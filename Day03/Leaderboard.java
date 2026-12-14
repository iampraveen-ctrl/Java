import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    public static String[] rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, Comparator
                .comparingInt((Integer i) -> scores[i])
                .reversed()
                .thenComparing(i -> players[i], String.CASE_INSENSITIVE_ORDER));

        String[] result = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            result[i] = players[indexes[i]];
        }

        return result;
    }

    public static void main(String[] args) {

        String[] players = {"Kumar", "Arun", "praveen", "Bala"};
        int[] scores = {85, 95, 95, 80};

        System.out.println(Arrays.toString(rankPlayers(players, scores)));
    }
}