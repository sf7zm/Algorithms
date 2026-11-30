import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static List<Edge> kruskal(int[][] w){
        int n = w.length;
        List<Edge> edges = new ArrayList<>();
        //get edges list
        for (int i = 0; i < n-1 ; i++) {
            for (int j = i+1; j < n ; j++) {
                if (w[i][j] > 0){
                    edges.add(new Edge(i,j,w[i][j]));
                }
            }
        }
        Collections.sort(edges);
        DisjointSets disjointSets = new DisjointSets(n);
        List<Edge> F = new ArrayList<>();
        //main for
        for (Edge e : edges) {
            if (!disjointSets.equal(e.start, e.end)) {
                disjointSets.merge(e.start, e.end);
                F.add(e);
            }
        }
        return F ;
    }

//    public static Node buildTree(Map<Character,Integer> freq) {
//
//    }
//    public static Map<Character,String> encodingMyData(Node node){
//
//    }
//    public static String decode(Node n , String s){
//
//    }



    public static void main(String[] args)throws IOException {
//        int[][] w = {
//                {0, 4, 3, 0, 0, 0, 0},
//                {0, 0, 4, 3, 0, 0, 0},
//                {0, 4, 0, 1, 2, 0, 0},
//                {0, 3, 1, 0, 4, 5, 0},
//                {0, 0, 2, 4, 0, 2, 3},
//                {0, 0, 0, 5, 2, 0, 6},
//                {0, 0, 0, 0, 3, 6, 0}
//        };
//        List<Edge> edges = kruskal(w);
//        int MinimumWeight = 0;
//        for (Edge e : edges) {
//            MinimumWeight += e.weight;
//            System.out.println(e.start + "--" + e.end + " : " + e.weight);
//        }
//        System.out.println("Minimum Spanning Tree Weight = "+MinimumWeight);
        Map<Character, Integer> freq = new HashMap<>();

        freq.put('A', 5);
        freq.put('B', 2);
        freq.put('C', 8);
        freq.put('D', 3);
        freq.put('E', 6);

        Node root = Huffman.buildHuffmanTree(freq);
        String message = Files.readString(Path.of("D:MESSAGE.txt"));
        System.out.println(Huffman.getFrequency(message));
    }
}