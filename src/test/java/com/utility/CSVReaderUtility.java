package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.ui.pojo.User;

public class CSVReaderUtility {

	public static Iterator<User> readCSVFile(String fileName)  {
		// TODO Auto-generated method stub
		File csvFile = new File(System.getProperty("user.dir")+"//testData//" + fileName);
		FileReader fileReader = null; //declaration before try block
		CSVReader csvReader ;
		String[] line;
		List<User> userList = null;
		User userData;
		try {
			fileReader = new FileReader(csvFile);
			csvReader = new CSVReader(fileReader);
			csvReader.readNext(); //Reading the column name -- Row 1
		//	csvReader.readNext(); //Row 2
		//	csvReader.readNext(); //Row 3
		//	data =csvReader.readNext(); //Row 4 [No row!! or we have reached the end of csv file readNext return you null
			
			userList = new ArrayList<User>();
			while((line = csvReader.readNext())!= null) {
				userData = new User(line[0],line[1]);
				userList.add(userData);
			}			
		for (User userdata : userList) {
			
			System.out.println(userdata);
		}			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} 	
		 catch (CsvValidationException | IOException e) {
			e.printStackTrace();
		}
		
		return userList.iterator();
	}

}
