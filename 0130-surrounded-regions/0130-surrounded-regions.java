import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static final int[][] DIRECTIONS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public void solve(char[][] board) {
        int m = board.length;
        if (m == 0) return;
        int n = board[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        // 1. Seed BFS from all border 'O' cells
        for (int r = 0; r < m; r++) {
            enqueueIfSafe(board, r, 0, queue);
            enqueueIfSafe(board, r, n - 1, queue);
        }
        for (int c = 0; c < n; c++) {
            enqueueIfSafe(board, 0, c, queue);
            enqueueIfSafe(board, m - 1, c, queue);
        }

        // 2. Flood-fill all 'O' cells reachable from the border
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int[] dir : DIRECTIONS) {
                enqueueIfSafe(board, r + dir[0], c + dir[1], queue);
            }
        }

        // 3. Capture surrounded 'O' -> 'X' and restore safe 'S' -> 'O'
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'S') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void enqueueIfSafe(char[][] board, int r, int c, Deque<int[]> queue) {
        int m = board.length;
        int n = board[0].length;
        if (r >= 0 && r < m && c >= 0 && c < n && board[r][c] == 'O') {
            board[r][c] = 'S';
            queue.offer(new int[]{r, c});
        }
    }
}