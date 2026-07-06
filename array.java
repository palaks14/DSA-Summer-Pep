import java.util.*;
public class array{
    public static void main(String args[]){
int sum=0;
int arr[] = {10,20,30,40,50};
for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]+ " ");
    sum+=i;
    System.out.println(sum); 
}}}