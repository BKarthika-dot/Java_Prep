import java.util.*;

class MaxEquilibriumSum{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];

        int total=0;

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            total+=arr[i];
        }
        int leftSum=0;

        int maxSum=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            total-=arr[i];

            if(leftSum==total){
                maxSum=Math.max(maxSum,leftSum+=arr[i]);
            }
            leftSum+=arr[i];
        }
        
        System.out.println(maxSum);
        
        sc.close();
    }
}