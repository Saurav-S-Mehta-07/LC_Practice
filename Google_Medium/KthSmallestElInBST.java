package Google_Medium;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class KthSmallestElInBST {

    public static class TreeNode{
        int val;
        TreeNode left, right;
        TreeNode(int val){
            this.val = val;
        }
    }


    public static int kthSmallest(TreeNode root, int k){
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, k, list);
        return list.get(k-1);
    }

    public static void inorder(TreeNode root, int k, ArrayList<Integer> list){
        if(root==null) return;
        inorder(root.left, k, list);
        list.add(root.val);
        inorder(root.right, k, list);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right = new TreeNode(5);

        int k = 3;

        System.out.println(kthSmallest(root, k));
    }
}
