<%@page import="controller.util.*"%>
<%@ page import="java.io.*,java.util.*"%>

<%
//model.util.CommonModelUtil cmu = new model.util.CommonModelUtil();

String repPath = ClientProperties.getProperty("report.path");
String repRun = ClientProperties.getProperty("report.command");
System.out.println("report.path "+repPath);
System.out.println("report.command "+repRun);

String fname = "rpt_" + new java.util.Date().getTime()+".pdf";
response.setContentType("application/octet-stream");
response.setHeader("Content-Disposition", "attachment; filename=\""+fname+"\"");

//Map sparam = (Map)application.getAttribute("SysParams");
//String repPath = (String)sparam.get("REPORT_PATH");
//String repRun = (String)application.getAttribute("report.properties");

//if(repRun==null)
//{
//  repRun = new String(cmu.readFileData(repPath,"report.properties"));
//  application.setAttribute("report.properties",repRun);
//}

/* String param = "P_REPORT_URL="+request.getRequestURL()+" P_STAFF="+session.getAttribute("StaffNo"); */
String param = "P_REPORT_URL="+request.getRequestURL();
Enumeration e = request.getParameterNames();
while(e.hasMoreElements())
{
    String key = (String)e.nextElement();
    String val = request.getParameter(key);
    if(key.equals("report"))val=repPath+"/"+val;
    param = param + " "+key+"='"+val+"'";
}
/* String exec = repRun+" destype=file desname="+fname+" desformat=pdf PRINTJOB=NO PARAMFORM=NO BATCH=YES "+param; */
String exec = repRun+" destype=file desname="+fname+" desformat=pdf PRINTJOB=NO PARAMFORM=NO BATCH=YES "+param;
System.out.println(exec);

Process proc = Runtime.getRuntime().exec(exec);
proc.waitFor();
File file = new File(fname);
if(file.exists())
{
  FileInputStream is = new FileInputStream(file);
  byte[] bytes = new byte[(int)file.length()];
  is.read(bytes);is.close();
  System.out.println( file.delete() );
  System.out.println("bytes.length:"+bytes.length);
  OutputStream s = response.getOutputStream();
 s.write(bytes);
 s.flush();
}
%>