package controlstmnts;

public class Stringmethods {

	public static void main(String[] args) {
		String s="Hello";
		String st="Hello welcome to luminar";
		String s1="Welcome";
		String s2="hello";
		
		//concat-to combine
		System.out.println(s.concat(s1));
		System.out.println(1+3+s+7+0); //1+3=4+hello+7+0=4Hello70
				
         //contains
		System.out.println(s2.contains("hello"));
		System.out.println(s.contains("hello"));
		
		//equals and equalsignorecase
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//toUppercase and toLowercase
		System.out.println(st.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//startswith & endswith
		System.out.println(st.startsWith("Hello"));
		System.out.println(st.endsWith("luminar"));
		
		//trim
		System.out.println(st.trim());
		
		//substring
		System.out.println(st.substring(2,8));
		
		//charAt
		System.out.println(s.charAt(2));
		
		//length
		System.out.println(st.length());
		
		//replace
		System.out.println(st.replace("Hello", "Hi"));
		
		//split
		 String [] sr=st.split(" ");
		 for(String data:sr)
		 {
			 System.out.println(data);
		 }
		 
		 //tocharArray
		 char c[]=s.toCharArray();
		 for(char cd:c)
		 {
			 System.out.println(cd);
		 }
		
	}

}
