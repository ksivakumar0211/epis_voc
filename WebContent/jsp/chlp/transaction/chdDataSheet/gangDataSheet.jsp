<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%

	String logSheetDate=request.getParameter("logSheetDate");
	String shift=request.getParameter("shift");
	String vcn=request.getParameter("vcn");
	String berth_code=request.getParameter("berth_code");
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
		
		<%-- <input type="hidden" name="p_date" value="<%=logSheetDate %>" />
		<input type="hidden" name="p_shift" value="<%=shift %>" />
		<input type="hidden" name="p_indent_code1" value="<%=indentCode %>" />
		<input type="hidden" name="p_INDENT_CODE" value="<%=indentCode %>" /> --%>
		
		<input type="hidden" name="p_date" value="<%=logSheetDate %>" />
		<input type="hidden" name="p_shift" value="<%=shift %>" />
		<input type="hidden" name="p_vcn" value="<%=vcn %>" />
		<input type="hidden" name="p_berth_code" value="<%=berth_code %>" />
		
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