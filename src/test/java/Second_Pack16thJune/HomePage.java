package Second_Pack16thJune;

import org.testng.annotations.Test;

public class HomePage {
  @Test
  public void Search_Product()
  {
	  System.out.println("The search bar allow alpha numeric for product search");
  }
  
  @Test
  public void Menue_Option()
  {
	  System.out.println("The menue dropdown display all required products");
  }
  
  @Test
  public void Produc_Tab()
  {
	  System.out.println("On clicking product tab , the image gets display for product");
  }
  
  @Test
  public void Customer_Review()
  {
	  System.out.println("The product reviews are displayed under each product");
  }
  
}
