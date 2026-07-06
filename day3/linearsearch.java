public class linearsearch{

public static void main(String[] args) {
    int target=5;
    int arr[]={1,2,3,4,5,6,7};
    for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
            System.out.println(arr[i]);
            System.out.println("the index:" +i);
        }else{
            System.out.println("num not found");
        }
    }
}
}