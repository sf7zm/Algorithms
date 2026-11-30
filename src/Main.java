import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            if (!disjointSets.equal(e.start,e.end)){
                disjointSets.merge(e.start,e.end);
                F.add(e);
            }
        }
        return F ;
    }




    public static void main(String[] args) {
        int[][] w = {
                {0, 4, 3, 0, 0, 0, 0},
                {0, 0, 4, 3, 0, 0, 0},
                {0, 4, 0, 1, 2, 0, 0},
                {0, 3, 1, 0, 4, 5, 0},
                {0, 0, 2, 4, 0, 2, 3},
                {0, 0, 0, 5, 2, 0, 6},
                {0, 0, 0, 0, 3, 6, 0}
        };
        List<Edge> edges = kruskal(w);
        int MinimumWeight = 0;
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            MinimumWeight += e.weight;
            System.out.println(e.start + "--" + e.end + " : " + e.weight);
        }
        System.out.println("Minimum Spanning Tree Weight = "+MinimumWeight);
    }
}