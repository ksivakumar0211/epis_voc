<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param1=request.getSession().getAttribute("PARAM1").toString();
String param2=request.getSession().getAttribute("PARAM2").toString();
String param3=request.getSession().getAttribute("PARAM3").toString();
System.out.println(param1);
System.out.println(param2);
System.out.println(param3);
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
  	
		<s:hidden name="__report" id="rptId" />		
		<input type="hidden" name="p_agent" value="<%=param1 %>" />
		<input type="hidden" name="p_vessel_no" value="<%=param2 %>" />
		<input type="hidden" name="rpt_path" value="<%=param3 %>" />
		
		
	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script type="text/javascript" language="javascript">
	
	load();
	
	function load()
	{
		document.forms[0].elements['__report'].value = document.forms[0].elements['rpt_path'].value;
		//var elem = document.forms[0].elements['__report'].value;
		//alert('Do you want to Generate Bill?');
		document.forms[0].submit();
	}
	</script>
	
</body>

</html>