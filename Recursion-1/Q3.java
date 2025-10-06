class demo{
	static int SumOfOdd(int n){
		if(n==0)
			return 0;

		int digit = n %10;
		if(digit % 2 != 0)
			return digit + SumOfOdd(n/10);
		else
			return SumOfOdd(n/10);

	}
	 public static void main(String [] args){
                System.out.println(SumOfOdd(25234));
        }

}

