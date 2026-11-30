class TreeNode1{
    int val;
    TreeNode1 left;
    TreeNode1 right;
    TreeNode1(int data){
        this.val = data;
    }
}

public class T2_InvertBinaryTree {
    public static void main(String[] args) {
        // Level 0: Root
        TreeNode1 root = new TreeNode1(1);

        // Level 1: Left and Right branches
        root.left = new TreeNode1(2);
        root.right = new TreeNode1(3);

        // Level 2: Left subtree (children of 2)
        root.left.left = new TreeNode1(4);
        root.left.right = new TreeNode1(5);

        // Level 2: Right subtree (children of 3)
        root.right.left = new TreeNode1(6);
        root.right.right = new TreeNode1(7);

        preorderTraversal(root);
        System.out.println();
        invertBinaryTree(root);
        preorderTraversal(root);
    }

    private static void preorderTraversal(TreeNode1 root) {
        if (root == null) return;
        System.out.print(root.val+" ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    public static void invertBinaryTree(TreeNode1 root) {
        if (root == null) return;
        TreeNode1 temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertBinaryTree(root.left);
        invertBinaryTree(root.right);
    }
}
