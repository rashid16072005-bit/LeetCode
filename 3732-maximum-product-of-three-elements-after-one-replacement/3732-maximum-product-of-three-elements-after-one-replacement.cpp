class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();
        int negCount = 0;
        long long Max = INT_MIN+1,sMax = INT_MIN+1;
        for(int i=0;i<n;i++){
            if(nums[i]<0) negCount++;
            if(abs(nums[i])>Max){
                sMax = Max;
                Max = abs(nums[i]);
            }
            else if(abs(nums[i])>sMax) sMax = abs(nums[i]);
        }
        long long res = 0;
        // if(negCount&1) return -100000*Max*sMax;
        return 100000*Max*sMax;
    }
};