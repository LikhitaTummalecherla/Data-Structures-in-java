import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int item) {
        data = item;
        left = right = null;
    }
}

class BinaryTree {

    public Node buildTree(List<Integer> list, int index) {
        
        if (index >= list.size()) {
            return null;
        }

        Node root = new Node(list.get(index));

        root.left = buildTree(list, 2 * index + 1);  
		root.right = buildTree(list, 2 * index + 2); 
        return root;
    }

    public void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left); 
        System.out.print(root.data + " "); 
		inorder(root.right); 
    }

    public void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " "); 
        preorder(root.left); 
        preorder(root.right); 
    }

    public void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left); 
        postorder(root.right); 
        System.out.print(root.data + " ");
    }
	
	public void levelOrder(Node root) { 
        if (root == null) return;  
        Queue<Node> queue = new LinkedList<>();  
        queue.add(root);  

        while (!queue.isEmpty()) { 
            Node current = queue.poll();  
			System.out.print(current.data + " ");  
			
			if (current.left != null) queue.add(current.left); 
            if (current.right != null) queue.add(current.right); 
        }
    }
}

public class BinaryTreeTraversal {
    public static void main(String[] args) {
        List<Integer> treeList = List.of(50, 30, 70, 20, 40, 60, 80);
        
		BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(treeList, 0); 

        System.out.println("Inorder Traversal:");
        tree.inorder(root);  
        System.out.println();

        System.out.println("Preorder Traversal:");
        tree.preorder(root);  
        System.out.println();

        System.out.println("Postorder Traversal:");
        tree.postorder(root);  
        System.out.println();
		
		System.out.println("Level Order Traversal:");
        tree.levelOrder(root);  
        System.out.println();
    }
}
