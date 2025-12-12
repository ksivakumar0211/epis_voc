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
	
	<s:form action="HandlingChargesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />	
		<s:hidden name="bean.handling_id" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.del_flag" value="N" />	
		<s:hidden name="bean.gl_value" />
		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Container size (in foot)" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ct_length_in_foot" /> 
						<s:select name="bean.ct_length_in_foot" label="Container size (in foot)"
								list="containerLengthList204045" listKey="key" listValue="value" 
								 headerValue="20" 
						/>
				</td>
				<td><g:Fieldlabel text="Loaded" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.loading_status" label="loaded"
								list="loadingStatusList" listKey="key" listValue="value" 
								
						/>
						
						
				</td>
				
			</tr>
			
			
			<tr>
				<td><g:Fieldlabel text="Rate" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="10" maxlength="10"/> 
				</td>
				
				<td><g:Fieldlabel text="Currency" isRequired="true" /></td>
				<td> 
			<s:textfield name="bean.currency" readonly="true"  cssClass="readOnlyTextBox" size="8" id="currency_id"/>
			</td>
				<%-- <td width="350">
						<s:select name="bean.currency" label="Currency"
								list="currencyList" listKey="key" listValue="value" 
								 headerValue="USD" 
						/>
				</td> --%>
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Origin (Vessel Type)" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.origin" label="vessel type"
								list="vesselTypeList" listKey="key" listValue="value" id="origin_id"  onchange="setCurrency();"
								
						/>
				</td>
				
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Operations" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.operations" label="Operations"
								list="handlingOpeartionTypeList" listKey="key" listValue="value" 
								headerKey="F"
						/>
				</td>
				
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.handlingCharges.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Handling Charges With Equipment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
     
	
	<g:Grid tableLabel="Handling Charges With Equipment added by this user after his/her last login"
	    fieldNames="handling_id,ct_length_in_foot,rate,currency"
		columnNames="Handling ID,Container size,Rate,Currency"
		columnLengths="15,15,10,5"
		hyperLinkdField="handling_id" primaryKeys="handling_id"
		actionName="HandlingChargesAction.action" task="edit" 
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
	document.getElementById('currency_id').value='INR';
	else
		document.getElementById('currency_id').value='INR';
		
	
}
</script>