
import java.util.Arrays;
import java.util.Comparator;

public class CaseInsensitiveLeaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must be equal");
        }

        Integer[] indices = new Integer[players.length];

        // Store original player indices
        for (int i = 0; i < players.length; i++) {
            indices[i] = i;
        }

        // Sort using custom Comparator
        Arrays.sort(indices, new Comparator<Integer>() {

            @Override
            public int compare(Integer a, Integer b) {

                // Sort scores in descending order
                int result = Integer.compare(scores[b], scores[a]);

                if (result != 0) {
                    return result;
                }

                // Break ties alphabetically (case-insensitive)
                return String.CASE_INSENSITIVE_ORDER.compare(
                    players[a], players[b]
                );
            }
        });

        // Display leaderboard
        System.out.println("Leaderboard:");

        for (int index : indices) {
            System.out.println(
                players[index] + " - " + scores[index]
            );
        }
    }

    public static void main(String[] args) {

        String[] players = {"john", "Alice", "BOB", "alice"};
        int[] scores = {100, 150, 100, 150};

        rankPlayers(players, scores);
    }
}
