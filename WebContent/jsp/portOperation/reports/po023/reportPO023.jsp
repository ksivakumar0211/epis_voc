<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
	String param1 = request.getSession().getAttribute("PARAM1").toString();
	System.out.println(param1);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<!-- <form action="/birtweb/epis_voc/index.jsp" method="POST"> -->
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="" />
		
				<table cellpadding="2" cellspacing="2">
				<tr>
					<%-- <td width="120"><g:Fieldlabel text="Year" isRequired="true" /></td>
					<td width="350">
						<s:textfield name="P_YEAR" size="10" maxlength="20"/> 
						<g:Fieldlabel text=" in format like yyyy-yy"  />
					</td> --%>
					<td width="140"><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="200">
						<input type="hidden" name="reportId" value="<%=param1 %>" />
						
						<s:textfield name="p_from_date" readonly="true" size="15"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_from_date',false,'dd-mmm-yyyy')">
					</td>
					
					<td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="190">
						<s:textfield name="p_to_date" readonly="true" size="15"
							         cssClass="readOnlyTextBox" />					 
						<input type=button class=calB 
						onclick="g_Calendar.show(event,'p_to_date',false,'dd-mmm-yyyy')">
					</td>				
				</tr>
				
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();" >
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var fromDate = document.forms[0].elements['p_from_date'].value;
		var toDate = document.forms[0].elements['p_to_date'].value;
		
		if(fromDate == '')
		{
			alert("From Date is required.");
			return false;
		} 
		if(toDate == '')
		{
			alert("To Date is required.");
			return false;
		} 
		
		return;
	} 
</script>
	<script>
		load();
		
		function load()
		{
			var reportId = document.getElementsByName('reportId')[0].value; 
	    	//var reportPath = document.getElementsByName('__report')[0].value;
	    	
	    	if(reportId=='BER'){
	    		document.getElementsByName('__report')[0].value = 'reports\\portOperation\\PO_023\\PO_023_BerthwiseTonnageHandled.rptdesign';
	    	}else if(reportId=='CHA'){
	    		document.getElementsByName('__report')[0].value = 'reports\\portOperation\\PO_023\\PO_023_CHAgentwiseTonnageHandled.rptdesign';
	    	}else if(reportId=='CAR'){
	    		document.getElementsByName('__report')[0].value = 'reports\\portOperation\\PO_023\\PO_023_CargotwiseTonnageHandled.rptdesign';
	    	}else if(reportId=='OPR'){
	    		document.getElementsByName('__report')[0].value = 'reports\\portOperation\\PO_023\\PO_023_OperatorWiseTonnageHandled.rptdesign';
	    	}
	    	
	    	//document.forms[0].submit();
		}
	</script>
</html>
