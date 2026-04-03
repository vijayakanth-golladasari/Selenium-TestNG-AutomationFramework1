package utilities;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MultiDataProvider {

	@DataProvider(name = "excelData")
    public Object[][] getExcelData() {      
        String sheetName = "Sheet1";
        return ReadingDataFromExcel.readExcel(sheetName);
    }

    // First DataProvider: user credentials
    @DataProvider(name = "userData")
    public Object[][] userDataProvider() {
        return new Object[][] {
            {"alice@example.com", "password123"},
            {"bob@example.com", "securePass"}
        };
    }

    // Second DataProvider: city names
    @DataProvider(name = "cityData")
    public Object[][] cityDataProvider() {
        return new Object[][] {
            {"Hyderabad", "Hyd"},
            {"Delhi", "Del"},
            {"Mumbai", "Bom"}
        };
    }

    // Third DataProvider: numeric values
    @DataProvider(name = "numbers")
    public Object[][] numberDataProvider() {
        return new Object[][] {
            {10, 20},
            {5, 15},
            {100, 200}
        };
    }

    // Test using userData
    @Test(dataProvider = "userData")
    public void testLogin(String username, String password) {
        System.out.println("Testing login with: " + username + " / " + password);
    }

    // Test using cityData
    @Test(dataProvider = "cityData")
    public void testCityMapping(String city, String shortName) {
        System.out.println("City: " + city + " | Short: " + shortName);
    }

    // Test using numbers
    @Test(dataProvider = "numbers")
    public void testAddition(int a, int b) {
        int sum = a + b;
        System.out.println("Sum of " + a + " and " + b + " = " + sum);
    }
}