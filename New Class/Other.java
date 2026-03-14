public class Other{
    int count = 0;

    public int diffsmall(int opp, int [] arr){
        count++;
        int smallest = -1;
        int secondsmall = -1;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int max = -1;
        int maxval = Integer.MIN_VALUE;
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > 0 && arr[i] < min1){
                min2 = min1;
                secondsmall = smallest;
                min1 = arr[i];
                smallest = i;
            } else if(arr[i] > 0 && arr[i] < min2){
                min2 = arr[i];
                secondsmall = i;
            }
            if(arr[i] > maxval){
                maxval = arr[i];
                max = i;
            }
        }
        
        if(opp == 1){
            int smalldata = arr[smallest];
            arr[smallest] = 0;
            return smalldata;
        } else {
            if(count == 3){
                int maxdata = arr[max];
                arr[max] = 0;
                return maxdata;
            } else {
                int secondsmalldata = arr[secondsmall];
                arr[secondsmall] = 0;
                return secondsmalldata;
            }
        }
    }


    public static  void main(String [] args){

        int [] arr = {1,2,3,4};
        Other o = new Other();
        int [] ress = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            if(i%2 == 0){
                ress[i] = o.diffsmall(0, arr);
            }
            else{
                ress[i] = o.diffsmall(1, arr);
            } 
        }

        for(int i = 0; i < ress.length; i++){
            System.out.println(ress[i]);
        }
    }
}