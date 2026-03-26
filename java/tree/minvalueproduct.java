public class minvalueproduct {
    public static class Node{
        int data;
        Node left;
        Node right;
       public  Node(int data)
        {
            this.data=data;
        }
    }
        public static int minvalue(Node root)
        {
               if(root==null) return Integer.MAX_VALUE;
               return Math.min(root.data, Math.min(minvalue(root.left), minvalue(root.right)));
        }
        public static int product(Node root)
        {
            if(root==null)
            {
                return 1;
            }
            return root.data*product(root.left)*product(root.right);
        }
        public static void printlevel(Node root,int n)
        {
            if(root== null)return;
            if(n==1) System.out.print(root.data+" ");
              printlevel(root.left,n-1);
              printlevel(root.right,n-1);
        }

        public static void main(String[] args) {
            Node root =new Node(1);
            Node a=new Node(2);
             Node b=new Node(3);
             root.left=a;
             root.right=b;
              Node c=new Node(4);
               Node d=new Node(5);
               a.left=c;
               a.right=d;
                Node e=new Node(6);
                 Node f=new Node(7);
                 b.left=e;
                 b.right=f;
                System.out.println( minvalue(root));
                System.out.println(product(root));
                printlevel(root,1);
                System.out.println();
                printlevel(root, 2);
                System.out.println();
                printlevel(root, 3);
        }
    }

