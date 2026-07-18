
class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = 9;
        
        HashSet<Character>[] rows = new HashSet[n];
        HashSet<Character>[] cols = new HashSet[n];
        HashSet<Character>[] squares = new HashSet[n];
        
        for (int i = 0; i < n; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            squares[i] = new HashSet<>();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                char val = board[i][j];

                if (val == '.') continue;

                int squareIndex = (i / 3) * 3 + j / 3;

                if (rows[i].contains(val) || cols[j].contains(val) || squares[squareIndex].contains(val)) {
                    return false;
                }

                rows[i].add(val);
                cols[j].add(val);
                squares[squareIndex].add(val);
            }
        }
        
        return true;
    }
}
