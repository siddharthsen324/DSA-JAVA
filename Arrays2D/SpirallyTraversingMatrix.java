import java.util.ArrayList;
public class SpirallyTraversingMatrix {
    static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };
        SpirallyTraversingMatrix obj = new SpirallyTraversingMatrix();
        ArrayList<Integer> ans = obj.spirallyTraverse(arr);
        System.out.println(ans);
    }
    public ArrayList<Integer> spirallyTraverse(int[][] arr){
            ArrayList<Integer> ans=new ArrayList<>();
            int m=arr.length,n=arr[0].length;
            int firstRow = 0, lastRow = m-1, firstCol = 0, lastCol = n-1;
            while (firstRow<=lastRow && firstCol<=lastCol){
                for (int j = firstCol; j <=lastCol ; j++)
                    ans.add(arr[firstRow][j]);
                firstRow++;
                if(firstRow>lastRow || firstCol>lastCol) break;
                for (int j = firstRow; j <=lastRow ; j++)
                    ans.add(arr[j][lastCol]);
                lastCol--;
                if(firstRow>lastRow || firstCol>lastCol) break;
                for (int j = lastCol; j >=firstCol ; j--)
                    ans.add(arr[lastRow][j]);
                lastRow--;
                if(firstRow>lastRow || firstCol>lastCol) break;
                for (int j = lastRow; j >=firstRow ; j--)
                    ans.add(arr[j][firstCol]);
                firstCol++;
            }
            return ans;
    }
}
