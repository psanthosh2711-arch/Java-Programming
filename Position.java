import java.util.Scanner;
public class Position{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the value of the array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to place:");
        int x=sc.nextInt();
        int first=0;
	      int second=n-1;
	      while(second>=first){
            int mid=(first+second)/2;
            if(arr[mid]==x){
                System.out.println(x+" Already present");
                return;
            }
            else if(arr[mid]>x){
                second=mid-1;
            }
            else{
                first=mid+1;
            }
	      }
        if(second<0){
	          System.out.println("Null , "+arr[0]);
	      }
	      else if(first>=n){
	          System.out.println(arr[n-1]+" , Null");
	      }
	      else{
	          System.out.println(arr[second]+","+arr[first]);
	      }
    }
}        
