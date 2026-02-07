package DragDropExample;

import org.openqa.selenium.WebDriver;

import Utilities.Helper;

public class Drag_Drop {
	public static void main(String[] args) {
		
		WebDriver driver =  Helper.startBrowser("Edge");
		driver.get("https://jqueryui.com/droppable");
		
		
	
	}

}
