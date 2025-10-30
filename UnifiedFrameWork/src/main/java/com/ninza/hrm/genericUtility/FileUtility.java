package com.ninza.hrm.genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String getDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\env.config.data.properties");
		Properties ps=new Properties();
		ps.load(fis);
		return ps.getProperty(key);
	}
}
