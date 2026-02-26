package soi;
import java.util.*;
public class vowelrepeat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner (System.in);
	    String str = sc.nextLine();
	    
	    String var = "";
	    
	    for(int i = 0; i<str.length(); i++) {
	    	char ch = str.charAt(i);
	    	var = var + ch;
	    	if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch== 'u' ||
	    			ch== 'A' || ch == 'E' ||  ch== 'I' || ch== 'O' || ch=='U') {
	    		var = var +ch;
	    	}}
	    	System.out.print(var);
	    
	   
		
	}

}
