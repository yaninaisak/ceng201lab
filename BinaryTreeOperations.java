import java.util.Scanner;
public class BinaryTreeOperations {
    //node class
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            left = null;
            right = null;
        }
    }
    //insert a value into the binary tree
    public static Node insert(Node root, int value){
        //check if the current node is null
        if(root == null){
            return new Node(value);
        }
        //inserting smaller values into the left subtree
        if(value < root.data){
            root.left = insert(root.left, value);
        }
        //inserting greater values into the right subtree
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }
    //finding the hight of the binaty tree
    public static int height(Node root){
        //check if the current node is null
        if(root == null){
            return -1;
        }
        //calculate the hight of the left and right tree
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        //finding the maximum height
        int maxHeight = Math.max(leftHeight, rightHeight);
        //adding 1 to the maximum height
        return maxHeight + 1;
    }
    //interchange all left and right subtrees
    public static void interchange(Node root){
        //check if current node is null
        if(root == null){
            return;
        }
        //swapping the left and right children
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        //interchange the left and right subtree
        interchange(root.left);
        interchange(root.right);
    }
    //implementing the preorder traversal
    // Order: Root -> Left -> Right
    public static void preorder(Node root){
        //check if current is null
        if(root == null){
            return;
        }
        //printing the current node
        System.out.print(root.data + " ");
        //traversing the left and right subtree
        preorder(root.left);
        preorder(root.right);
    }
    //implementing inorder traversal
    //Order: Left -> Root -> Right
    public static void inorder(Node root){
        //check if current is null
        if(root == null){
            return;
        }
        //traversing the left subtree
        inorder(root.left);
        //printing the current node
        System.out.print(root.data + " ");
        //traversing the right subtree
        inorder(root.right);
    }
    //implementing postorder traversal
    // Order: Left -> Right -> Root
    public static void postorder(Node root){
        //check if current is null
        if(root == null){
            return;
        }
        //traversing left and right subtree
        postorder(root.left);
        postorder(root.right);
        //printing current node
        System.out.print(root.data + " ");
    }
    //displaying tree and shape of it
    public static void displayTree(Node root) {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        int h = height(root);
        int size = (int) Math.pow(2, h + 1);
        int width = 4 * (int) Math.pow(2, h);
        Node[] nodes = new Node[size];
        char[][] tree = new char[2 * h + 1][width + 1];
        // fill the tree with spaces
        for (int i = 0; i < tree.length; i++) {
            for (int j = 0; j <= width; j++) {
                tree[i][j] = ' ';
            }
        }
        nodes[1] = root;
        // place the nodes
        for (int i = 1; i < size / 2; i++) {
            if (nodes[i] != null) {
                nodes[2 * i] = nodes[i].left;
                nodes[2 * i + 1] = nodes[i].right;
            }
        }
        // draw the nodes and lines
        for (int level = 0; level <= h; level++) {
            int start = (int) Math.pow(2, level);
            int count = start;
            for (int k = 0; k < count; k++) {
                int i = start + k;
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
        // print the tree
        for (int i = 0; i < tree.length; i++) {
            int last = width;
            while (last >= 0 && tree[i][last] == ' ') {
                last--;
            }
            System.out.println(new String(tree[i], 0, last + 1));
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        //initializing the root
        Node root = null;
        //getting the number of nodes
        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();
        //getting node values
        System.out.println("Enter the node values: ");
        for (int i = 0; i < n; i++){
            int value = input.nextInt();
            root = insert(root, value);
        }
        //displaying the original tree ant the shape of it
        System.out.println("\nOriginal Tree Structure:");
        displayTree(root);
        System.out.print("\n--- Original Tree ---");
        //displaying preorder
        System.out.print("\nPreorder: ");
        preorder(root);
        //displaying inorder
        System.out.print("\nInorder: ");
        inorder(root);
        //displaying postorder
        System.out.print("\nPostorder: ");
        postorder(root);
        //displaying the original tree height
        System.out.println("\nHeight: " + height(root));
        //interchanging left and right subtrees
        interchange(root);
        //displaying the modified tree and shape of it
        System.out.println("\nModified Tree Structure:");
        displayTree(root);
        System.out.print("\n--- Tree After Interchange ---");
        //displaying preorder
        System.out.print("\nPreorder: ");
        preorder(root);
        //displaying inorder
        System.out.print("\nInorder: ");
        inorder(root);
        //displaying postorder
        System.out.print("\nPostorder: ");
        postorder(root);
        //displaying the modified tree height
        System.out.println("\nHeight: " + height(root));
        //closing scanner
        input.close();
    }
}
