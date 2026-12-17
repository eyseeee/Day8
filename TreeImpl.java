package Day8;

public class TreeImpl {
    static class Node{
    	int data;
    	Node left,right;
    	Node(int data){
    		this.data = data;
    	}
    }
    static void inorder(Node n) {
    	if(n==null) return;
    	inorder(n.left);
    	System.out.println(n.data);
    	inorder(n.right);
    }
    static void preorder(Node n) {
    	if(n==null) return;
    	System.out.println(n.data);
    	preorder(n.left);
    	preorder(n.right);
    }
    static void postorder(Node n) {
    	if(n==null) return;
    	postorder(n.left);
    	postorder(n.right);
    	System.out.println(n.data);
    }
    static void levelorder(Node n) {
    	int height =1 ;
    	if(n!=null) {
    		height++;
    		if(n.left!=null||n.right!=null) {
    			height++;
    			levelorder(n.left);
    			levelorder(n.right);
    			System.out.println("height:"+height);
    		}
    	}
    }
    public static void main(String[] args) {
    	Node root = new Node(4);
    	root.left = new Node(2);
    	root.right = new Node(5);
    	root.left.left = new Node(1);
    	root.left.right = new Node(3);
    	System.out.println("Root: "+root.data);
    	System.out.println("Inorder:");
    	inorder(root);
    	System.out.println("Preorder:");
    	preorder(root);
    	System.out.println("Postorder:");
    	postorder(root);
    	levelorder(root);
    }
}