package Google_Medium;

import java.util.*;

public class WordSearch {

    public static int[] dx = {1,-1, 0, 0};
    public static int[] dy = {0,0, 1,-1};

    public static boolean searchWord(char board[][],String word){
        for(int i = 0; i<board.length; i++){
            for(int j = 0; j<board[0].length; j++){
                if(board[i][j] == word.charAt(0)  && isNextCharPresent(board, word, i , j, 1)){
                   return true;
                }
            }
        }
        return false;
        
    }

    public static boolean isNextCharPresent(char[][] board, String word, int i , int j, int k){
        char temp = board[i][j]; // works in place of visited and reduce SC : O(L)
        board[i][j] = '#';
        if(k==word.length()){
            return true;
        }
        for(int d = 0; d<4; d++){
            int newX = i + dx[d];
            int newY = j + dy[d];
            if(newX >= 0 && newY>=0 && newX<board.length && newY<board[0].length && board[newX][newY] == word.charAt(k)){
               if(isNextCharPresent(board, word, newX, newY, k+1)){
                return true;
               }
            }
        }   
        board[i][j] = temp;
        return false;
    }
   public static void main(String[] args) {
     char board[][] = {
        {'A', 'B', 'C', 'E'},
        {'S', 'F', 'C', 'S'},
        {'A', 'D', 'E', 'E'}
     };

    String word = "ABCB";
    System.out.print(searchWord(board, word));
   }
}
