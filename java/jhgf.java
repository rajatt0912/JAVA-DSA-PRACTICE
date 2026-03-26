package java;

public class jhgf {
    import java.util.*;

public class InDegreeExample {
    public static int[] computeInDegree(List<List<Integer>> adj, int n) {
        int[] inDegree = new int[n]; 

        
        for (int u = 0; u < n; u++) {
           
            for (int v : adj.get(u)) {
                inDegree[v]++;
            }
        }

        return inDegree;
    }

    public static void main(String[] args) {
        int n = 4; 
        List<List<Integer>> adj = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(2);
        adj.get(2).add(3);

        int[] inDegree = computeInDegree(adj, n);

        System.out.println("In-Degree of each vertex:");
        for (int i = 0; i < n; i++) {
            System.out.println("Vertex " + i + ": " + inDegree[i]);
        }
    }
}

}
