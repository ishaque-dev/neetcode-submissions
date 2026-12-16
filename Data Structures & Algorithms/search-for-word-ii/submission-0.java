class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    private void insert(TrieNode root, String word) {
        TrieNode node = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }

            node = node.children[index];
        }

        node.word = word;
    }

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();
        TrieNode root = new TrieNode();

        // Insert all words into the Trie
        for (String word : words) {
            insert(root, word);
        }

        // Start DFS from every cell
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, result);
            }
        }

        return result;
    }

    private void dfs(
        char[][] board,
        int r,
        int c,
        TrieNode node,
        List<String> result
    ) {

        // Boundary check
        if (r < 0 || c < 0 ||
            r >= board.length || c >= board[0].length) {
            return;
        }

        char ch = board[r][c];

        // Already visited or prefix does not exist
        if (ch == '#' || node.children[ch - 'a'] == null) {
            return;
        }

        // Move to the next TrieNode
        node = node.children[ch - 'a'];

        // Found a complete word
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }

        // Mark as visited
        board[r][c] = '#';

        // Explore all four directions
        dfs(board, r + 1, c, node, result);
        dfs(board, r - 1, c, node, result);
        dfs(board, r, c + 1, node, result);
        dfs(board, r, c - 1, node, result);

        // Backtrack
        board[r][c] = ch;
    }
}