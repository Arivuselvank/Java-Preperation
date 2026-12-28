package java_preperation;

public class missing {

    public static void main(String[] args) {
		
    	int[]a= {1,2,3,5,6};
    	
    	for (int i = 1; i < 6; i++) {
    		
    		boolean found = false;
    		
    		
    		for (int j = 0; j < a.length; j++) {
				
    			if (i==a[j]) {
    				
					found =true;
					break;
				} 
    		
    			
			}
    		if(!found) {
				
				System.out.println("missing number is :"+i);
				
			}
			
		}
    	
    	
    	
	}
}