public class TrieNode<T> {
    Map<T, TrieNode<T>> characterMap;
    boolean isEnd;

    public TrieNode() {
        characterMap = new HashMap<>();
    }

    public boolean containsKey(T key) {
        return characterMap.containsKey(key);
    }

    public TrieNode<T> getCharNode(T key) {
        return characterMap.get(key);
    }

    public void putChar(T key, TrieNode<T> trieNode) {
        characterMap.put(key, trieNode);
    }

    public void setEnd() {
        isEnd = true;
    }

    public boolean getIsEnd() {
        return isEnd;
    }
}

class PrefixTree {
    TrieNode<Character> root;
    private TrieNode<Character> searchPref(String word) {
        TrieNode<Character> node = root;
        for (int i = 0; i < word.length(); i++) {
            if (node.containsKey(word.charAt(i))) {
                node = node.getCharNode(word.charAt(i));
            } else {
                return null;
            }
        }
        return node;
    }
    public PrefixTree() {
        root = new TrieNode<Character>();
    }

    public void insert(String word) {
        TrieNode<Character> node = root;
        for (int i = 0; i < word.length(); i++) {
            if (!node.containsKey(word.charAt(i))) {
                node.putChar(word.charAt(i), new TrieNode<>());
            }
            node = node.getCharNode(word.charAt(i));
        }
        node.setEnd();
    }

    public boolean search(String word) {
        TrieNode<Character> node = searchPref(word);
        return node != null && node.getIsEnd() == true;
    }

    public boolean startsWith(String prefix) {
            TrieNode<Character> node = searchPref(prefix);
        return node != null;
    }
}
