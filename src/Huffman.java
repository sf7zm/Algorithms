import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {
    public static Map<Character,Integer> getFrequency(String message){
        Map<Character,Integer> freq = new HashMap<>();
        for (int i = 0; i < message.length(); i++) {
            freq.put(message.charAt(i), freq.getOrDefault(message.charAt(i),0)+1);
        }
        return freq;
    }
    public static Node buildHuffmanTree(Map<Character, Integer> freq) {
        PriorityQueue<Node> p = new PriorityQueue<>();
        for (Map.Entry<Character,Integer> entry : freq.entrySet()){
            char c = entry.getKey();
            int  value = entry.getValue();
            p.add(new Node(c,value));
        }
        while (p.size() != 1){
            Node left = p.poll();
            Node right = p.poll();
            Node root = new Node(' ', left.freq+right.freq);
            root.left = left;
            root.right = right;
            p.add(root);
        }
        return p.poll();
    }

//    public static Map<Character,String> encodingMyData(Node root){
//
//    }
    public static void printTree(Node root){
        if (root.right == null)
            return;
        if (root.left == null)
            return;
        System.out.println(root.freq);
        printTree(root.left);
        printTree(root.right);
    }
}
