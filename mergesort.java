public class mergesort{

    static void merge(int[] arr,int s,int mid,int e){
        int n1 = mid-s+1;
        int n2 = e-mid;
        int[] left = new int[n1];
        int[] right = new int[n2];
        for(int i=0;i<n1;i++) left[i] = arr[s+i];
        for(int j=0;j<n2;j++) right[j] = arr[mid+1+j];
        int i=0;
        int j=0;
        int k=s;
        while(i<n1 && j<n2){
            if(left[i]<right[j]){
                arr[k++] = left[i++];
            }
            else{
                arr[k++] = right[j++];
            }
        }
        while(i<n1){
            arr[k++] = left[i++];
        }
        while(j<n2){
            arr[k++] = right[j++];
        }

    }

    static void mergesort(int[] arr,int s,int e){
        if(s>=e) return;
        int mid = (s+e)/2;
        mergesort(arr, s, mid);
        mergesort(arr, mid+1, e);
        merge(arr, s, mid, e);
    }
    public static void main(String[] args) {
        int[] arr = {32,67,54,98,90,21};
        mergesort(arr, 0, arr.length-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}