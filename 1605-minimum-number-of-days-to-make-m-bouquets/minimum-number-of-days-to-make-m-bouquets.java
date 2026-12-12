class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n =bloomDay.length;
        // find the min and max value
        int x=0;
        int y=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(bloomDay[i]>x){
                x=bloomDay[i];
            }
            if(bloomDay[i]<y){
                y=bloomDay[i];
            }
        }
        int low=y;
        int high=x;
        if((long) m*k>bloomDay.length){
            return -1;
        }


        while(low<=high){
        int mid=(low+high)/2;


        int count=0;
        int bouquets=0;

        // for(int i =0;i<bloomDay.length;i++){
        //     if(bloomDay[i]<=mid){
        //         count++;

        //     }
        //     else{
        //         count=0;
        //     }
        //     if(count== k){
        //         bouquets++;
        //         count=0;
        //     }
        // }
        long requiredbouquet= fun(bloomDay,mid,n,k);

        if(requiredbouquet>=m){
            high=mid-1;
        }
        else{
            low=mid+1;
        }


    }
    return low;

        
    }

    public static long fun(int bloomDay[], int mid, int n, int k){
        int count=0;
        int bouquets=0;

        for(int i =0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                count++;

            }
            else{
                count=0;
            }
            if(count== k){
                bouquets++;
                count=0;
            }
        }
        return bouquets;
    }
}