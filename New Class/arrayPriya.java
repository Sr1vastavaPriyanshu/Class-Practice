import java.util.Arrays;

class arrayPriya{
public static void main(String[] args) {
    int arr[]={1,2,3,4,5};
    int it=0;

    int arr1[]=new int[arr.length];
    int num=0;

    for (int i = 0; i < arr.length; i++) {
        
        if (i!=it) {
            num=arr[i]*num;
    }

    }

System.out.println(num);

    for (int  j = 0; j < arr.length; j++) {
        arr1[j]=num-arr[j]+1;
    }

        System.out.println(Arrays.toString(arr1));
}
    
}