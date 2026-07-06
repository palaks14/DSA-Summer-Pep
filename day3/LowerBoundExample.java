public class LowerBoundExample {
    
    public static int getLowerBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length; 

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                ans = mid;       
                high = mid - 1;  
            } else {
                low = mid + 1;   
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 8, 8, 10, 15};
        int target = 8;
        
        System.out.println("Lower bound index of " + target + " is: " + getLowerBound(arr, target));
        
    }
}
