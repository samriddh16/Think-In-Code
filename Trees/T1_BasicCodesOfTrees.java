import java.util.*;

class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int data){
        this.val = data;
    }
}

public class T1_BasicCodesOfTrees {
    public static void main(String[] args) {
        // level a (root)
        TreeNode a = new TreeNode(1);

        // level b, c
        TreeNode b = new TreeNode(41);
        TreeNode c = new TreeNode(3);
        a.left = b;
        a.right = c;

        // level d, e
        TreeNode d = new TreeNode(2);
        TreeNode e = new TreeNode(6);
        b.left = d;
        b.right = e;

        // level f, g
        TreeNode f = new TreeNode(5);
        TreeNode g = new TreeNode(10);
        c.right = f;
        c.left = g;

        // level h
        TreeNode h = new TreeNode(20);
        e.right = h;

        // now you can call your functions:
//        System.out.println("Sum = " + sum(a));
//        System.out.println("Product = " + product(a));
//        System.out.println("Non-zero product = " + productNonZero(a));
//        System.out.println("Size = " + size(a));
//        System.out.println("Levels = " + levels(a));
//        System.out.println("Height = " + height(a));
//        System.out.println("Max = " + max(a));
//        System.out.println("Min = " + min(a));
//        preorderTraversal(a);
//        System.out.println();
//        iterativePreorderTraversal(a);
//        System.out.println();
//        reversePreorderTraversal(a);
//        System.out.println();
//        inorderTraversal(a);
//        System.out.println();
//        iterativeInorderTraversal(a);
//        System.out.println();
//        reverseInorderTraversal(a);
//        System.out.println();
        postorderTraversal(a);
        System.out.println();
        iterativePostorderTraversal(a);
        System.out.println();
//        reversePostorderTraversal(a);
//        System.out.println();
//        levelOrderTraversal(a);
//        System.out.println();
//        reverseLevelOrderTraversal(a);
    }

    private static int sum(TreeNode root) {
        if (root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }

    private static int product(TreeNode root) {
        if (root == null) return 1;
        return root.val * product(root.left) * product(root.right);
    }

    private static int productNonZero(TreeNode root) {
        if (root == null) return 1;

        int left = productNonZero(root.left);
        int right = productNonZero(root.right);

        if (root.val == 0) {
            return left * right;
        }

        return root.val * left * right;
    }

    private static int size(TreeNode root) {
        if (root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    private static int levels(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(levels(root.left), levels(root.right));
    }

    public static int height(TreeNode root) {
        if (root == null) return 0;
        return levels(root)-1;
    }

    private static int max(TreeNode root) {
        if (root == null) return Integer.MIN_VALUE;
        int a = root.val;
        int b = max(root.left);
        int c = max(root.right);
        return Math.max(a, Math.max(b, c));
    }

    private static int min(TreeNode root) {
        if (root == null) return Integer.MAX_VALUE;
        int a = root.val;
        int b = min(root.left);
        int c = min(root.right);
        return Math.min(a, Math.min(b, c));
    }

    private static void preorderTraversal(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val+" ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    private static void reversePreorderTraversal(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val+" ");
        reversePreorderTraversal(root.right);
        reversePreorderTraversal(root.left);
    }

    private static void iterativePreorderTraversal(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode node = st.pop();
            System.out.print(node.val+" ");
            if(node.right != null) st.push(node.right);
            if(node.left != null) st.push(node.left);
        }
    }
    private static void inorderTraversal(TreeNode root) {
        if (root == null) return;
        inorderTraversal(root.left);
        System.out.print(root.val+" ");
        inorderTraversal(root.right);
    }

    private static void reverseInorderTraversal(TreeNode root) {
        if (root == null) return;
        reverseInorderTraversal(root.right);
        System.out.print(root.val+" ");
        reverseInorderTraversal(root.left);
    }

    private static void iterativeInorderTraversal(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        TreeNode temp = root;
        while(true){
            if(temp!=null){
                st.push(temp);
                temp=temp.left;
            }else{
                // Here we have this condition, as temp will be null if we are in else block and if stack is
                // also null then no element is left.
                if(st.isEmpty()) break;
                temp=st.pop();
                System.out.print(temp.val+" ");
                temp=temp.right;
            }
        }
    }

    private static void postorderTraversal(TreeNode root) {
        if (root == null) return;
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.val+" ");
    }

    private static void reversePostorderTraversal(TreeNode root) {
        if (root == null) return;
        reversePostorderTraversal(root.right);
        reversePostorderTraversal(root.left);
        System.out.print(root.val+" ");
    }

    public static void iterativePostorderTraversal(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode node = st.pop();
            list.add(node.val);
            if(node.left != null) st.push(node.left);
            if(node.right != null) st.push(node.right);
        }
        Collections.reverse(list);
        for(int i : list) System.out.print(i+" ");
    }

    private static void levelOrderTraversal(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.remove();
            System.out.print(node.val+" ");
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
    }

    private static void reverseLevelOrderTraversal(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.remove();
            System.out.print(node.val+" ");
            if (node.right != null) queue.add(node.right);
            if (node.left != null) queue.add(node.left);
        }
    }
}
