public class Edge implements Comparable<Edge> {
  int start;
  int end;
  int weight;

  public Edge(int s, int e, int w){
      this.start = s;
      this.end = e;
      this.weight = w;
  }

  public int  compareTo(Edge e){
      return Integer.compare(this.weight,e.weight);
  }




}
