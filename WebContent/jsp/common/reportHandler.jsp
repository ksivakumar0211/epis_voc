<%@page import="controller.util.ClientProperties"%>
<%@ page import="java.io.*,java.util.*"%>
<%
String fname = "epis_voc_rpt_" + new java.util.Date().getTime()+".pdf";
response.setContentType("application/octet-stream");
response.setHeader("Content-Disposition", "attachment; filename=\""+fname+"\"");

String repPath = ClientProperties.getProperty("report.path");
String repRun = ClientProperties.getProperty("report.command");

String repImagePath = ClientProperties.getProperty("report.image.path");

//Commented by Achintya
//String param = "P_REPORT_URL="+request.getRequestURL()+" P_REPORT_IMAGE_URL="+repImagePath;
String param = "P_REPORT_URL="+request.getRequestURL();

Enumeration e = request.getParameterNames();
while(e.hasMoreElements())
{
    String key = (String)e.nextElement();
    String val = request.getParameter(key);
    if(key.equals("report"))
    	val= repPath + "/" + val;
    
    param = param + " " + key + "='" + val + "'";
}
String destfname = repPath + "\\pdfs\\" + fname;

String exec = repRun+" destype = file desname="+fname+" desformat=pdf PRINTJOB=NO PARAMFORM=NO BATCH=YES "+param;
System.out.println("ePIS-VOC Report URL="+exec);

Process proc = Runtime.getRuntime().exec(exec);
proc.waitFor();
File file = new File(fname);
try{
	System.out.println(fname);
	System.out.println("Hi 1 ");
	System.out.println(file.exists());
	if(file.exists())
	{
		
	  FileInputStream is = new FileInputStream(file);
	  
	  System.out.println("Hi 2 ");
	  byte[] bytes = new byte[(int)file.length()];
	  is.read(bytes);is.close();
	 // System.out.println( file.delete() );
	  System.out.println("bytes.length:"+bytes.length);
	  OutputStream s = response.getOutputStream();
	  s.write(bytes);
	  s.flush();
	  
	}
}catch(Exception ex){System.out.println( "abcd" );}
%>