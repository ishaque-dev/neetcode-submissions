class Solution {
    int[][] directions = {
        {0, 1},
        {1, 0},
        {-1, 0},
        {0, -1},

    };
    public boolean exist(char[][] board, String word) {
        int rowCount = board.length;
        int colCount = board[0].length;
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                if (board[i][j] == word.charAt(0) && existBackTrack(board, i, j, 0, word)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean existBackTrack(char[][] board, int i, int j, int index, String word) {
        int rows = board.length;
        int columns = board[0].length;
           if (word.length() == index) {
            return true;
        }
        if (i < 0 || i >= rows || j < 0 || j >= columns || board[i][j] == '$') {
            return false;
        }
        if (board[i][j] != word.charAt(index)) {
            return false;
        }
        char temp = board[i][j];
        board[i][j] = '$';
        for (int[] dir : directions) {
            int newRow = i + dir[0];
            int newColumn = j + dir[1];
            if (existBackTrack(board, newRow, newColumn, index + 1, word)) {
                return true;
            }
        }
        board[i][j] = temp;
        return false;
    }
}
