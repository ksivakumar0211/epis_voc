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

</body>

<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report"  />
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="From Date"  isRequired="true" /></td>
					<td width="50%">
				 <input type="text" name="P_FROM_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />	
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_FROM_DATE',false,'dd-mm-yyyy')">				
					</td>
					
					<td><g:Fieldlabel text="To Date"  isRequired="true" /></td>
					<td>		
						<input type="text" name="P_TO_DATE" value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'P_TO_DATE',false,'dd-mm-yyyy')">			
					</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Anchored/Berthed/Shifted/Vacated/Sailed"  /></td>
					<td>
						<s:select name="P_MOVEMENT_ID" label="Anchored/Berthed/Shifted/Vacated/Sailed"
							list="MovementTypeDesc" listKey="key" listValue="value" headerKey="AN"
						/>			
					</td>
					<tr>					
					<td align="center" colspan="4">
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
		var formDt = document.forms[0].elements['P_FROM_DATE'].value;
		var toDt = document.forms[0].elements['P_TO_DATE'].value;		
		var movementId = document.forms[0].elements['P_MOVEMENT_ID'].value;
		
				
		if(formDt == '')
		{
			alert("From Date is required.");
			return false;
		}
		if(toDt == '')
		{
			alert("To Date is required.");
			return false;
		} 
		if(movementId == '')
		{
			alert("Movement is required.");
			return false;
		}	
		else if (movementId == 'SH')
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\shiftingProgramDetails\\RPT_VS022.rptdesign';
			}
		else
			{
			document.forms[0].elements['__report'].value='reports\\vessel\\VS085_LIST_VESSEL_Berthing\\LIST_OF_VESSELS.rptdesign';
			}
		return;
	}
</script>

</html>


