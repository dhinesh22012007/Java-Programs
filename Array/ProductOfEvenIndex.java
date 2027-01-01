public class ProductOfEvenIndex {
    public static void main(String[] args) {

        int[] arr={1,2,3,4,5,};

        int product=1;
        for(int i=0; i<arr.length;i+=2){
            product=product*arr[i];
        }
        
        System.out.println("Product of Even Index Posision is: "+product);
    }
}
