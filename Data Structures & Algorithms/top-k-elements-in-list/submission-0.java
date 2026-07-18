class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        int result[] = new int[k];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: hm.entrySet()){
            pq.offer(new int[]{entry.getValue(),entry.getKey()});

            if(pq.size()>k){
                pq.poll();
            }
        }

        for(int i=0;i<k;i++){
            result[i] = pq.poll()[1];
        }    

        return result;
    }
}