import java.util.*;

class TreeNode {
    int data;
    TreeNode left, right;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class TreeBasicTerminologies {
	static void printChildren(TreeNode root) {
        if (root == null) return;

        System.out.print("Children of node " + root.data + ": ");
        if (root.left != null) System.out.print(root.left.data + " ");
        if (root.right != null) System.out.print(root.right.data);
        System.out.println();
    }
    static void printLeafNodes(TreeNode root) {
        if (root == null) return;

        if (root.left == null && root.right == null) { 
			System.out.print(root.data + " ");
            return;
        }

        if (root.left != null) printLeafNodes(root.left);
        if (root.right != null) printLeafNodes(root.right);
    }

    static void printDegrees(TreeNode root) {
        if (root == null) return;

        int degree = 0;
        if (root.left != null) degree++;
        if (root.right != null) degree++;

        System.out.println("Node " + root.data + " has degree: " + degree);

        if (root.left != null) printDegrees(root.left);
        if (root.right != null) printDegrees(root.right);
    }

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(0, 1, 2, 3, 4, null, 5);

        TreeNode root = convertListToBinaryTree(list);

        System.out.println("Tree Children:");
        printChildren(root);
        if (root.left != null) printChildren(root.left);
        if (root.right != null) printChildren(root.right);

        System.out.println("\nLeaf Nodes:");
        printLeafNodes(root);
        System.out.println();

        System.out.println("\nDegrees of Nodes:");
        printDegrees(root);
    }

    public static TreeNode convertListToBinaryTree(List<Integer> list) {
        if (list == null || list.isEmpty()) return null;

        TreeNode root = new TreeNode(list.get(0));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int i = 1; 
        while (!queue.isEmpty() && i < list.size()) {
            TreeNode current = queue.poll();

            if (i < list.size() && list.get(i) != null) {
                current.left = new TreeNode(list.get(i));
                queue.add(current.left);
            }
            i++;

            if (i < list.size() && list.get(i) != null) {
                current.right = new TreeNode(list.get(i));
                queue.add(current.right);
            }
            i++;
        }
        return root;
    }
}
