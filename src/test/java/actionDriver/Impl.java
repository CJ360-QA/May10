package actionDriver;

import org.openqa.selenium.WebElement;

public class Impl implements Interf{

	@Override
	public void test1(WebElement el1, String txt) {
				
	}

	@Override
	public boolean isVisible(WebElement el1) {
		if(el1.isDisplayed()) {
			return true;
		}
		return false;
	}

	@Override
	public boolean ttlContains(WebElement el1, String txt) {
		// TODO Auto-generated method stub
		return false;
	}
	public static void main(String[] args) {
		Interf inf=new Impl();
		Interf.elementContains(null, null)
	}

	
	
}
