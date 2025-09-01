public class QuickSort {
    int partition(int[] arr, int left, int right) {

        int pivot = arr[right];
        int i = left-1;

        for(int j = left; j <= right -1; j++) {
            if(arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[right];
        arr[right] = temp;

        return i+1;
    }

    int[] sort(int[] arr, int left, int right) {

        if(left<right) {
            int pivot = partition(arr,left,right);

            sort(arr,left,pivot-1);
            sort(arr,pivot+1,right);
        }
        return arr;
    }

}
