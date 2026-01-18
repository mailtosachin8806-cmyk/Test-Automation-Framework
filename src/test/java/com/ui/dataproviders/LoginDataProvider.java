package com.ui.dataproviders;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.ui.pojo.TestData;
import com.ui.pojo.User;
import com.utility.CSVReaderUtility;
import com.utility.ExcelReaderUtility;

public class LoginDataProvider {

	@DataProvider(name="LoginTestDataProvider")
	public Iterator<Object[]> loginDataPrvider() throws FileNotFoundException {
	Gson gson =  new Gson();
	File testDataFile = new File(System.getProperty("user.dir") + "\\testData\\logindata.json"); 
	FileReader fileReader = new FileReader(testDataFile);
	TestData data =	gson.fromJson(fileReader, TestData.class); //Deserialization
	
	List<Object[]> dataReturn = new ArrayList<Object[]>();
	for (User user:data.getData()) {
		dataReturn.add(new Object[] {user});
	}
		return dataReturn.iterator();

	}
	
	
	@DataProvider(name="LoginTestCSVDataProvider")
	public Iterator<User> loginCSVDataProvider() {
		return CSVReaderUtility.readCSVFile("loginData.csv");
	}
	
	@DataProvider(name="LoginTestExcelDataProvider")
	public Iterator<User> loginExcelDataProvider() throws InvalidFormatException, IOException {
		return ExcelReaderUtility.readExcelFile("LoginData.xlsx");
	}
}