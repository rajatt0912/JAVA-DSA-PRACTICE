
import java.util.List;

public class findindegree {
    public void findedge()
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

        
        for (int i = 0; i < n; i++) {
            System.out.println("Vertex " + i + ": " + inDegree[i]);
        }
    }
}
