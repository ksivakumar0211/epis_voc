<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param1=request.getSession().getAttribute("PARAM_CLOSE_DAY").toString();
String param2=request.getSession().getAttribute("PARAM_REMITTANCE_LOCATION").toString();
//String param3=request.getSession().getAttribute("PARAM3").toString();
System.out.println(param1);
System.out.println(param2);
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
  	
		<s:hidden name="__report" id="rptId" value="reports\portOperation\PO432_AgentRemittanceSlip\PO432_AgentRemittanceSlipGen.rptdesign" />		
		<input type="hidden" name="P_REMITTANCE_FOR_DATE" value="<%=param1 %>" />
		<input type="hidden" name="P_LOCATION" value="<%=param2 %>" />
		<input type="hidden" name="P_LOCATION_DESC"  />
		<%-- <input type="hidden" name="rpt_path" value="<%=param3 %>" /> --%>
		
		
	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script type="text/javascript" language="javascript">
	
	load();
	
	function load()
	{
		var remDate = document.getElementsByName('P_REMITTANCE_FOR_DATE')[0].value; 
	    var location = document.getElementsByName('P_LOCATION')[0].value;
	    
		if(location=='GG'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'GREEN GATEPASS SECTION';
		}
		else if(location=='CT'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'CONTAINER PASS SECTION';
		}
		else if(location=='CP'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'CHECKPOST PASS SECTION';
		}
		else if(location=='VP'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'VISITOR PASS SECTION';
		}
		else if(location=='ZB'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'ZONE-B PASS SECTION';
		}
		
		//alert(document.getElementsByName('P_LOCATION_DESC')[0].value);
		//var elem = document.forms[0].elements['__report'].value;
		//alert('Do you want to Generate Bill?');
		document.forms[0].submit();
	}
	</script>
	
</body>

</html>