import java.util.*;
public class arrays {


    public static int sum(int [] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
        return sum;
    }
    public static void maxmin(int [] arr){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            // max=Math.max(max, arr[i]);
            // min=Math.min(min, arr[i]);
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(max);
         System.out.println(min);

    }

    public static void evenOdd(int [] arr){
        int counteven=0;
        int countodd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                counteven+=1;
            }else{
                countodd+=1;
            }
        }
        System.out.println("even numbers are "+counteven);
        System.out.println("odd numbers are "+countodd);
        

    }
    public static void searchKey(int [] arr,int key){
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("key found at index "+i);
            }
            
        }

        

    }

    public static void reverseArray(int [] arr){
        int left=0, right=arr.length-1;
       while(left<right){
           int temp=arr[left];
           arr[left]=arr[right];
           arr[right]=temp;

            left++;
        right--;
        }
       

    }

    public static void rotatearray(int arr[],int k){
        int n=arr.length;
        int temp=arr[0];
        for(int i=1;i<n;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;
        
    }
    public static void rotatearrayby_k(int arr[],int k){
        int n=arr.length;
        int temp[]=new int[k];

        for(int i=0;i<k;i++){
            temp[i]=arr[n-k+i];
        }

        // shifting 
        for(int i=n-1;i>=k;i--){
            arr[i]=arr[i-k];
        }

        for(int i=0;i<k;i++){
            arr[i]=temp[i];
        }
        
        
    }

    public static void sort(int arr[]) {
        boolean sorted=true;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                sorted=false;
                break;
            }
        }
        if(sorted){
            System.out.println("Array is already sorted");
        }else{
            System.out.println("not sorted");
        }
    }

    public static void rightRotate(int arr[],int k){
        int n = arr.length;
        int temp[]=new int[k];
        for(int i=0;i<k;i++){
            temp[i]=arr[n-k+i];
        }
        // shifting 
        for(int i=n-1;i>=k;i--){
            arr[i]=arr[i-k];
        }
        // pushback temp

        
        for(int i=0;i<k;i++){
            arr[i]=temp[i];
            
        }

        // int temp=arr[n-1];

        // for(int i=n-1;i>0;i--){
        //     arr[i] = arr[i-1];
        // }
        
        // arr[0]=temp;
        
    }

    public static void largest(int arr[]){
        Arrays.sort(arr);
        int max=Integer.MIN_VALUE;
        int small=Integer.MAX_VALUE;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<small){
                small=arr[i];
            }
        }
        System.out.println(max );
    }

    public static int removeDuplicate(int arr[]){
        Arrays.sort(arr);
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[j]!=arr[i]){
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }


    public static void merge(int arr1[], int arr2[]){
        int n=arr1.length;
        int m=arr2.length;
        int left=n-1;
        int right=0;
        while(left>0){
            if(arr1[left]>arr2[right]){
                int temp=arr2[right];
                arr2[right]=arr1[left];
                arr1[left]=temp;
            }
            left--;
            right++;
        }

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i=0;i<n+m;i++){
            if(i<n){
                System.out.print(arr1[i]+" ");
            }
            else{
                System.out.print(arr2[i-n]+" ");
            }
        }
        
    }


    public static void mergeSortedArray(int[] nums1,  int[] nums2) {
       int m=nums1.length;
       int n=nums2.length;
        int left =m-1; int right=n-1;
        int k=n+m-1;
        while(left>=0 && right>=0){
            if(nums1[left]>nums2[right]){
                nums1[k]=nums1[left];
                left--;
           
        }else{
           nums1[k]=nums2[right];
           right--; 
        }
        k--;
         
        }
      
        while(right>=0){
            nums1[k]=nums2[right];
            right--;
            k--;
        }
        for(int i=0;i<n+m-1;i++){
            System.out.print(nums1[i]+" ");
        }
       
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int [] arr={25,30,35,40,12,25,40,28};
        int []nums1={1,3,5,7};
        int []nums2={0,2,4,6,8,9};
       
        // int n=arr.length;
        int k=3;
        // int reversed[]=new int [n];
        // for(int i=0;i<n;i++){
        //     reversed[i]=arr[n-1-i];

        // }
    //    for(int i=0;i<reversed.length;i++){
    //     System.out.print(reversed[i]+" ");
    //    }
        // int key=35;
        // maxmin(arr);
        // evenOdd(arr);
        // reverseArray(arr);
        // printarr(arr);
        
        // searchKey(arr, key);
        // rotatearrayby_k(arr, k);
        // rightRotate(arr,k);
        // removeDuplicate(arr);
        // printarr(arr);
        // sort(arr);
        // largest(arr);
        mergeSortedArray(nums1, nums2);
    }
    
}
