//checking whether a array is sorted or not
import java.util.Scanner;
 

class Sorted_check {
     static boolean sorted(int[] nums,int n)
{
for(int i=0;i<n-1;i++)
        {
            if(nums[i]>nums[i+1])
                return false;
        }
        return true;
}
    public static void main(String[] args)
    {   
        Scanner sc =new Scanner(System.in);
        int n,i;
        System.out.println("enter n value:");
        n=sc.nextInt();
        int[] nums=new int[n];
        System.out.println("Enter array elements:");
        for(i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
       
        System.out.println(sorted(nums,n));

    }
}