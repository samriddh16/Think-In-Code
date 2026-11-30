class TreeNode3 {
    int val;
    TreeNode3 left;
    TreeNode3 right;

    TreeNode3(int val) {
        this.val = val;
    }
}

public class T4_SymmetricTree {

    public static void main(String[] args) {

//        TreeNode3 root = new TreeNode3(1);
//
//        root.left = new TreeNode3(2);
//        root.right = new TreeNode3(2);
//
//        root.left.left = new TreeNode3(3);
//        root.left.right = new TreeNode3(4);
//
//        root.right.left = new TreeNode3(4);
//        root.right.right = new TreeNode3(3);
        TreeNode3 root = new TreeNode3(1);

        root.left = new TreeNode3(2);
        root.right = new TreeNode3(2);

        root.left.right = new TreeNode3(3);
        root.right.right = new TreeNode3(3);

        System.out.println(isSymmetric(root));
    }

    public static boolean isSymmetric(TreeNode3 root) {
        if (root == null) return true;
        invertBinaryTree(root.right);
        return isSameTree(root.left,root.right);
    }


    public static void invertBinaryTree(TreeNode3 root) {
        if (root == null) return;
        TreeNode3 temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertBinaryTree(root.left);
        invertBinaryTree(root.right);
    }

    public static boolean isSameTree(TreeNode3 p, TreeNode3 q) {
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;
        if (p.val != q.val) return false;
        if(!isSameTree(p.left, q.left)) return false;
        if(!isSameTree(p.right, q.right)) return false;
        return true;
    }
}
