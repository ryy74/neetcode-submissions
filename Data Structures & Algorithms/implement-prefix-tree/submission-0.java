class PrefixTree {

    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isWord = false;
    }

    private TrieNode root = new TrieNode();

    public PrefixTree() {
    }

    public void insert(String word) {
        TrieNode curr = this.root;

        for (char c : word.toCharArray()) {
            if (!curr.children.containsKey(c)) {
                curr.children.put(c, new TrieNode());
            }
            curr = curr.children.get(c);
        }

        curr.isWord = true;
    }

    public boolean search(String word) {
        TrieNode curr = this.root;

        for (char c : word.toCharArray()) {
            if (!curr.children.containsKey(c)) {
                return false;
            }
            curr = curr.children.get(c);
        }

        return curr.isWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = this.root;

        for (char c : prefix.toCharArray()) {
            if (!curr.children.containsKey(c)) {
                return false;
            }
            curr = curr.children.get(c);
        }
        
        return true;
    }
}
