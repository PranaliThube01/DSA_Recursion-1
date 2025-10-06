class demo{
/*
	static int countFact(int n){
int count =0;
for(int i=1;i<=n/i;i++){
		if(i%2 ==0){
			if(i == n/i)
				count ++;
			else
				count += 2;
		
		}
	}
	return count; 
	}


/
	static int countFact(int n){
	int count =0 , i =1;
	while(i<=n/i){
		if(i%2 == 0){
			if( i == n/i)
				count ++;
			else
				count += 2;
		}
		i++;
	}
	return count;
	}*/

	static int countFact(int n, int i){
	if(i>n)
		return 0;
          if( n % i==0)
		 return 1+countFact(n , i+1);
	  else 
		  return countFact(n , i+1);
	}

		public static void main(String [] args){
		System.out.println(countFact(100 ,1));
	}
}


