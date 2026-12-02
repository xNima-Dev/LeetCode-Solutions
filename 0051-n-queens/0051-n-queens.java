import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        Set<Integer> cols = new HashSet<>();
        Set<Integer> mainDiag = new HashSet<>(); // row - col
        Set<Integer> antiDiag = new HashSet<>(); // row + col

        backtrack(0, n, board, cols, mainDiag, antiDiag, result);
        return result;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            Set<Integer> cols,
            Set<Integer> mainDiag,
            Set<Integer> antiDiag,
            List<List<String>> result
    ) {
        if (row == n) {
            List<String> snapshot = new ArrayList<>(n);
            for (char[] r : board) {
                snapshot.add(new String(r));
            }
            result.add(snapshot);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col;
            int d2 = row + col;

            if (cols.contains(col) || mainDiag.contains(d1) || antiDiag.contains(d2)) {
                continue;
            }

            // Place queen
            board[row][col] = 'Q';
            cols.add(col);
            mainDiag.add(d1);
            antiDiag.add(d2);

            backtrack(row + 1, n, board, cols, mainDiag, antiDiag, result);

            // Backtrack
            board[row][col] = '.';
            cols.remove(col);
            mainDiag.remove(d1);
            antiDiag.remove(d2);
        }
    }
}