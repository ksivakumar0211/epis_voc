<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%

String appl_no=request.getParameter("appl_no");
String reportFile=request.getParameter("reportFile");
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
		<input type="hidden" name="p_ia_ea_no" value="<%=appl_no %>" />
		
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