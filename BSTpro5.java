class solution{
  public void sortzeroonetwo(int[] nums){
    int zero=0;
    int one=0;
    int two=0;
    for(int num:nums){
      if(num==0){
        zero++;
      }
      else if(num==1){
        one++;
      }
      else{
        two++;
      }
      int ind=0;
      while(zero>0){
        nums[ind]=0;
        zero--;
        ind++;
      while(one>0){
        nums[ind]=1;
        one--;
        ind++;
      }
  }
}
# Dutch national flag
  Class solution{
     public void sortzeroonetwo(int[] nums){
       int low = 0;
       int mid = 0;
       int high = nums.length-1;
       while(mid<=high){
         if(nums[mid]==0){
           swap(nums,low,mid);
           low++;
           mid++;
          }
         else if(nums[mid]==1){
           mid++;
         }
         else{
           high--;
         }
       }
     }
  private void swap(int[] nums,int i,int j){
    int temp = nums[i];
    nums[i]=nums[j];
    nums[j]=temp;
  }
}
           
    
