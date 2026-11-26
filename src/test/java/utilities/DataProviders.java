package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // DataProvider 1
    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException
    {
       
        String path = ".\\testData\\OpenCart_LoginTestData.xlsx";

        ExcelUtility xlutil = new ExcelUtility(path);

        int totalrows = xlutil.getRowCount("LoginTestData");
        int totalcols = xlutil.getCellCount("LoginTestData", 1);

        String logindata[][] = new String[totalrows][totalcols];

        for(int i = 1; i <= totalrows; i++)
        {
            for(int j = 0; j < totalcols; j++)
            {
                logindata[i-1][j] =
                        xlutil.getCellData("LoginTestData", i, j);
            }
        }

        return logindata;
    }

    // DataProvider 2

    // DataProvider 3

    // DataProvider 4
}