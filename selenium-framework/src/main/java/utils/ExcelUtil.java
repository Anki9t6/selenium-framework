package utils;

import java.io.InputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    public static Object[][] getLoginData(String sheetName) {

        try {

            InputStream is = ExcelUtil.class
                    .getClassLoader()
                    .getResourceAsStream("SauceDemo_TestCasesv2.0.xlsx");

            if (is == null) {
                throw new RuntimeException("❌ Excel file not found in resources");
            }

            XSSFWorkbook wb = new XSSFWorkbook(is);
            XSSFSheet sheet = wb.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows();

            Object[][] data = new Object[rows - 1][4];

            for (int i = 1; i < rows; i++) {

                data[i - 1][0] = sheet.getRow(i).getCell(0).toString(); // TCID
                data[i - 1][1] = sheet.getRow(i).getCell(1).toString(); // TestCase
                data[i - 1][2] = sheet.getRow(i).getCell(2).toString(); // username
                data[i - 1][3] = sheet.getRow(i).getCell(3).toString(); // password
            }
String TCID = data[0][0].toString();
String testCase = data[0][1].toString();
String username = data[0][2].toString();
String password = data[0][3].toString();
System.out.println("TCID: " + TCID);
System.out.println("TestCase: " + testCase);
System.out.println("Username: " + username);
System.out.println("Password: " + password);
            wb.close();
            return data;

        } catch (Exception e) {
            throw new RuntimeException("Excel read failed: " + e);
        }
    }
    // 🔥 SAFE METHOD
    private static String getCellValue(XSSFRow row, int cellIndex) {

        if (row == null) return "";

        XSSFCell cell = row.getCell(cellIndex);

        if (cell == null) return "";

        return cell.toString().trim();
    }

}