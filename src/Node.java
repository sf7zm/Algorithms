public class Node implements Comparable<Node> {
    Node left;
    Node right;
    char ch;
    int freq;

    public Node(char c,int freq) {
        this.ch = c;
        this.freq = freq;
        left = null;
        right = null;
    }


    @Override
    public int compareTo(Node o) {
        return Integer.compare(this.freq,o.freq);
    }
}
