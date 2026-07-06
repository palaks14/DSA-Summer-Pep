// public class first {
//     public int[] relativeSortArray(int[] arr1, int[] arr2) {

//         int[] freq = new int[1001];

//         for (int num : arr1) {
//             freq[num]++;
//         }

//         int index = 0;

//         for (int num : arr2) {
//             while (freq[num] > 0) {
//                 arr1[index++] = num;
//                 freq[num]--;
//             }
//         }

//         for (int i = 0; i < freq.length; i++) {
//             while (freq[i] > 0) {
//                 arr1[index++] = i;
// //                 freq[i]--;
//             }
//         }

//         return arr1;
    // }
// }
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] arr1 = {2,3,1,3,2,4,6,7,9,2,19};
        int[] arr2 = {2,1,4,3,9,6};

        System.out.println(Arrays.toString(obj.relativeSortArray(arr1, arr2)));
    }
}

// class Solution {

//     public int[] relativeSortArray(int[] arr1, int[] arr2) {

//         int[] freq = new int[1001];

//         for (int num : arr1) {
//             freq[num]++;
//         }

//         int index = 0;

//         for (int num : arr2) {
//             while (freq[num] > 0) {
//                 arr1[index++] = num;
//                 freq[num]--;
//             }
//         }

//         for (int i = 0; i < freq.length; i++) {
//             while (freq[i] > 0) {
//                 arr1[index++] = i;
//                 freq[i]--;
//             }
//         }

//         return arr1;
//     }
// }