package controller.util;

import java.io.InputStream;
import java.util.Properties;

public class ClientProperties {

	public static String PROJ_CLIENT_EJBLOOKUP_MODE 							= "proj.client.ejblookup.mode";
	public static String PROJ_CLIENT_EJBLOOKUP_NAME 							= "proj.client.ejblookup.name";
	public static String PROJ_CLIENT_EPIS_VOC_URL    							= "proj.client.epis_voc.URL";	
	
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_MANDATORY    		= "proj.client.epis_voc.validateMessage.Mandatory";
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_NUMERIC			= "proj.client.epis_voc.validateMessage.Numeric";
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_DATE				= "proj.client.epis_voc.validateMessage.Date";
	
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_SHOULDBE			= "proj.client.epis_voc.validateMessage.ShouldBe";
	
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_UNIQUE			= "proj.client.epis_voc.validateMessage.Unique";
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ATLEASTONERECORD	= "proj.client.epis_voc.validateMessage.AtleastOneRecord";
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ONLYONE			= "proj.client.epis_voc.validateMessage.OnlyOne";
		
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ADD_SUCCESSMSG	= "proj.client.epis_voc.validateMessage.Add.SuccessMsg";
	public static String PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_EDIT_SUCCESSMSG	= "proj.client.epis_voc.validateMessage.Edit.SuccessMsg";
	
	private static InputStream propsFile = null;
	private static Properties tempProp = new Properties();

	static {
		try {
			// for ear
			String s1 = "../../../../classes/properties/proj/proj_client.properties";
			// for class depl/war
			String s2 = "../../properties/proj/proj_client.properties";
			propsFile = ClientProperties.class.getResourceAsStream(s1);

			if (propsFile == null)
				propsFile = ClientProperties.class.getResourceAsStream(s2);

			if (propsFile == null)
				tempProp = null;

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
