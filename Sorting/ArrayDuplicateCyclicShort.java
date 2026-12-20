import java.util.ArrayList;

public class ArrayDuplicateCyclicShort {
    static void main(String[] args) {
        ArrayList<Integer> ans=new ArrayList<>();
        int[]arr={2,3,1,2,3};
        //[4,3,2,7,8,2,3,1]
        int i=0;
        int n=arr.length;
        while (i<n){
            int rightIdx=arr[i]-1;
            if(arr[i]==i+1 || arr[rightIdx]==arr[i]) i++;
            else swap(arr,i,rightIdx);
        }
        for (i=0;i<n;i++){
            if(arr[i]!=i+1) ans.add(arr[i]);
        }
        System.out.println(ans);
    }
    public static void swap(int[]arr,int i,int rightIdx){
        int temp=arr[i];
        arr[i]=arr[rightIdx];
        arr[rightIdx]=temp;
    }
}
