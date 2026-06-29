package Microsoft_Medium;

public class generateParentheses {
    public static void generateParenthesis(int n){
        helper(n, 0, 0, new StringBuilder());
    }
    public static void helper(int n, int open, int close, StringBuilder sb){
        if(sb.length() == n*2){
            System.out.print(sb + " ");
            return;
        }
        if(open<n){
            sb.append('(');
            helper(n, open+1, close, sb);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            helper(n, open, close+1, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public static void main(String[] args) {
        int n = 3;
        generateParenthesis(n);
    }
}
