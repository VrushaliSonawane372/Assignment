
class Node
{
    int data;
    Node left;
    Node right;

    Node(int val)
    {
        data = val;
        left = right = null;
    }
}

class BST
{
  public void printDistance(Node node, int k)
  {
    if(node == null) return;
    if(k == 0)
    {
        System.out.println(node.data);
        return;
    }
    printDistance(node.left, k-1);
    printDistance(node.right, k-1);
  }
}
public class KthDistance
{
    public static void main(String args[])
    {
        int k = 2;
       BST bobj = new BST();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(4);
        root.left.left = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println("Nodes at Kth Distance from Root : ");
       bobj.printDistance(root,k);
    }    
}
