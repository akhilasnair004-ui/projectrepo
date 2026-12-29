package controlstmnts;

public class Nestedifblooddontn {

	public static void main(String[] args) {
		int age=12;
		int weight=55;
		if(age>=18)
		{
			if(weight>=50)
			{
				System.out.println("eligible for donation");
			}
			else
			{
				System.out.println("Not eligible for blood donation");
			}
		}
		else
		{
			System.out.println("not eligible :min age is 18");
		}

	}

}
