<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">
		
		<s:hidden name="__report" value="reports\portOperation\photoPass\photoPass.rptdesign" />
		<input type="hidden" name="permitNo" value="<%=request.getParameter("permitNo")%>" />
		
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