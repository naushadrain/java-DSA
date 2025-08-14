public class SumOfN {

    public static int SumOfN(int n){

        //base class
        if(n == 1){
            return 1;
        }
        int sum1 = SumOfN(n-1);
        int sum2 = n + sum1;
        return sum2;
       
    }

   public static void main(String[] args){
    int n = 10;
    System.out.println(SumOfN(n));

   }
}
