public class VertexNode {
    int id;
    LinkedList neighbors;   
    VertexNode next;

    VertexNode(int id) {
        this.id = id;
        neighbors = new LinkedList();
        next = null;
    }
}