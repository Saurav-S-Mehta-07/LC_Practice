package Google_Medium;

public  class rotateImg {

    public static void printArr(int [][] arr){
        for(int row[] : arr){
            for(int n : row){
                System.out.print(n + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void rotate(int[][] arr){
        printArr(arr);

        int n = arr.length;

        //transpose
        for(int i = 0; i<n; i++){
            for(int j = i; j<n; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }


        //swaping
        for(int i = 0; i<n ; i++){
            int left = 0, right = n-1;
            while(left<right){
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;
                left++;
                right--;
            }
        }
        
        printArr(arr);
    }
    public static void main(String[] args) {
        int arr[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        rotate(arr);
    }
}
