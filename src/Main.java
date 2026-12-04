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
        Map<Character, Integer> freq = new HashMap<>();

        freq.put('A', 2);
        freq.put('B', 4);
        freq.put('C', 7);
        freq.put('D', 11);
        freq.put('E', 15);


    }
}