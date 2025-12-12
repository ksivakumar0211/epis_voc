<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\railOperation\agentwiseCargoMoved\AgentwiseCargoMoved_RL016.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    
                    <td><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="90%">
					<s:textfield name="From_Date" readonly="true" size="11"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'From_Date',false,'dd-mm-yyyy')">
					</td>
                    
                </tr>
                <tr>
                    
                    <td><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="90%">
					<s:textfield name="To_Date" readonly="true" size="11"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'To_Date',false,'dd-mm-yyyy')">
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
		var from = document.forms[0].elements['From_Date'].value;
        var to = document.forms[0].elements['To_Date'].value;
        
		if(from == '')
		{
			alert("From Date is required.");
			return false;
		}
		
		if(to == '')
		{
			alert("To Date is required.");
			return false;
		}
		return;
	}
</script>
</html>
