class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m=operations.length;
        int n=nums.length;
        // List<Integer> list=new ArrayList<>();
        // for(int i=0;i<n;i++){
        //     list.add(nums[i]);
        // }
        // for(int i=0;i<m;i++){
        //     int idx=list.indexOf(operations[i][0]);
        //     list.set(idx,operations[i][1]);
        // }
        // for(int i=0;i<n;i++){
        //     nums[i]=list.get(i);
        // }
        // return nums;

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int old=op[0];
            int newV=op[1];
            int idx=map.get(old);
            nums[idx]=newV;
            map.remove(old);
            map.put(newV,idx);
        }
        return nums;
    }
}