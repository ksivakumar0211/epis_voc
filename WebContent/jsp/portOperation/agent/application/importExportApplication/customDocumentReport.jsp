<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String purpose=request.getParameter("purpose");
//out.println(purpose);
String igm=request.getParameter("igm");
String igmDate=request.getParameter("igmDate");
String sb=request.getParameter("sb");
String sbDate=request.getParameter("sbDate");

String documentNo="";
String documentDate="";
String documentType="";

if(purpose.equals("I") || purpose.equals("T"))
{
	documentNo=igm;
	documentDate=igmDate;
	documentType="IGM";
}
else
{
	documentNo=sb;
	documentDate=sbDate;
	documentType="SB";
}

%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">
		
		<s:hidden name="__report" value="reports\portOperation\customDocuments\PO_Custom_Doc_DetailsNew.rptdesign" />
		
		<input type="hidden" name="DocumentNo" value="<%=documentNo %>" />
		<input type="hidden" name="DocumentType" value="<%=documentType %>" />
		<input type="hidden" name="docDate" value="<%=documentDate %>" />
	</form>
	
<script>
load();
function load()
{
	document.forms[0].submit();
}
</script>
</body>

</html>