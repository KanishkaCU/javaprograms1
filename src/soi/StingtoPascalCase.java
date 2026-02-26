package soi;
import java.util.*;

public class StingtoPascalCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String var = "";
		
		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			
			
			if(i==0 && ch!=' ') {
				var = var + Character.toUpperCase(ch);
			}
			else if(ch!=' '&&str.charAt(i-1)== ' '){
					var = var + Character.toUpperCase(ch);
			}
			else if(ch!=' ') {
				var=var + Character.toLowerCase(ch);
			}
			
			
		}
		System.out.print(var);

	}

}
