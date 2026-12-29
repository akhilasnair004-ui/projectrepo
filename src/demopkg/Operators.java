package demopkg;

public class Operators 
{

	public static void main(String[] args) {
		System.out.println("-----Arithmetic operators------");
		int a=40;
	    int b=80;
	    System.out.println("addition="+(a+b));
	    System.out.println("sub="+(a-b));
	    System.out.println("multiply="+(a*b));
	    System.out.println("div="+(a/b));
	    System.out.println("mod="+(a%b));
	    
	    System.out.println("-----Assignment operators------");
	    int c=20;
	    int d=30;
	    System.out.println(c+=d); //c=c+d=50
	    System.out.println(c-=d); //c=c-d=-10
	    System.out.println(c*=d); 
	    System.out.println(c/=d); //quotient
	    System.out.println(c%=d); //remainder
	 
	    System.out.println("-----relational  operators------");  
	    int e=40;
	    int f=60;
	    System.out.println(e>f);
	    System.out.println(e<f);
	    System.out.println(e>=f);
	    System.out.println(e<=f); 
	    System.out.println(e!=f); //not equal
	    System.out.println(e==f); //equal
	    
	    System.out.println("-----logical operators------");
	    String un="Admin";
	    String pass="admin123";
	    System.out.println(un=="Admin" && pass=="admin123"); //and
	    System.out.println(un=="Admin" || pass=="admin12"); //or
	    System.out.println(!(un=="Admin")); //not
	    
	    System.out.println("-----unary operators------");
	    System.out.println(e++); //post increment
	    System.out.println(e);
	    System.out.println(++e); //pre increment
	    System.out.println(f--); //post decrement
	    System.out.println(f);
	    System.out.println(--f); //pre decrement
	    
	    //variablename=condition?exp1:exp2
	    System.out.println("-----ternary operators------");
	    String s=e>f?"e is greater":"f is greater";
	    System.out.println(s);
	}

}
