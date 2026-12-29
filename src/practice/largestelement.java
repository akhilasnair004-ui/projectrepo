package practice;

public class largestelement 
{

	public static void main(String[] args) {
		//8.find largest element in an array
		int[]a= {10,20,7,98,209,45};
int l=a[0];
for(int i=1;i<a.length;i++)
{
	if(a[i]>l)
	{
		l=a[i];
	}
}
System.out.println("largest element="+l);	

}
}