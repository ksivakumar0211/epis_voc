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
	<s:form action="DemandNoteGenarationAction" method="POST">
	
		<s:hidden name="task" value="individualSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>		
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Generation Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="generation_date_s" /> 
					<s:textfield name="generation_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'generation_date_s',false,'dd-mm-yyyy')">
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Rent Order No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="rentOrderNo" />
						<s:textfield name="rentOrderNo" size="25" readonly="true" cssClass="readOnlyTextBox" />	
						<g:Lookup 
						  lookupID="lookup_rentOrderNo"
				          fieldNames="equip_rent_order_no,agent_nm,equip_rent_appl_id"
						  columnNames="Rent Order No,Agent,Application Id"
					      textFieldNames="rentOrderNo,agent,applicationId"
					      actionName="DemandNoteGenarationAction.action" task="lookupRentOrderNo" 
						  lookupTitle="Rent Order No"
					      height="200"
					      width="500"
						/>
					</td>				
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Agent" /></td>
				<td width="300">
					<s:fielderror fieldName="agent" />
					<s:textfield name="agent" size="25" readonly="true" cssClass="readOnlyTextBox" />	
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Application Id" /></td>
				<td>
					<s:fielderror fieldName="applicationId" /> 
					<s:textfield name="applicationId" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
			</tr>
			<!-- R2 End -->	
							
			<tr>
				<td colspan="2" align="right">
					<g:SubmitButton buttonId="equipment.transaction.demandNoteGenaration.individual.generate" buttonLabel="Generate" />
				</td>
				<td colspan="2" align="left">
					<g:SubmitButton buttonId="equipment.transaction.demandNoteGenaration.individual.report" buttonLabel="Show Report" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">  
			</td>
		</tr>
	</table>	
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

</html>