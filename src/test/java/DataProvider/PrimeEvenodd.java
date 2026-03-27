package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class PrimeEvenodd {

  
    @Test
     public void prime() throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\chuad\\OneDrive\\ISM Office V6 - Copy\\Desktop\\Selenium//Dataprovider2.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        
        int row = sh.getPhysicalNumberOfRows();
        int colum = sh.getRow(0).getPhysicalNumberOfCells();
        
        Object [][] obj = new Object[row][colum];
        
        for(int i = 0;i<row;i++) {  
          for(int j =0;j<colum;j++) {
            obj[i][j]=sh.getRow(i).getCell(j).toString();
            
            Double num = Double.parseDouble(obj[i][j].toString());  
            
            if(isPrime(num)) {
              System.out.println("Prime num : "+num);
            }
          }  
          
        }
     }
       
       public boolean isPrime(Double num) {
      if(num<=1) return false;
      for(int i = 2;i<=num/2;i++) {
        if(num%i == 0) {
          return false;
        }
      }
      return true;
    }
}