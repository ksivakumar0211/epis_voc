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
	<s:form action="EquipRentClosingApplAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />

		<table>
		    <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Rent Order No." isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.equip_rent_order_no" /> 
					<s:textfield name="bean.equip_rent_order_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
						  lookupID="lookup_rentOrderNo"
				          fieldNames="equip_rent_order_no,rent_order_srl_no,agent_nm,stevedor_agent"
						  columnNames="Rent Order No,Rent Order Srl. No,Agent"
					      textFieldNames="bean.equip_rent_order_no,bean.rent_order_srl_no,bean.stevedor_agent_name,bean.stevedor_agent"
					      actionName="EquipRentClosingApplAction.action" task="lookupRentOrderNo" 
						  lookupTitle="Rent Order No"
					      height="200"
					      width="230"
					/>
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Rent Order Srl. No." /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rent_order_srl_no" /> 
					<s:textfield name="bean.rent_order_srl_no"  size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" />
				</td>				
			</tr>
			<!-- R1 End -->	
			<!-- R2 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Applicant Name" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.applicant_name" /> 
					<s:textfield name="bean.applicant_name" size="40" maxlength="100" /> 
				</td>	
				<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.stevedor_agent_name" /> 
					<s:textfield name="bean.stevedor_agent_name"  readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.stevedor_agent" />
				</td>				
			</tr>
			<!-- R2 End -->				
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Effective Closing Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.effective_closing_date_s" /> 
					<s:textfield name="bean.effective_closing_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.effective_closing_date_s',true,'dd-mm-yyyy')">						
				</td>			   
				<td nowrap="nowrap"><g:Fieldlabel text="Status" /></td>
				<td>
					<s:select name="bean.status" label="Status"
						list="statusDesc" listKey="key" listValue="value" headerKey="D"
					/>
				</td>
			</tr>
			<!-- R3 End -->						
			<tr>
				<td colspan="4" align="right">
				  <g:SubmitButton	buttonId="equipment.application.equipRentClosingAppl.add.save" buttonLabel="Save" />
				</td>
			</tr>

		</table>
		<br>
	</s:form>

	<table width="100%">
		<tr>
			<td align="right">
			  <g:QuickLink text="Back to Rent Closing Application Show"	task="show" />
			</td>
		</tr>
	</table>

	<g:Grid
		tableLabel="Rent Closing Application added by this user after his/her last login"
		fieldNames="close_appl_date_s,equip_rent_order_no,rent_order_srl_no,applicant_name,statusDesc"
	    columnNames="Closing Application Date,Equipment Rent Order No.,Rent Order Srl. No.,Applicant Name,Status"
	    columnLengths="15,20,20,20,10,10,5"
		hyperLinkdField="close_appl_date_s"	primaryKeys="rent_close_appl_id,status" 
		actionName="EquipRentClosingApplAction.action"	task="edit" />
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>