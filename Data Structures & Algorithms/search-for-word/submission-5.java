class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                boolean found = dfs(board, word, i, j, 0, new HashSet<String>());
                if(found) return true;
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int searchX, int searchY, int depth, Set<String> visited) {
        String visitedKey = searchX + "|" + searchY;
        if(searchX < 0 || searchX >= board.length) {
            visited.remove(visitedKey);
            return false;
        }
        if(searchY < 0 || searchY >= board[0].length) {
            visited.remove(visitedKey);
            return false;
        }
        if(depth >= word.length()) {
            // visited.remove(visitedKey);
            visited.clear();
            return false;
        } 
        if(visited.contains(visitedKey)) {
            return false; // you are not supposed to come this way
        }
        if(word.charAt(depth) == board[searchX][searchY]) {
            System.out.println(board[searchX][searchY]);
            visited.add(visitedKey);
            if (word.length() - 1 == depth) {
                return true;
            }
            boolean found = 
                    dfs(board, word, searchX, searchY + 1, depth + 1, visited) || //
                    dfs(board, word, searchX + 1, searchY, depth + 1, visited) || //
                    dfs(board, word, searchX, searchY - 1, depth + 1, visited) || //
                    dfs(board, word, searchX - 1, searchY, depth + 1, visited); //
            if(found) {
                return true;
            } else {
                visited.remove(visitedKey);
                return false;
            }
        }
        visited.remove(visitedKey);
        return false;
    }
}
