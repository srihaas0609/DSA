class Solution {
    public double minimumAverage(int[] nums) {
        ArrayList<Integer> l = new ArrayList<>();
        double[] arr = new double[nums.length/2];
        for(int i=0;i<nums.length;i++)
        {
            l.add(nums[i]);
        }
        int j=0;
        while(true)
        {
            int max = Collections.max(l);
            int min = Collections.min(l);
            arr[j]=(max+min)/2.0;
            j++;
            l.remove(Integer.valueOf(max));
            l.remove(Integer.valueOf(min));
            if(l.size()==0)
            {
                break;
            }
        }
        double min=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(min>arr[i])
            {
                min=arr[i];
            }
        }
        return min;
    }
}