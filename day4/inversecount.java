// class Solution {

//     static int count = 0;

//     public static int inversionCount(int[] arr) {

//         count = 0;
//         mergeSort(arr, 0, arr.length - 1);

//         return count;
//     }

//     static void mergeSort(int[] arr, int left, int right) {
        
//         if (left >= right)
//             return;

//         int mid = left + (right - left) / 2;

//         mergeSort(arr, left, mid);
//         mergeSort(arr, mid + 1, right);

//         merge(arr, left, mid, right);
//     }

//     static void merge(int[] arr, int left, int mid, int right) {

//         int[] temp = new int[right - left + 1];

//         int i = left;
//         int j = mid + 1;
//         int k = 0;

//         while (i <= mid && j <= right) {

//             if (arr[i] <= arr[j]) {
//                 temp[k++] = arr[i++];
//             } else {
//                 count += (mid - i + 1);
//                 temp[k++] = arr[j++];
//             }
//         }

//         while (i <= mid) {
//             temp[k++] = arr[i++];
//         }

//         while (j <= right) {
//             temp[k++] = arr[j++];
//         }

//         for (int x = 0; x < temp.length; x++) {
//             arr[left + x] = temp[x];
//         }
//     }
// }