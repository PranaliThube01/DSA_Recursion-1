/*class demo {
	static int sumOfEven(int n){
		int sum =0;
		while(n>0){
			int digit = n%10;
			if(digit % 2 ==0)
				sum += digit;
			n /=10;

		}
		return sum;
	}

	public static void main(String [] args){
		System.out.println(sumOfEven(25234));
	}
}*/

class demo{
	static int SumofEven(int n){
		if(n==0)
			return 0;
		int digit = n %10;
		if(digit % 2 ==0){
			return digit + SumofEven(n /= 10);
		}else{
			return SumofEven(n /=10);
		}
	}

	public static void main(String [] args){
		System.out.println(SumofEven(25234));
	}
}
 

