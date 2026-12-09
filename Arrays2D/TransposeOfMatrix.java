public class TransposeOfMatrix {
    private static void print(int[][]arr){
        for(int []a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void main(String[] args) {
        int [][]arr={{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,2}};
        print(arr);
        int row=arr.length;
        int col=arr[0].length;
        int[][] ans=new int [col][row];
        for (int i = 0; i <row ; i++) {
            for (int j = 0; j < col; j++) {
                ans[j][i]=arr[i][j];
            }
        }
//        for (int i = 0; i <arr.length ; i++) {
//            for (int j = 0; j <i ; j++) {
//                int temp=arr[i][j];
//                arr[i][j]=arr[j][i];
//                arr[j][i]=temp;
//            }
//        }
        print(ans);
    }
}