package oops;

interface bike
{
	void mileage();
	void engine();	
}
interface workshop
{
	void workshop();
	
}
class honda implements bike,workshop
{
  @Override
  public void mileage() {
	  System.out.println("honda mileage");
  }
  @Override
  public void engine()
  {
	  System.out.println("honda engine");
  }
 @Override
 public void workshop() 
 {
	 
 }
}
public class Interface {

	public static void main(String[] args) {
		honda hero=new honda();
		hero.engine();
		hero.mileage();
		
	}

}
