package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name = "LoginData")
    public String [][] getData() throws IOException{
        String path = ".\\testData\\testData.xlsx";
        ExcelUtility xlutil = new ExcelUtility(path);
        int totalrows = xlutil.getRowCount("Sheet1");
        int totalcol = xlutil.getCellCount("Sheet1", 1);

        String loginData[][] = new String[totalrows][totalcol];

        for(int i=1; i<=totalrows; i++){
            for(int j=0; j<totalcol; j++){
                loginData[i-1][j] = xlutil.getCellData("Sheet1", i, j);
            }
        }
        return loginData;
    }
}
