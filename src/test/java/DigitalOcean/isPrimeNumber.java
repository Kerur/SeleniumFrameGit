package DigitalOcean;

public class isPrimeNumber {
	
	public static boolean isPrime(int num) {
		if(num<=1) {
			return false;
		}else if(num==2) {
			return true;
		}
		else {
			for(int i=2;i<=num/2;i++) {
				if(num%i==0)
					return false;
				
			}
		}
		
		return true;
	}
	
//	public static boolean isPrime(int n) {
//		  if (n == 0 || n == 1) {
//		   return false;
//		  }
//		  if (n == 2) {
//		   return true;
//		  }
//		  for (int i = 2; i <= n / 2; i++) {
//		   if (n % i == 0) {
//		    return false;
//		   }
//		  }
//
//		  return true;
//		 }
	
	public static void main(String[] args) {
		System.out.println(isPrime(19));
	}

}
