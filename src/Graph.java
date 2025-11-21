public class Graph {
    VertexNode vertices;  
    Edge edges;            

    Graph() {
        vertices = null;
        edges = null;
    }

    void addEdge(int u, int v, int w) {
        VertexNode vu = findOrCreateVertex(u);
        VertexNode vv = findOrCreateVertex(v);
        vu.neighbors.add(v);
        vv.neighbors.add(u);

        Edge e = new Edge(u, v, w);
        e.next = edges;
        edges = e;
    }

    VertexNode findOrCreateVertex(int id) {
        VertexNode p = vertices;
        while (p != null) {
            if (p.id == id) return p;
            p = p.next;
        }
        VertexNode baru = new VertexNode(id);
        baru.next = vertices;
        vertices = baru;
        return baru;
    }

    VertexNode findVertex(int id) {
        VertexNode p = vertices;
        while (p != null && p.id != id) p = p.next;
        return p;
    }

    
    void dijkstra(int start) {
        LinkedList dist   = new LinkedList();
        LinkedList parent = new LinkedList();


        VertexNode v = vertices;
        while (v != null) {
            dist.add(Integer.MAX_VALUE);
            parent.add(-1);
            v = v.next;
        }
        setValue(dist, start, 0);

        PQNode pq = null;
        pq = insertPQ(pq, start, 0);

        while (pq != null) {
            PQNode min = pq;
            pq = pq.next;
            int u = min.vertex;

            VertexNode vu = findVertex(u);
            Node neigh = vu.neighbors.head;
            while (neigh != null) {
                int vv = neigh.value;
                int weight = getWeight(u, vv);
                int newDist = getValue(dist, u) + weight;

                if (newDist < getValue(dist, vv)) {
                    setValue(dist, vv, newDist);
                    setValue(parent, vv, u);
                    pq = insertPQ(pq, vv, newDist);
                }
                neigh = neigh.next;
            }
        }

        printDijkstra(dist, parent, start);
    }

    PQNode insertPQ(PQNode head, int v, int d) {
        PQNode baru = new PQNode(v, d);
        if (head == null || d < head.distance) {
            baru.next = head;
            return baru;
        }
        PQNode p = head;
        while (p.next != null && p.next.distance <= d) p = p.next;
        baru.next = p.next;
        p.next = baru;
        return head;
    }


    void kruskal() {
        LinkedList parent = new LinkedList();
        LinkedList rank   = new LinkedList();

        VertexNode v = vertices;
        while (v != null) {
            parent.add(v.id);
            rank.add(0);
            v = v.next;
        }

        edges = sortEdges(edges);

        Edge mst = null;
        Edge tail = null;
        int total = 0;

        Edge e = edges;
        while (e != null) {
            int pu = find(parent, e.u);
            int pv = find(parent, e.v);
            if (pu != pv) {
                union(parent, rank, pu, pv);

                Edge baru = new Edge(e.u, e.v, e.weight);
                if (mst == null) mst = tail = baru;
                else { tail.next = baru; tail = baru; }
                total += e.weight;
            }
            e = e.next;
        }

        System.out.println("=== KRUSKAL MST ===");
        Edge p = mst;
        while (p != null) {
            System.out.println(p.u + " -- " + p.v + "  weight: " + p.weight);
            p = p.next;
        }
        System.out.println("Total weight: " + total);
    }

    Edge sortEdges(Edge head) {
        if (head == null) return null;
        boolean swapped;
        do {
            swapped = false;
            Edge p = head;
            while (p.next != null) {
                if (p.weight > p.next.weight) {
                    int tu = p.u, tv = p.v, tw = p.weight;
                    p.u = p.next.u; p.v = p.next.v; p.weight = p.next.weight;
                    p.next.u = tu; p.next.v = tv; p.next.weight = tw;
                    swapped = true;
                }
                p = p.next;
            }
        } while (swapped);
        return head;
    }

    int find(LinkedList list, int x) {
        int val = getValue(list, x);
        if (val == x) return x;
        return find(list, val);
    }

    void union(LinkedList parent, LinkedList rank, int x, int y) {
        int rx = getValue(rank, x);
        int ry = getValue(rank, y);
        if (rx > ry) setValue(parent, y, x);
        else {
            setValue(parent, x, y);
            if (rx == ry) setValue(rank, y, ry + 1);
        }
    }

    int getWeight(int u, int v) {
        Edge e = edges;
        while (e != null) {
            if ((e.u == u && e.v == v) || (e.u == v && e.v == u)) return e.weight;
            e = e.next;
        }
        return Integer.MAX_VALUE;
    }

    int getValue(LinkedList list, int vertexId) {
        Node n = list.head;
        VertexNode v = vertices;
        while (v != null) {
            if (v.id == vertexId) return n.value;
            n = n.next;
            v = v.next;
        }
        return Integer.MAX_VALUE;
    }

    void setValue(LinkedList list, int vertexId, int newVal) {
        Node n = list.head;
        VertexNode v = vertices;
        while (v != null) {
            if (v.id == vertexId) { n.value = newVal; return; }
            n = n.next;
            v = v.next;
        }
    }

    void printDijkstra(LinkedList dist, LinkedList parent, int start) {
        System.out.println("=== DIJKSTRA dari vertex " + start + " ===");
        System.out.println("Vertex   Jarak   Path");
        VertexNode v = vertices;
        Node d = dist.head;
        while (v != null) {
            int id = v.id;
            int distance = d.value;
            System.out.print(id + "        " + (distance == Integer.MAX_VALUE ? "INF" : distance) + "     ");
            printPath(parent, id);
            System.out.println();
            v = v.next;
            d = d.next;
        }
    }

    void printPath(LinkedList parent, int vertex) {
        int par = getValue(parent, vertex);
        if (par == -1) {
            System.out.print(vertex);
            return;
        }
        printPath(parent, par);
        System.out.print(" -> " + vertex);
    }
}
