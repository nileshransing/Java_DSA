package Java_DSA.Search;

    class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class Insert_node {

    public static Node insert(Node root, int key) {

        // Base condition
        if (root == null) {
            return new Node(key);
        }

        if (key < root.data) {
            root.left = insert(root.left, key);
        }
        else if (key > root.data) {
            root.right = insert(root.right, key);
        }

        return root;
    }

    public static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = null;

        int arr[] = {50, 30, 70, 20, 40, 60, 80};

        for (int value : arr) {
            root = insert(root, value);
        }

        System.out.println("BST Inorder:");
        inorder(root);
    }
}
    
