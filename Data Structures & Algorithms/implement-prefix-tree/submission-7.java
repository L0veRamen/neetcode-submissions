class TrieNode {
    TrieNode[] children = new TrieNode[26];
    int passCnt, endCnt;
}

class PrefixTree {
    TrieNode root;
    public PrefixTree() {
       root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        node.passCnt++;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.children[i] == null)
                node.children[i] = new TrieNode();
            node = node.children[i];
            node.passCnt++;
        }
        node.endCnt++;
    }

    private TrieNode walk(String s) {
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            node = node.children[ch - 'a'];
            if (node == null)
                return null;
        }
        return node;
    }

    public boolean search(String word) {
        TrieNode n = walk(word);
        return n != null && n.endCnt > 0;
    }

    public boolean startsWith(String prefix) {
        TrieNode n = walk(prefix);
        return n != null && n.passCnt > 0;
    }
}
