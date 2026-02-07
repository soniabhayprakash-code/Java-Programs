public class quicksorting{

    static void printarray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    static void swap(int[] arr,int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static int partition(int[] arr,int start,int end){
        int pivot = arr[start];
        int count = 0;
        for(int i=start+1;i<=end;i++){
            if(arr[i] <= pivot) count++;
        }
        int pivotindex = start + count;
        swap(arr, start, pivotindex);
        int i = start, j = end;
        while(i<pivot && j>pivot){
            while(arr[i] <= pivot) i++;
            while(arr[j] > pivot) j--;
            if(i < pivotindex && j > pivotindex){
                swap(arr,i, j);
                i++;
                j--;
            }
        }
        return pivotindex;
    }

    static void quicksorting(int[] arr,int start,int end){
        if(start >= end) return;
        int pi = partition(arr,start,end);
        quicksorting(arr, start, pi-1);
        quicksorting(arr, pi+1, end);
    }
    public static void main(String[] args) {
        int[] arr = {56,78,34,65,97,12};  //this code is not working properly.
        System.out.println("Array:");
        printarray(arr);
        System.out.println("\nArray after sorting:");
        quicksorting(arr,0,arr.length-1);
        printarray(arr);
    }
}