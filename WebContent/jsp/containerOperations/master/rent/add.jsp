<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
	<jsp:include page="/jsp/common/header.jsp" />
	
	<s:form action="RentalChargesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />	
		<s:hidden name="bean.rent_id" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.del_flag" value="N" />	
		<s:hidden name="bean.gl_value" />
		<s:hidden name="bean.loading_status" />
		
		<s:hidden name="bean.start_day" />
		<s:hidden name="bean.end_day" />
		<s:hidden name="bean.free_days" />
		
		<s:hidden name="bean.effective_from" />
		<s:hidden name="bean.effective_to" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Container size (in foot)" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ct_length_in_foot" /> 
						<s:select name="bean.ct_length_in_foot" label="Container size (in foot)"
								list="containerLengthList204045" listKey="key" listValue="value" 
								
						/>
				</td>
				<td><g:Fieldlabel text="Origin (Vessel Type)" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.origin" label="vessel type"
								list="vesselTypeList" listKey="key" listValue="value" id="origin_id"  onchange="setCurrency();"
								
						/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Movement" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.movement" label="movement"
								list="movementTypeList" listKey="key" listValue="value" 
							
						/>
				</td>
				
				<td><g:Fieldlabel text="Security Wall" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.security_wall" label="security wall"
								list="securityTypeList" listKey="key" listValue="value" 
								
						/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Days Slab" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.days_slab" label="day slab"
								list="daySlabList" listKey="key" listValue="value" 
								
						/>
				</td>
				
				<td width="100px"><g:Fieldlabel text="Terminal Operator" /></td>
				<td>
					<s:fielderror fieldName="bean.terminal_operator" />
				    <s:select name="bean.terminal_operator" label="Operator"
						list="terminalOperatorDesc" listKey="key" listValue="value" headerKey="SICAL"
					/>
				</td>
				
			</tr>
			<tr>
				<td><g:Fieldlabel text="Rate per day" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate_per_day" /> 
					<s:textfield name="bean.rate_per_day" size="10" maxlength="10"/> 
				</td>
				<td><g:Fieldlabel text="Currency" isRequired="true" /></td>
				<td> 
			<s:textfield name="bean.currency" readonly="true"  cssClass="readOnlyTextBox" size="8" id="currency_id"/>
			</td>
				<%-- <td width="350">
						<s:select name="bean.currency" label="Currency"
								list="currencyList" listKey="key" listValue="value" 
								headerKey="USD" headerValue="USD" 
						/>
				</td> --%>
			</tr>
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.rent.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container Rental Charges Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
     
	
	<g:Grid tableLabel="Container Rental Charge added by this user after his/her last login"
	    fieldNames="rent_id,ct_length_in_foot,rate_per_day,currency,origin,movement,security_wall,days_slab,"
		columnNames="Rent Id,Container size,Rate per day,Currency,Origin FC,Movement IT,Security Wall,Day Slab"
		columnLengths="12,12,12,12,12,12,12"
		hyperLinkdField="rent_id" primaryKeys="rent_id"
		actionName="RentalChargesAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
<script>
setCurrency();
function setCurrency()
{
	var origin=document.getElementById('origin_id').value;
	if(origin=='F')
	document.getElementById('currency_id').value='USD';
	else
		document.getElementById('currency_id').value='INR';
		
	
}
</script>