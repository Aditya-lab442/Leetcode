class Solution {
    public boolean checkRow(char[][] board, int row) {
        Set<Character> temp = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == '.') {
                continue;
            }
            if (temp.contains(board[row][i])) {
                return false;
            }
            temp.add(board[row][i]);
        }
        return true;
    }

    public boolean checkCol(char[][] board, int col) {
        Set<Character> temp = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == '.') {
                continue;
            }
            if (temp.contains(board[i][col])) {
                return false;
            }
            temp.add(board[i][col]);
        }
        return true;
    }

    public boolean checkGrid(char[][] board, int n) {
        Set<Character> temp = new HashSet<>();
        int row = (n / 3) * 3;
        int col = (n % 3) * 3;
        for (int i = row; i < row + 3; i++) {
            for (int j = col; j < col + 3; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                if (temp.contains(board[i][j])) {
                    return false;
                }
                temp.add(board[i][j]);
            }
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            if (!checkRow(board, i)) {
                return false;
            }
            if (!checkCol(board, i)) {
                return false;
            }
            if (!checkGrid(board, i)) {
                return false;
            }
        }
        return true;
    }
}