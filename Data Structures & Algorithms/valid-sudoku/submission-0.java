class Solution {
    public boolean isValidSudoku(char[][] board) {
            Set<Integer> sudokuLat = new HashSet<>();
            Set<Integer> sudokuLong = new HashSet<>();
            Set<Integer> sudokuSquare = new HashSet<>();

        for (int i = 0; i < board.length; i += 3) {

            for (int j = 0; j < board[i].length; j += 3) {

                for (int k = i; k < i + 3; k++) {

                    for (int l = j; l < j + 3; l++) {
                        
                        if (Character.getNumericValue(board[k][l]) != -1 && !sudokuSquare.add(Character.getNumericValue(board[k][l]))) {
                            System.out.println("1");
                            return false;
                        }          
                    }        
                }

                sudokuSquare.clear();
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (Character.getNumericValue(board[i][j]) != -1 && !sudokuLat.add(Character.getNumericValue(board[i][j]))) {
                    System.out.println("2");
                    return false;
                }
                if (Character.getNumericValue(board[j][i]) != -1 && !sudokuLong.add(Character.getNumericValue(board[j][i]))) {
                    System.out.println("3");
                    return false;
                }
            }
            sudokuLat.clear();
            sudokuLong.clear();
        }

        return true;
    }
}
