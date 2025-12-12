<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param=request.getSession().getAttribute("PARAM").toString();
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

<!-- As per requirement, indicated in Ticket no. 8000001345(mail dated on 23/10/2015) stated
  new format is required. Therefore the following report design name
  is modified instead of 'PO044.rptdesign' dated on  29/10/2015 by dipika -->
  

<!--		<s:hidden name="__report" value="reports\portOperation\rentRequisition\PO044_A.rptdesign" />-->

<!-- dipika 29/10/2015-->


<!-- Since Approval has not been received yet. So prior changes that is report name are revert back.
(as per ratul dated on 09/11/2015 by dipika )-->

<!--<s:hidden name="__report" value="reports\portOperation\rentRequisition\PO044.rptdesign" />-->

<s:hidden name="__report" value="reports\portOperation\rentRequisition\PO044_B.rptdesign" />

<!-- dipika 13/01/2016-->

<!-- As per requirement, indicated in Ticket no. 8000001345(mail dated on 23/10/2015) stated
  new format is required. Therefore the following report design name
  is modified instead of 'PO044.rptdesign' dated on  29/10/2015 by dipika -->
  		
<!-- 		<input type="hidden" name="p_rent_no" value="--> 

<!-- dipika 29/10/2015-->

<!-- Since Approval has not been received yet. So prior changes that is report parameter name are revert back.
(as per ratul dated on 10/11/2015 by dipika )-->

<!-- <input type="hidden" name="p_RENT_REQ_DOCUMENT_NO" value="<%=param %>" />-->
		
	<input type="hidden" name="p_rent_no" value="<%=param %>" />
	
	
<!-- dipika 13/01/2016-->
		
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