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

		<s:hidden name="__report" value="reports\portOperation\PO437\PO437_DCB_Statement_Agent_Wise.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    
                    <td width="110"><g:Fieldlabel text="As&nbsp;On&nbsp;Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="p_as_on_date" readonly="true" size="11"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'p_as_on_date',false,'dd-mm-yyyy')">
					</td>
                
                    <td width="140"><g:Fieldlabel text="Payment&nbsp;Status"  isRequired="true" /></td>
                    <td width="200">
                            <s:select name="p_status" label="Payment Status"
                            list="statusDesc" listKey="key" listValue="value" headerKey="All"
                        />
                            
                    </td>
                </tr>
                <tr>
                	<td>
                		<br>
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
		var date = document.forms[0].elements['p_as_on_date'].value;
       
		if(date == '')
		{
			alert("As On Date is required.");
			return false;
		}
		
		
		return;
	}
</script>
</html>
