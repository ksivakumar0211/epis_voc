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
	
	<s:form action="ElectricityChargesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />	
		<s:hidden name="bean.electricity_id" />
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
				
			</tr>
			
			
			<tr>
				<td><g:Fieldlabel text="Rate for 4 hours" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="10" maxlength="7"/> 
				</td>
				<td><g:Fieldlabel text="Currency" isRequired="true" /></td>
				<td> 
			<s:textfield name="bean.currency" readonly="true"  cssClass="readOnlyTextBox" size="10" value="INR"/>
			</td>
				<%-- <td width="350">
						<s:select name="bean.currency" label="Currency"
								list="currencyList" listKey="key" listValue="value" 
								
						/>
				</td> --%>
			</tr>
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.electricityCharges.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Electricity Charges Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
     
	
	<g:Grid tableLabel="Electricity Charges added by this user after his/her last login"
	    fieldNames="electricity_id,ct_length_in_foot,rate,currency"
		columnNames="Electricity Id,Container size,Rate,Currency"
		columnLengths="15,15,5"
		hyperLinkdField="electricity_id" primaryKeys="electricity_id"
		actionName="ElectricityChargesAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>