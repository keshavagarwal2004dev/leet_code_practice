class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Arrays.sort(nums);//o(nlogn)

        // for(int i = 0;i < nums.length-1;i++){//O(n)

        //     if(nums[i] == nums[i+1]){
        //         return true;
        //     }

        // }

        // return false;//O(nlogn + n )

        // lets try ysing the Hash set

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0 ;i < nums.length;i++){
        if(!set.add(nums[i]))//O(n)
           return true;
        }

        return false;
        
    }
}