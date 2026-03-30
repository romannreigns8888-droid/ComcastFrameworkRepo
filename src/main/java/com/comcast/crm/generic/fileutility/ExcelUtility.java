package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

    // Read data from Excel
    public String getDataFromExcel(String sheetName, int rowNum, int cellNum)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("./data/TestScript.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        String data = wb.getSheet(sheetName)
                        .getRow(rowNum)
                        .getCell(cellNum)
                        .getStringCellValue(); 

        wb.close();
        return data;
    }

    // Get row count
    public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("./data/TestScript.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        int rowCount = wb.getSheet(sheetName).getLastRowNum() + 1;

        wb.close();
        return rowCount;
    }

    // Write data into Excel
            public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("./data/TestScript.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
        
        FileOutputStream fos = new FileOutputStream("./data/TestScript.xlsx");
        wb.write(fos);
        wb.close();
    }
}

  
