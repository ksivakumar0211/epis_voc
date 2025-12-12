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
	<s:form action="EquipmentRentApprovalAction" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />	
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.equip_rent_appl_id" />
		    <s:hidden name="bean.appl_date" />
		    <s:hidden name="bean.zone_id" />
		    <s:hidden name="bean.approved_reject_by" />
		    <s:hidden name="bean.approved_reject_on" />		
		    <!-- PK Filed (Hidden) - End -->
			<!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Applicant Name" /></td>
				<td>
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="40" maxlength="100" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.stevedor_agent_name" /> 
					<s:textfield name="bean.stevedor_agent_name"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.stevedor_agent" />	
					</td>				
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Equipment Type" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.equipTypeDesc" />
					<s:textfield name="bean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
					<s:hidden name="bean.equip_type_cd"/>
				</td>
			<td nowrap="nowrap"><g:Fieldlabel text="No of Equipment" /></td>
			<td>
				<s:fielderror fieldName="bean.no_of_equip_req" /> 
				<s:textfield name="bean.no_of_equip_req" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>				
			</tr>
			<!-- R2 End -->			
			
			<!-- R3 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Rent Start Date" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_start_date_s" /> 
					<s:textfield name="bean.rent_start_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 											
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Rent End Date" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_end_date_s" /> 
					<s:textfield name="bean.rent_end_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
				</td>	
			</tr>
			<!-- R3 End -->
			
			<!-- R4 Start -->
			<tr>
			    <td nowrap="nowrap"><g:Fieldlabel text="Port Area" /></td>
				<td>
					<s:textfield name="bean.portAreaFlagDesc"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.port_area_flag" />	
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Rental Period" /></td>
				<td>
					<s:textfield name="bean.rentalPeriodDesc"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.rental_period" />
				</td>
			</tr>
			<!-- R4 End -->	
			<!-- R5 Start -->
			<tr>			   		
				<td><g:Fieldlabel text="Reject Reason" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.rejection_reason" />
					<s:textarea name="bean.rejection_reason" rows="2" cols="25" onkeypress="return imposeTextAreaMaxLength(event, this, 400);"/>
				</td>
				<td nowrap="nowrap"><g:Fieldlabel text="Status" /></td>
				<td>
					<s:select name="bean.status" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			</tr>
			<!-- R5 End -->		
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="equipment.transaction.equipmentRentApproval.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Equipment Rent Approval Show" task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>