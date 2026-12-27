class Delete{


public static void main(String args[])
{
    int[] arr=new int[5];
    int pos=2;
        arr=new int[]{8,7,5,9,90};
    for(int i=0;i<arr.length;i++)
    {
        System.out.println(arr[i]+" ");
    }
    for(int i=pos;i<arr.length;i++)
    {
        arr[i]=arr[i+1];
    }
    
     for(int i=0;i<arr.length-1;i++)
    {
        System.out.println(arr[i]+" ");
    }

}
}