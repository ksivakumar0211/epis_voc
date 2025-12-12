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

		<s:hidden name="__report" value="reports\portOperation\dailyCollectionReport\RPT_PO104.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    <td width="140"><g:Fieldlabel text="Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="P_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_date',false,'dd-mm-yyyy')">
					</td>
            
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Category"  isRequired="true" /></td>
                   <td width="90%">
                            <s:select name="P_CATEGORY" label="Category"
                            list="categoryDesc" listKey="key" listValue="value" headerKey="DEBIT"
                        />
                            
                    </td>
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Status"  isRequired="true" /></td>
                    <td width="90%">
                            <s:select name="P_PAYMENT_STATUS" label="Shift"
                            list="paymentStatusDesc" listKey="key" listValue="value" headerKey="Pending"
                        />
                            
                    </td>
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Type&nbsp;of&nbsp;payment"  isRequired="true" /></td>
                    <td width="90%">
                            <s:select name="p_payment_mode" label="Shift"
                            list="paymentTypeDesc" listKey="key" listValue="value" headerKey="All"
                        />
                            
                    </td>
                </tr>
                
				<tr>					
					<td align=center colspan="4">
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
		var date = document.forms[0].elements['P_date'].value;
        var category = document.forms[0].elements['P_CATEGORY'].value;
        var status = document.forms[0].elements['P_PAYMENT_STATUS'].value;
        var type = document.forms[0].elements['p_payment_mode'].value;
        
		if(date == '')
		{
			alert("Date is required.");
			return false;
		}
		
		if(category == '')
		{
			alert("Category is required.");
			return false;
		}
		
		if(status == '')
		{
			alert("Shift is required.");
			return false;
		}
		if(type == '')
		{
			alert("Type is required.");
			return false;
		}
		
		return;
	}
</script>
</html>
