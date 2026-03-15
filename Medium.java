public class Medium {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int l = 0;
        double nums = 0;
        if(nums1.length < nums2.length){
            l = nums2.length;
        }
        else{
            l = nums1.length;
        }
        for(int i = 0; i<l; i++){
            if(i <= nums1.length -1){
                nums += nums1[i];
            }
            if(i <= nums2.length -1){
                nums += nums2[i];
            }
            System.out.println(nums);
        }


        double res = nums/(nums1.length + nums2.length);
        return res;

    }

    public static void main(String[] args) {
        Medium med = new Medium();
        int [] nums1 = {2,2,4,4};
        int [] nums2 = {2,2,2,4,4};
        double res = med.findMedianSortedArrays(nums1, nums2);
        System.out.println(res);
    }
}