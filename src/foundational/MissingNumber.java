package foundational;

public class MissingNumber {
    static void main(String[] args) {
        int[] arr={5,3,4,1,2};
        int sum=(arr.length+1)*(arr.length+2)/2;
        int sumnow=0;
        for(int i=0;i<arr.length;i++){
            sumnow=sumnow+arr[i];
        }
        System.out.println("The missing number is "+(sum-sumnow));
    }
}
