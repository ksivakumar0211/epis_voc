<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String param1=request.getSession().getAttribute("PARAM1").toString();
//String param2=request.getSession().getAttribute("PARAM2").toString();
//String param3=request.getSession().getAttribute("PARAM3").toString();
System.out.println(param1);
//System.out.println(param2);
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
  	
		<s:hidden name="__report" id="rptId" value="reports\portOperation\PO571\PO571_AgentPassCollection.rptdesign" />		
		<input type="hidden" name="P_GATEPASS_LICENSE_ID" value="<%=param1 %>" />
		<%-- <input type="hidden" name="P_LOCATION" value="<%=param2 %>" /> --%>
		<!-- <input type="hidden" name="P_LOCATION_DESC"  /> -->
		<%-- <input type="hidden" name="rpt_path" value="<%=param3 %>" /> --%>
		
		
	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script type="text/javascript" language="javascript">
	
	load();
	
	function load()
	{
		/* var remDate = document.getElementsByName('P_REMITTANCE_FOR_DATE')[0].value; 
	    var location = document.getElementsByName('P_LOCATION')[0].value; */
	    
	    //Dynamic report path added on 23.10.2013,as instrcuted by subhabrata da.
	    
		/* if(location=='GG'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'GREEN GATEPASS SECTION';
			document.getElementById('rptId').value = 'reports\\portOperation\\po062\\PO062A_Remittance_Slip.rptdesign';
		}
		else if(location=='CT'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'CONTAINER PASS SECTION';
			document.getElementById('rptId').value = 'reports\\portOperation\\po062\\PO062A_Remittance_Slip.rptdesign';
		}
		else if(location=='CP'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'CHECKPOST PASS SECTION';
			document.getElementById('rptId').value = 'reports\\portOperation\\po062\\PO062A_Remittance_Slip.rptdesign';
		}
		else if(location=='VP'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'VISITOR PASS SECTION';
			document.getElementById('rptId').value = 'reports\\portOperation\\po062\\PO062A_Visitor_Remittance_Slip.rptdesign';
		}
		else if(location=='ZB'){
			document.getElementsByName('P_LOCATION_DESC')[0].value = 'ZONE-B PASS SECTION';
			document.getElementById('rptId').value = 'reports\\portOperation\\po062\\PO062A_Remittance_Slip.rptdesign';
		} */
		
		//alert(document.getElementsByName('P_LOCATION_DESC')[0].value);
		//var elem = document.forms[0].elements['__report'].value;
		//alert('Do you want to Generate Bill?');
		document.forms[0].submit();
	}
	</script>
	
</body>

</html>