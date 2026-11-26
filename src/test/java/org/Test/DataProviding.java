package org.Test;

import org.testng.annotations.DataProvider;

public class DataProviding {

	@DataProvider(name="data")
	public Object[][] data(){
		return new Object[][] {
			{"laptop"},{"earphone"},{"toys"},{"mobile"}
		};
	}
	
}
