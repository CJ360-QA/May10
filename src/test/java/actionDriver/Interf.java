package actionDriver;

import org.openqa.selenium.WebElement;

public interface Interf {

	int a=200;
	
	public void test1(WebElement el1, String txt);
	
	public boolean isVisible(WebElement el1);
	public boolean ttlContains(WebElement el1, String txt);
	public static boolean elementContains(WebElement el1, String txt) {
		boolean fl=el1.getText().contains(txt);
		return fl;
	}
	public default String getTxt(WebElement el1) {
		String txt=el1.getText();
		return txt;
	}
}
