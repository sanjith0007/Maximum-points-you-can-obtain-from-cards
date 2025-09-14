import java.util.Scanner;

public class maxPointsYouCanObtainFromCards {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=jk.nextInt();
        
        int arr[]=new int[n];
        System.out.print("Enter the values: ");
        for(int i=0;i<n;i++){
            arr[i]=jk.nextInt();
        }
        System.out.print("Enter the value k: ");
        int k=jk.nextInt();
        int lsum=0;
        int rsum=0;
        int msum=0;
        for(int i=0;i<k;i++){
           
            lsum+=arr[i];
        }
        msum=lsum;
        int rindex=arr.length-1;
        for(int j=k-1;j>=0;j--){
            lsum-=arr[j];
            rsum+=arr[rindex];
           rindex--;
           msum=Math.max(msum,lsum+rsum);
        }
        System.out.println("The max value that obtain is: "+msum);
    }
}
