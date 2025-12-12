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

		<s:hidden name="__report" value="reports\portOperation\po101_GateInReg\GateInReg_PO101.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    
                    <td><g:Fieldlabel text="Date" isRequired="true" /></td>
					<td width="90%">
					<s:textfield name="P_date" readonly="true" size="11"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_date',false,'dd-mm-yyyy')">
					</td>
                    
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Shift"  isRequired="true" /></td>
                    <td width="300">
                            <s:select name="P_shift" label="Shift"
                            list="shiftDesc" listKey="key" listValue="value" headerKey="1"
                        />
                            
                    </td>
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Location"  isRequired="true" /></td>
                    <td width="300">
                            <s:select name="P_location" label="Location"
                            list="locDesc" listKey="key" listValue="value" headerKey="GG"
                        />
                            
                    </td>
                </tr>
                <!-- Soumita : Adding Ends -->
                
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var messageDate = document.forms[0].elements['P_date'].value;
        var shift = document.forms[0].elements['P_shift'].value;
        
		if(messageDate == '')
		{
			alert("Date is required.");
			return false;
		}
		
		if(shift == '')
		{
			alert("Shift is required.");
			return false;
		}
		return;
	}
</script>
</html>
