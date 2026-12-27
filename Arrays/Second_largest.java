//Finding second largest element
import java.util.Scanner;
class Second_largest{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        int i,n,max,second;
        second=0;
        System.out.println("Enter n value: ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements : ");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        max=arr[0];
        for( i=0;i<n;i++)
        {
            if(arr[i]>max)
            {
            second=max;
            max=arr[i];
            }
            else if(second<arr[i])
            {
                second=arr[i];
            }
            
        }
        System.out.println("Second largest Element is : "+second);
    }
}