public class Edge {
    int u, v, weight;
    Edge next;

    Edge(int u, int v, int w) {
        this.u = u; this.v = v; this.weight = w;
        this.next = null;
    }
}
