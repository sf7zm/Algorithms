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
    public static void buildCodes(Node root, String code , Map<Character,String> map){
        if (root == null){
            return;
        }
        if (root.left == null && root.right == null){
            map.put(root.ch,code);
            return;
        }
        buildCodes(root.left,code+"0",map);
        buildCodes(root.right,code+"1",map);
    }
    public static Map<Character,String> encodingMyData(Node root){
       Map<Character,String> map = new HashMap<>();
        buildCodes(root,"",map);
       return map;
    }
    public static String decoding(String encodedData , Node root){
        Node temp  = root;
        String message = "";
        for (int i = 0; i < encodedData.length(); i++) {
            if (encodedData.charAt(i) == '0')
                root = root.left;
            else if (encodedData.charAt(i) == '1')
                root = root.right;
            if(root.left == null && root.right == null){
                message = message.concat(""+ root.ch);
                root = temp;
            }
        }
        return message;
    }
    public static void printTree(Node root){
        if (root == null)
            return;

        System.out.println(root.freq);

        printTree(root.left);
        printTree(root.right);
    }
}
