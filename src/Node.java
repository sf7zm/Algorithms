public class Node implements Comparable<Node> {
  int start;
  int end;
  int weight;

  public Node(int s,int e,int w){
      this.start = s;
      this.end = e;
      this.weight = w;
  }

  public int  compareTo(Node e){
      return Integer.compare(this.weight,e.weight);
  }




}
