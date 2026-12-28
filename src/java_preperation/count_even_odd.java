package java_preperation;

public class count_even_odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {10, 15, 20, 25, 30, 35};
		
		int oddCount=0;
		int evencount =0;
		
		for (int i = 0; i < arr.length; i++) {
			
		if (arr[i]%2==0) {
			
		evencount ++;
		
			
		} else {
			
			oddCount ++;

		}
			
		}
		System.out.println("EVENCOUNT:"+evencount);
		System.out.println("ODDCOUNT:"+oddCount);
		
	}

}
