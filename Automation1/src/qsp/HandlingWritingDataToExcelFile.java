package qsp;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HandlingWritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
    FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    wb.getSheet("createCustomer").getRow(0).getCell(0).setCellValue("email");
    FileOutputStream fos = new FileOutputStream("./data/testscript.xlsx");
    wb.write(fos);
	}

}
