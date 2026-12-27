class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (
                        search(
                            board, 
                            word, 
                            0, 
                            new HashSet<>(), 
                            new ArrayList<>(List.of(i, j))
                        )
                    ) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean search(char[][] board, String word, int index, Set<List<Integer>> visited, List<Integer> coordinates) {
        if (board[coordinates.get(0)][coordinates.get(1)] != word.charAt(index)) {
            return false;
        }

        if (index == word.length() - 1) {
            return true;
        } 

        visited.add(coordinates);

        Set<List<Integer>> neighbors = new HashSet<>();

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int[] dir : directions) {
            int row = coordinates.get(0) + dir[0];
            int col = coordinates.get(1) + dir[1];

            if (row >= 0 && row < board.length && col >= 0 && col < board[0].length) {
                List<Integer> neighbor = List.of(row, col);

                if (!visited.contains(neighbor)) {
                    neighbors.add(neighbor);
                }
            }
        }

        for (List<Integer> neighbor : neighbors) {
            if (search(board, word, index + 1, visited, neighbor)) {
                return true;
            }
        }

        visited.remove(coordinates);

        return false;
    }
}
