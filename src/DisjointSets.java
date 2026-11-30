public class DisjointSets {
    int[] parents;
    int[] rank;

    public DisjointSets(int n){
        parents = new int[n];
        rank = new int[n];
        for (int i = 0; i < n ; i++) {
            parents[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int x){
        if (parents[x] == x)
            return x;
        return find(parents[x]);
    }

    public void merge(int x , int y){
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY)
            return;

        if (rank[rootX] < rank[rootY]){
            parents[rootX] = parents[rootY];
        } else if (rank[rootY] < rank[rootX]) {
            parents[rootY] = parents[rootX];
        }
        else {
            parents[rootX] = parents[rootY];
            rank[rootY]++;
        }

    }




    public boolean equal(int x,int y){
        return find(x) == find(y);
    }

}
