<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%-- <%@ taglib prefix="img" uri="" %> --%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Permit Issue</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<%@ page import="java.io.*,java.util.*"%><%

String fname = "rpt_" + new java.util.Date().getTime()+".pdf";
response.setContentType("application/octet-stream");
response.setHeader("Content-Disposition", "attachment; filename=\""+fname+"\"");
Map sparam = (Map)application.getAttribute("SysParams");
String repPath = (String)sparam.get("REPORT_PATH");
//String repRun = (String)application.getAttribute("report.properties");
String repRun = "D:\\ReportServer\\ora_rep\\orant\\BIN\\RWRUN60.EXE userid=scott/tiger@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcp)(HOST=10.12.1.195)(PORT=1521))(CONNECT_DATA=(SID=ORCL)))";

if(repRun==null)
{
	 String filename = fname.replaceAll("[/]","#");
	  File file = new File(repPath+"/"+"report.properties");
	  if(!file.exists())//return null;
	  try
	  {
	    FileInputStream is = new FileInputStream(file);
	    byte[] bytes = new byte[(int)file.length()];
	    is.read(bytes);is.close();
	    //return bytes;
	  }
	  catch (Exception e)
	  {
	    e.printStackTrace();
	  //  return null;
	  }
 // repRun = new String(this.readFileData(repPath,"report.properties"));
  application.setAttribute("report.properties",repRun);
}
String param = "P_REPORT_URL="+request.getRequestURL()+" P_STAFF="+session.getAttribute("StaffNo");
Enumeration e = request.getParameterNames();
while(e.hasMoreElements())
{
    String key = (String)e.nextElement();
    String val = request.getParameter(key);
    if(key.equals("report"))val=repPath+"/"+val;
    param = param + " "+key+"='"+val+"'";
}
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


