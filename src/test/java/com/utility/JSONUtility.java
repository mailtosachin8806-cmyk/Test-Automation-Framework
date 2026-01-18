package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import com.constants.Env;
import com.google.gson.Gson;
import com.ui.pojo.Config;
import com.ui.pojo.Environments;

public class JSONUtility {
/*why you used json
1. your prference
2. java have it's own properties class. json depends on third party tool like gson maven dependencies
3. if you have multiple env. go with json. In properties we need to creat a file for each environment  

*/
	public static Environments readJSON(Env env)  {
		// TODO Auto-generated method stub
		
		Gson gson = new Gson();
		File jsonFile = new File(System.getProperty("user.dir") + "\\config\\config.json");		 
		FileReader fileReader = null;
		try {
			fileReader = new FileReader(jsonFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		Config config =gson.fromJson(fileReader, Config.class);
		Environments environment = config.getEnvironments().get("QA");
		return environment;
			
		
	}

}
