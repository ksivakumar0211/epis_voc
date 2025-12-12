<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param=request.getSession().getAttribute("PARAM").toString();
System.out.println(param);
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

		<!-- Commented by Soumita on 26.04.2013 as instructed by Suvashis Da -->
		<%-- <s:hidden name="__report" value="reports\vessel\vesselBill\vesselBill.rptdesign" />
		<input type="hidden" name="BILL_ASST_NO" value="<%=param %>" /> --%>
		
		<!-- Added by Soumita on 26.04.2013 as instructed by Suvashis Da -->
		<s:hidden name="__report" value="reports\vessel\proformaInvoice\proformaInvoiceReport.rptdesign" />
		<input type="hidden" name=p_bill_asst_no value="<%=param %>" />
		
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