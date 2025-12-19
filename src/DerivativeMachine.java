
public class DerivativeMachine {

	public static void main(String[] args) {
		
		
		System.out.println(intRule("10"));
		

	}
	
	public static String intRule(String input) {
		for (int i = 0; i <= 10; i++) {
			if (input.contains(Integer.toString(i))) {
				
				return"0";
				
				
				
			}
			
		
	}
		return "error";


}
	
}