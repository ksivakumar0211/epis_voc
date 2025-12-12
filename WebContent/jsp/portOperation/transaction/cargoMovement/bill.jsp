<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param1=request.getSession().getAttribute("PARAM_APPL_NO").toString();
String param2=request.getSession().getAttribute("PARAM_CHIT_NO").toString();
//String param3=request.getSession().getAttribute("PARAM3").toString();
System.out.println("Appl = "+param1);
System.out.println("Chit = "+param2);
//System.out.println(param3);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

<%-- 		<s:hidden name="__report" value="reports\portOperation\Log_sheet_Entrys_For_Vessel\LogSheetEntrysForVessel_container.rptdesign" /> --%>
		<s:hidden name="__report" value="reports\portOperation\PO570\PO570_VehicleChit.rptdesign" />
		<%-- <s:hidden name="__report" value="reports\portOperation\permitIssue\permitIssue.rptdesign" /> --%>
		
		
		<input type="hidden" name="P_APPL_NO" value="<%=param1 %>" />
		<input type="hidden" name="P_CHIT_NO" value="<%=param2 %>" />
		
</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script>
	
	load();
	
	function load()
	{
		document.forms[0].submit();
	}
	</script>
</body>

</html>