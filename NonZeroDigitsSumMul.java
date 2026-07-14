public class NonZeroDigitsSumMul {

    public static void main(String[] args) {
        NonZeroDigitsSumMul obj = new NonZeroDigitsSumMul();
        String s = "12345";
        int[][] queries = {{0, 3}, {1, 1}};
        int[] result = obj.sumAndMultiply(s, queries);
        for (int res : result) {
            System.out.println("RES : " + res);
        }
    }

    public int[] sumAndMultiply(String s, int[][] queries) {
        int answer[]= new int[queries.length];
        int index=0; 
        for(int[] q : queries){
            String subString = s.substring(q[0],q[1]);
            System.out.println(subString);
             int nonZeroDigits;
            String nonZeroStr=getNonZeroDigits(subString);
            if(nonZeroStr!=null && !nonZer  oStr.isEmpty()){
                nonZeroDigits = Integer.parseInt(nonZeroStr);
            } else {
                System.out.println(subString);
               nonZeroDigits  = Integer.parseInt(subString);
            }
            answer[index] = getProduct(nonZeroDigits,getSum(nonZeroDigits));
            index++;
        }
        return answer;
    }
    
    int getSum(int nonZeroDigits){
        int sum=0;
        while(nonZeroDigits > 0){
            sum+=nonZeroDigits%10;
            nonZeroDigits/=10;
        }
        return sum;
    }

    String getNonZeroDigits(String subDigits){
        String nonZeroDigits="";
        for (int i=0;i<subDigits.length();i++){
            if(subDigits.charAt(i)!='0')
                nonZeroDigits+=subDigits.charAt(i);
            
        }
        return nonZeroDigits;
    }

    int getProduct(int nonZeroDigits, int sumOfDigits){
        return nonZeroDigits*sumOfDigits;
    }                                                                                       
}
