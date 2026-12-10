class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        // List<Integer> list=new ArrayList<>();
        // for(int num:nums){
        //     list.add(num);
        // }
        // int n=nums.length;
        // List<Integer> res=new ArrayList<>();
        // for(int i=0;i<n;i++){
        //     if(!list.contains(i+1)){
        //         res.add(i+1);
        //     }
        // }
        // return res;

        Arrays.sort(nums);
        List<Integer> list=new ArrayList<>();
        int j=0;

        for(int i=1;i<=nums.length;i++){
            if(j<nums.length && nums[j]==i){
                while(j<nums.length && nums[j]==i){
                    j++;
                }
            }else{
                list.add(i);
            }
        }
        return list;
    }
}