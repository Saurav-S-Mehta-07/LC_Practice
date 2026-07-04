package Google_Medium;

public class SumRootToLeaf {
    
    public static class TreeNode{
        int val;
        TreeNode left, right;
        TreeNode(int val){
            this.val  = val;
        }
    }


    public static int sumRootToLeaf(TreeNode root){
        if(root==null) return -1;
        return dfs(root, 0);
    }

    private static int dfs(TreeNode root, int num){
        if(root == null) return 0;
        if(root.left == null && root.right==null){
            return num*10 + root.val;
        }
        num = num*10 + root.val;
        int left = dfs(root.left, num);
        int right = dfs(root.right, num);
        return left+right;
    }
    public static void main(String[] args){
       TreeNode root = new TreeNode(1);
       root.left = new TreeNode(2);
       root.left.left = new TreeNode(3);
       root.left.right = new TreeNode(4);
       root.right = new TreeNode(5);

       System.out.println(sumRootToLeaf(root));
    }
}
