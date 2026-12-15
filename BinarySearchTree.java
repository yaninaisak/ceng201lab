import java.util.Scanner;
public class BinarySearchTree {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
    // insert a new node
    public static Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        }
        return node;
    }
    // find the smallest node
    public static Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    // delete a node
    public static Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }
        // search for the node
        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            // case 1: node has no children
            if (node.left == null && node.right == null) {
                return null;
            }
            // case 2: node has one child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // case 3: node has two children
            //find the smallest value on the right
            Node minNode = findMin(node.right);
            // copy the node value
            node.data = minNode.data;
            // delete the original node
            node.right = delete(node.right, minNode.data);
        }
        return node;
    }
    // display inorder traversal
    public static void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
    // display preorder traversal
    public static void preorder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }
    // calculate the height
    public static int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
    // display the tree as a pyramid
    public static void displayTree(Node root) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        int h = height(root);
        int size = (int) Math.pow(2, h + 1);
        int width = (int) Math.pow(2, h + 2);
        Node[] nodes = new Node[size];
        char[][] tree = new char[2 * h + 1][width];
        // fill the tree with spaces
        for (int i = 0; i < tree.length; i++) {
            for (int j = 0; j < width; j++) {
                tree[i][j] = ' ';
            }
        }
        // place the root
        nodes[1] = root;
        // place the other nodes
        for (int i = 1; i < size / 2; i++) {
            if (nodes[i] != null) {
                nodes[2 * i] = nodes[i].left;
                nodes[2 * i + 1] = nodes[i].right;
            }
        }
        // draw the nodes and branches
        for (int level = 0; level <= h; level++) {
            int count = (int) Math.pow(2, level);
            for (int k = 0; k < count; k++) {
                int i = count + k;
                if (nodes[i] == null) {
                    continue;
                }
                int position = (2 * k + 1) * width / (2 * count);
                String value = String.valueOf(nodes[i].data);
                int first = position - value.length() / 2;
                for (int j = 0; j < value.length(); j++) {
                    tree[2 * level][first + j] = value.charAt(j);
                }
                if (level < h) {
                    int leftPosition = (4 * k + 1) * width / (4 * count);
                    int rightPosition = (4 * k + 3) * width / (4 * count);
                    if (nodes[i].left != null) {
                        tree[2 * level + 1][(position + leftPosition) / 2] = '/';
                    }
                    if (nodes[i].right != null) {
                        tree[2 * level + 1][(position + rightPosition) / 2] = '\\';
                    }
                }
            }
        }
        // print the tree without removing leading spaces
        for (int i = 0; i < tree.length; i++) {
            int last = width - 1;
            while (last >= 0 && tree[i][last] == ' ') {
                last--;
            }
            if (last >= 0) {
                System.out.println(new String(tree[i], 0, last + 1));
            }
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node root = null;
        // read the number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();
        // read the elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }
        // display the initial tree
        System.out.println("\nInitial BST:");
        displayTree(root);
        System.out.print("Inorder: ");
        inorder(root);
        System.out.print("\nPreorder: ");
        preorder(root);
        // delete a leaf node
        System.out.print("\n\nEnter the leaf node to delete: ");
        int leaf = input.nextInt();
        root = delete(root, leaf);
        System.out.println("\nBST after deleting leaf node:");
        displayTree(root);
        System.out.print("Inorder: ");
        inorder(root);
        // delete a node with one child
        System.out.print("\n\nEnter the node with one child to delete: ");
        int oneChild = input.nextInt();
        root = delete(root, oneChild);
        System.out.println("\nBST after deleting node with one child:");
        displayTree(root);
        System.out.print("Inorder: ");
        inorder(root);
        // delete a node with two children
        System.out.print("\n\nEnter the node with two children to delete: ");
        int twoChildren = input.nextInt();
        root = delete(root, twoChildren);
        System.out.println("\nBST after deleting node with two children:");
        displayTree(root);
        System.out.print("Inorder: ");
        inorder(root);
        // display the final BST
        System.out.println("\n\nFinal BST:");
        displayTree(root);
        System.out.print("Preorder: ");
        preorder(root);
        input.close();
    }
}
