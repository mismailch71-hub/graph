public class PQNode {
    int vertex;
    int distance;
    PQNode next;

    PQNode(int v, int d) {
        vertex = v;
        distance = d;
        next = null;
    }
}