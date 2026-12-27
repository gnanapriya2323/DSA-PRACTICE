// Finding longest element in an array
import java.util.Scanner;
class Longest_element{
    public static void main(String args[])
    {
        int max,i,n;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter n value : ");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the array values: ");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        max=arr[0];
        for(i=0;i<n;i++)
        {
            if(max<arr[i])
            {
                max=arr[i];
            }
        }
        System.out.println("Max is : " +max);
    }
}