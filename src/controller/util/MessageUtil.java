package controller.util;

import java.util.HashMap;

import model.util.ApplicationMessage;

public class MessageUtil {
	public static ApplicationMessage appMsg=null;
	public static HashMap  applicationText=null;
	
	
	public static ApplicationMessage getApplicationMessage(){
		if (appMsg == null)
			initialize();
		
		return appMsg; 
	}
	
    private static void initialize(){
    	
    	appMsg=new model.util.ApplicationMessage();
    	appMsg.messageCode="x.y.z";
    	appMsg.messageDesc="à¤–à¤¾à¤²à¥€/à¤…à¤®à¤¾à¤¨à¥�à¤¯ à¤²à¥‰à¤— à¤‡à¤¨/à¤ªà¤¾à¤¸à¤µà¤°à¥�à¤¡";
    	appMsg.messageStatus=model.util.ApplicationMessage.ERROR_MSG;
    	
    	
    	applicationText.put("msg.logout.success", "Loged out Successfully...");
    	applicationText.get("msg.logout.success");
    }
    
    /* ***********************************************************************************************************************************
     * ACHINTYA START - 25 JUL 2012.
     * REASON : RETRIVE COMMON MESSAGE.
     * ************************************************************************************************************************************ */
    
    /**
     * @author Achintya
     * @param labelName : Label Name of the Error Field
     * @param type		: Type of Message
     * @return			: Returns the Error String Message.
     */
    protected static String getFieldErrMessage(String labelName,String type)
    {
    	String commonMsg = " ";
    	    	
		if(type.equals("M"))
		{
			commonMsg += ClientProperties
				.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_MANDATORY);
		}
		if(type.startsWith("PFR"))
		{
			commonMsg += ClientProperties
				.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_NUMERIC);
			
			String mantissaExponent[] = (type.split("#"))[1].split(",");
			
			commonMsg += " (0- ";
			
			for (int i = 1;i <= Integer.parseInt(mantissaExponent[0]); i++)
			{
				commonMsg += "9";
			}	
			commonMsg += ".";
			for (int i = 1;i <= Integer.parseInt(mantissaExponent[1]); i++)
			{
				commonMsg += "9";
			}
			commonMsg += ")."; 
		}
		if(type.startsWith("PIR"))
		{
			commonMsg += ClientProperties
				.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_NUMERIC);
			
			commonMsg += " (0- ";
			for(int ctr = 1;ctr <= Integer.parseInt((type.split("#")[1])); ctr++)
			{
				commonMsg += "9";
			}
			commonMsg += ").";
		}
		String []lblNameArry = null;
		if(type.startsWith("D") || type.startsWith("I") || type.startsWith("F"))
		{
			if(labelName.contains(","))
			{
				lblNameArry = labelName.split(",");
				labelName = lblNameArry[0];
			}
			
			if(type.startsWith("D"))
			{
				commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_DATE);
				
			}
			if(type.startsWith("I") || type.startsWith("F"))
			{
				commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_SHOULDBE);
				
			}
			
			switch(type.charAt(1))
			{
				case 'L':
						commonMsg += " less than ";						
						break;
				case 'G':
					commonMsg += " greater than ";
					break;
				case 'E':
					commonMsg += " equal to ";
					break;
			}
			
			if(type.length() > 2 && type.charAt(2) == 'E')
				commonMsg += "or equal to ";

			if(type.startsWith("D"))
			{
				if(type.endsWith("CD"))
				{
					commonMsg += "Current Date.";
				}
				else if(type.endsWith("CDT"))
				{
					commonMsg += "Current Date Time.";
				}
				else if(type.endsWith("UD") || type.endsWith("UDT"))
				{
					commonMsg += lblNameArry[1];
				}			
			}
			
			if(type.startsWith("I") || type.startsWith("F"))
			{
				commonMsg += lblNameArry[1];
			}
			
		}
		
		
		if(type.equals("VIOUNIQ"))
		{
			commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_UNIQUE);
		}
		
		String msg = labelName + commonMsg;
		return msg;
    }// End of Method.    
        
    
    /**
     * @author Achintya
     * @param pageName		: Page Name
     * @param typeOfPage	: Type of Page
     * @param typeOfMsg		: Type of Message
     * @return				: Returns either Success or Error Message
     */
    public static String getPageSuccessErrorMessage(String pageName, String typeOfPage, String typeOfMsg)
    {
    	String commonMsg = pageName + " ";
    	
    	if(typeOfMsg.equals("success"))
    	{
    		if(typeOfPage.equals("add"))
    		{
		    	commonMsg += ClientProperties
						.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ADD_SUCCESSMSG);
    		}
    		else if(typeOfPage.equals("edit"))
    		{
		    	commonMsg += ClientProperties
						.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_EDIT_SUCCESSMSG);
    		} 	    	
    	}
    	else if(typeOfMsg.equals("error"))
    	{
//    		commonMsg += ClientProperties
//					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_EDIT_SUCCESSMSG);
    	}
    	
    	return commonMsg;
    }// End of Method.
    
    protected static String getErrorMsg(String tabName,String type)
    {
    	String commonMsg = " ";
    	String commonSuffixMsg = "Can't Submit,";
    	String commonPrefixMsg = "";
    	
    	if(type.equals("1DTLREQ"))
		{
			commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ATLEASTONERECORD);
		}
		if(type.equals("1DODREQ"))
		{
			commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ATLEASTONERECORD) + "DOD of";
		}

		if(type.equals("O1DTLREQ"))
		{
			commonMsg += ClientProperties
					.getProperty(ClientProperties.PROJ_CLIENT_EPIS_VOC_VALIDATEMESSAGE_ONLYONE);
			commonPrefixMsg = "record can be added";
		}
		
		
		String msg = commonSuffixMsg + commonMsg + " " + tabName + commonPrefixMsg;
		
		return msg;
    }
    
    
    public static String TAIL( java.io.File file, int lines) {
        try {
            java.io.RandomAccessFile fileHandler = 
                new java.io.RandomAccessFile( file, "r" );
            long fileLength = file.length() - 1;
            StringBuilder sb = new StringBuilder();
            int line = 0;

            for(long filePointer = fileLength; filePointer != -1; filePointer--){
                fileHandler.seek( filePointer );
                int readByte = fileHandler.readByte();

                if( readByte == 0xA ) {
                    if (line == lines) {
                        if (filePointer == fileLength) {
                            continue;
                        } else {
                            break;
                        }
                    }
                } else if( readByte == 0xD ) {
                    line = line + 1;
                    if (line == lines) {
                        if (filePointer == fileLength - 1) {
                            continue;
                        } else {
                            break;
                        }
                    }
                }
               sb.append( ( char ) readByte );
            }
            fileHandler.close();

            sb.deleteCharAt(sb.length()-1);
            String lastLine = sb.reverse().toString();
            return lastLine;
        } catch( java.io.FileNotFoundException e ) {
            e.printStackTrace();
            return null;
        } catch( java.io.IOException e ) {
            e.printStackTrace();
            return null;
        }
    }    
    
}// End of Class.
