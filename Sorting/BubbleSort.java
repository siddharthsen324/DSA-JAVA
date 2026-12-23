public class BubbleSort {
    public static void print(int[]arr){
        for (int ele : arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
        int[]arr={1,2,3,4,5,6};
        print(arr);
//        for (int i = 0; i <arr.length-1; i++) {
//            if(arr[i]<arr[i+1]){
//                System.out.println("element is also sorted");
//                break;
//            }
//            else {
//                for (int k = 0; k < arr.length - 1; k++) {
//                    for (int j = 0; j < arr.length - 1 - i; j++) {
//                        if (arr[j] > arr[j + 1]) {
//                            int temp = arr[j];
//                            arr[j] = arr[j + 1];
//                            arr[j + 1] = temp;
//                        }
//                    }
//                }
//            }
//            print(arr);
//        }

        // thoda optimise version
        for (int i = 0; i < arr.length - 1; i++) {
            boolean isSorted=true;

            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSorted=false;
                }
            }
            if (isSorted==true) {
                System.out.println("the element are already sorted");
                break;
            }
        }
        print(arr);
    }
}

