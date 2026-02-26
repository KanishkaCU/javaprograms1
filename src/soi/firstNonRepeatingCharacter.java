package soi;
import java.util.*;

public class firstNonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			int count = 0;
			for(int j=0;j<str.length();j++) {
				char chr = str.charAt(j);
				if(ch == chr) {
					count++;
					
				}
			}
			if (count==1) {
				System.out.print(ch);
				return;//stops 
			}
			
		}
		System.out.print ("no repeating");
				
	}

}
