package model.util;

import java.io.InputStream;
import java.util.Properties;

public class EjbProperties {
	//public static String PROJ_SERVER_FILEUPLOAD_DIR = "proj.server.fileupload.dir";
	
	public static String PROJ_SERVER_BANKEDIMESSAGE_DIR = "proj.server.bankEDIMessage.dir";
	public static String PROJ_SERVER_GGA_OUTBOX_DIR = "proj.server.fileUpload.dir";
	public static String PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR = "proj.server.bankEDIMessageOutbox.dir";
	public static String PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR = "proj.server.PCSMessageOutbox.dir";
	public static String PROJ_SERVER_GGA_FILE_OUTBOX_DIR = "proj.server.gga.file.outbox.dir";
	
	//added on 30.01.2014
	public static String PROJ_SERVER_GATEPASS_DIR = "proj.server.gatePass.dir";

	private static InputStream propsFile = null;
	private static Properties tempProp = new Properties();

	static {
		try {
			// for ear
			String s1 = "../../proj_server.properties";
			propsFile = EjbProperties.class.getResourceAsStream(s1);

			if (propsFile == null)
				tempProp = null;
			else
				tempProp.load(propsFile);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static String getProperty(String propertyKey) {
		String val = null;
		if (tempProp != null)
			val = tempProp.getProperty(propertyKey);
		return val;

	}

}
