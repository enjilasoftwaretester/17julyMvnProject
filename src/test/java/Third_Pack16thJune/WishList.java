package Third_Pack16thJune;

import org.testng.annotations.Test;

public class WishList {
  @Test
  public void ProductList() 
  {
	  System.out.println("The List of Product display in wishlist screen");
  }
  
  @Test
  public void MultipleProduct() 
  {
	  System.out.println("The same product is not allowed to be added in wishlist multiple times");
  }
}
