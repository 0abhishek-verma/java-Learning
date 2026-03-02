public class Selection {
    public static void main(String[] args) {
        int nums[]={6,5,2,8,3,7};
        int size = nums.length;
        int temp=0;
        int maxIndex=-1;

        System.out.println("Original array: ");
        for(int n:nums){
            System.out.print(n+" ");
        }

        for(int i=0;i<size-1;i++){
            maxIndex=i;
            for(int j=i+1;j<size;j++){
                if(nums[maxIndex]<nums[j]){
                    maxIndex=j;
                }
            }
            temp=nums[maxIndex];
            nums[maxIndex]=nums[i];
            nums[i]=temp;
        }
        System.out.println("\nSorted array: ");
        for(int n:nums){
            System.out.print(n+" ");
        }
    }
}
