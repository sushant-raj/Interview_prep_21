package string_ques;

public class RevDemo1 {

	public static void main(String[] args) {
//		String s = "Testing Automation";
//		// output =  gnitseT noitamotuA
//		
//		String[] word = s.split(" ");
//		StringBuilder sb = new StringBuilder();
//		for(String words : word) {
//			sb.append(new StringBuilder(words).reverse()).append(" ");
//		}
//		
//		System.out.println(sb.toString());
		
		String s = "Testing Automation";
		String[] word = s.split(" ");
		
		StringBuilder sb = new StringBuilder();
		for(String words : word) {
			for(int i=words.length()-1; i>=0; i--) {
				sb.append(words.charAt(i));
			}
			sb.append(" ");
		}
		System.out.println(sb.toString());
		
	}

}


