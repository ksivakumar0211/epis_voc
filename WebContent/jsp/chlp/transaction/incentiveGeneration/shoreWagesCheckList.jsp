<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
	String fromDate=request.getParameter("fromDt");
    System.out.println("fromDate= "+fromDate);
    String toDate=request.getParameter("toDt");	
    System.out.println("toDate= "+toDate);
	String reportFile = request.getParameter("reportFile");	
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
		
		<input type="hidden" name="__report" value="<%=reportFile %>" />
		
		<input type="hidden" name="p_from_date" value="<%=fromDate %>" />
		<input type="hidden" name="p_to_date" value="<%=toDate %>" />
		<input type="hidden" name="p_operation" value="S" />
		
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