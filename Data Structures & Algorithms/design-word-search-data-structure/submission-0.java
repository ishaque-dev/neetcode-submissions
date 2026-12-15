class WordDictionary {
    TrieNode<Character> root;

    public WordDictionary() {
        root = new TrieNode<Character>();
    }

    public void addWord(String word) {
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
          return searchInNode(word, root);
    }

    public boolean searchInNode(String word, TrieNode<Character> node) {
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == '.') {
                for (Character c : node.characterMap.keySet()) {
                    if (searchInNode(word.substring(i + 1), node.getCharNode(c))) {
                        return true;
                    }
                }
                return false;
            }

            if (!node.containsKey(ch)) {
                return false;
            }
            node = node.getCharNode(ch);
        }

        return node.isEnd;
    }
}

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
