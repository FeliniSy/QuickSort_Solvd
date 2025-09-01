import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class QuickSortTest {

    @Test
    public void quickSort() {
        QuickSort qs = new QuickSort();
        int[] arr = {10,2,5,9,7,5,4,8};
        int[] arr1 = {2,4,5,5,7,8,9,10};
        assertArrayEquals(arr1,qs.sort(arr,0,arr1.length-1));
    }


}
