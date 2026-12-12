class Solution {
    public int minEatingSpeed(int[] piles, int h ) {
        int n=piles.length;
        int low=1;
       
        int max=0;
        for(int i=0;i<n;i++){
            if(piles[i]>max){
                max=piles[i];
            }
        }

        int high=max;
        int result=-1;
        while(low<=high){
            int mid=(low+high)/2;
            long requiredHours =fun(piles, mid);
            
            if(requiredHours >h ){//no
               low=mid+1;

            } 
            else{
                result=mid;
                high=mid-1;
            }
        }
        return result;

        
    }

    public static long fun(int piles[], int mid){
        long totalHours=0;
        int n=piles.length;
        for(int i=0;i<n;i++){
            totalHours = totalHours +piles[i]/mid;
            if(piles[i]% mid!=0){
                totalHours++;
            }
            
        }
        return totalHours;
    }
}