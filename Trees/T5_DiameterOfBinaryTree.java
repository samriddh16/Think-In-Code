class TreeNode4 {
    int val;
    TreeNode4 left;
    TreeNode4 right;

    TreeNode4(int data){
        this.val = data;
    }
}

public class T5_DiameterOfBinaryTree {
    public static void main(String[] args) {

        // Level 0: Root
        TreeNode4 root = new TreeNode4(1);

        // Level 1: Left and Right branches
        root.left = new TreeNode4(2);
        root.right = new TreeNode4(3);

        // Level 2: Left subtree (children of 2)
        root.left.left = new TreeNode4(4);
        root.left.right = new TreeNode4(5);

        // Level 2: Right subtree (children of 3)
        root.right.left = new TreeNode4(6);
        root.right.right = new TreeNode4(7);
    }

    private static int levels(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(levels(root.left), levels(root.right));
    }

    private static int diameter(TreeNode root) {
        if (root == null) return 0;
        int left = diameter(root.left);
        int right = diameter(root.right);
        int myDia = levels(root.left) + levels(root.right);
        return Math.max(Math.max(left, right), myDia);
    }
}
