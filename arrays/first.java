// public class first{
//     public static void main(String[] args) {
//         int[] arr={1,2,3,4,5};
//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }
// public class first{
//     public static void main(String[] args){
//         int arr[]={1,2,3,4,5,6};
//         int left=0;
//         int right=arr.length-1;
//         while(left<=right){
//             int temp=arr[left];
//             arr[left]=arr[right];
//             arr[right]=temp;
//             left++;
//             right--;
//         }

//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }

//     }
// }
// public class first{
//     public static void main(String[] args) {
//         int[] arr={1,2,3,4,5,6,7,8,67,99,55,77,34,44};
//         int max= arr[0];
//         for(int i=1;i<arr.length;i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }

//         }
//         System.out.println(max);
//     }
// }

// public class first{
//     public static void main(String[] args) {
//         int arr[]={33,55,77,1,2,99};
//         int min=arr[0];
//         for(int i=0;i<arr.length;i++){
//             if(min>arr[i]){
//                 min=arr[i];
//             }
//         }
//         System.out.println(min);
//     }
// }
// public class first{
//     public static void main(String[] args) {
//         int arr[]={2,4,5,7,9,1,4,6,10};
//         int l=arr[0];
//         int sl=Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>l){
//                 sl=l;
//                 l=arr[i];
//             }
//             else if(arr[i]>sl && arr[i]>l ){
//                 sl=arr[i];
//             }
//         }
//         System.out.println(sl);
        
//     }
// }

// public class first{
//     public static void main(String[] args) {
//         int arr[]={3,7,8,9,5,4,1,-2};
//         int s=arr[0];
//         int ss=Integer.MAX_VALUE;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]<s){
//                 ss=s;
//                 s=arr[i];
//             }
//             else if(arr[i]>s && arr[i]!=s ){
//                 ss=arr[i];
//             }
//         }
//         System.out.println(ss);
//     }
// }

// public class first{
//     public static void main(String[] args) {
//         int arr[]={1,2,3};
//         int arr2[]={2,3,4};
//         int[] rr=new int[arr.length];
//         for(int i=0;i<arr.length;i++){
//             rr[i]=arr[i]+arr2[i];
//         }
//         for(int i=0;i<rr.length;i++){
//             System.out.println(rr[i]+" ");
//         }
//     }
// }


//      import java.util.HashSet;

// class Solution {
//     public boolean containsDuplicate(int[] nums) {

//         HashSet<Integer> set = new HashSet<>();

//         for(int i = 0; i < nums.length; i++)
//         {
//             if(set.contains(nums[i]))
//             {
//                 return true;
//             }

//             set.add(nums[i]);
//         }

//         return false;
//     }
// }
class Solution {
    public int findKthLargest(int[] nums, int k) {

        int prevMax = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {

            int currMax = Integer.MIN_VALUE;

            for (int num : nums) {
                if (num > currMax && num < prevMax) {
                    currMax = num;
                }
            } 

          prevMax = currMax;
        }
        
        return prevMax;
    }
}