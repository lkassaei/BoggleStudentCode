// Boggle by Lily Kassaei
import java.util.ArrayList;
import java.util.Arrays;

public class Boggle {
    // Global TST for easy access
    public static TST tst;

    // Find all words in Boggle board that also exist in dictionary
    public static String[] findWords(char[][] board, String[] dictionary) {

        // Create list to store all words that are both in Boggle board and dictionary
        ArrayList<String> goodWords = new ArrayList<String>();

        // Store all dictionary in TST for 0(1) lookups
        tst = new TST(dictionary);

        // Create visited array to mark places we have been in the board
        int[][] visited = new int[board.length][board[0].length];

        // Traverse through board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                // Create new string for prefix we are building and call DFS to build it
                String word = "";
                dfs(i, j, word, visited, goodWords, board);
            }
        }

        // Convert the list into a sorted array of strings, then return the array.
        String[] sol = new String[goodWords.size()];
        goodWords.toArray(sol);
        Arrays.sort(sol);

        return sol;
    }

    // Performs Depth First Search to find all possible words from a given row col on the Boggle Board
    // Add words that are found in TST to goodWords
    public static void dfs(int row, int col, String word, int[][] visited, ArrayList<String> goodWords, char[][] board) {
        // If we are out of bounds or have visited this spot
        if (row < 0 || col < 0 || row > visited.length - 1 || col > visited[0].length - 1 || visited[row][col] == 1) {
            return;
        }

        // Get the current char and add to create new prefix
        char current = board[row][col];
        String newWord = word + current;

        // If this word is not a valid prefix, return
        if (!tst.hasPrefix(newWord)) {
            return;
        }

        // If it is a valid word and is not a duplicate add to goodWords
        if (tst.lookup(newWord) && !goodWords.contains(newWord)) {
            goodWords.add(newWord);
        }

        // Mark this square visited
        visited[row][col] = 1;

        // recurse up, down, left, right with updated word
        dfs(row + 1, col, newWord, visited, goodWords, board);
        dfs(row - 1, col, newWord, visited, goodWords, board);
        dfs(row, col + 1, newWord, visited, goodWords, board);
        dfs(row, col - 1, newWord, visited, goodWords, board);

        // Mark this square as NOT visited
        visited[row][col] = 0;
    }
}
