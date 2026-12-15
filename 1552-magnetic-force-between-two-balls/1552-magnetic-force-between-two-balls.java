class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int l= 1;
        int r = position[n-1]-position[0];
        int ans=0;
        while(l<=r){
            int mid =l+(r-l)/2;
            if(CanPlace(position,m,mid)){
                ans=mid;
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return ans;
    }
    private boolean CanPlace(int[] position,int m,int gap ){
        int count = 1;
        int last=position[0];
        for(int i = 1;i<position.length;i++){
            if(position[i]-last>=gap){
                count++;
                last=position[i];
            }
            if(count>=m){
                return true;
            }
        }
        return false;
    }
}