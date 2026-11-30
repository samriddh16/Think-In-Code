class TreeNode2 {
    int val;
    TreeNode2 left;
    TreeNode2 right;

    TreeNode2(int val) {
        this.val = val;
    }
}

public class T3_SameTree {
    public static void main(String[] args) {
        // Tree 1
        TreeNode2 p = new TreeNode2(1);
        p.left = new TreeNode2(2);
        p.right = new TreeNode2(3);

        // Tree 2 (same as Tree 1)
        TreeNode2 q = new TreeNode2(1);
        q.left = new TreeNode2(2);
        q.right = new TreeNode2(4);

        System.out.println(isSameTree(p, q));  // should print true
    }

    public static boolean isSameTree(TreeNode2 p, TreeNode2 q){
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;
        if (p.val != q.val) return false;
        if(!isSameTree(p.left, q.left)) return false;
        if(!isSameTree(p.right, q.right)) return false;
        return true;
    }
}