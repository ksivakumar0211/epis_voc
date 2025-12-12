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
	<s:form action="RentClosingReportAction" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.rent_close_appl_id" />
		    <s:hidden name="bean.close_appl_date" />
		    <s:hidden name="bean.zone_id" />	
		    <s:hidden name="bean.approved_reject_on" />
		    <s:hidden name="bean.approved_reject_by" />	
		    <s:hidden name="bean.pay_Flag" />
		    <!-- PK Filed (Hidden) - End -->
			 <!-- R1 Start -->
			<tr>
				<td nowrap="nowrap"><g:Fieldlabel text="Rent Order No." /></td>
				<td>
					<s:fielderror fieldName="bean.equip_rent_order_no" /> 
					<s:textfield name="bean.equip_rent_order_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> 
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
			<!-- R2 End -->				
			<!-- R3 Start -->
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Effective Closing Date" /></td>
				<td>
					<s:fielderror fieldName="bean.effective_closing_date_s" /> 
					<s:textfield name="bean.effective_closing_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
				</td>			   
				<td><g:Fieldlabel text="Reject Reason" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.rejection_reason" />
					<s:textarea name="bean.rejection_reason" rows="2" cols="25" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- R3 End -->	
			<!-- R4 Start -->
			<tr>			    			   
				<td nowrap="nowrap"><g:Fieldlabel text="Status" /></td>
				<td>
				    <s:fielderror fieldName="bean.statusDesc" /> 
					<s:textfield name="bean.statusDesc" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox" /> 
					<s:hidden name="bean.status" />
				</td>
				<td><g:Fieldlabel text="Rent Close Date" /></td>
				<td>
					<s:fielderror fieldName="bean.rent_close_date_s" /> 
				    <s:textfield name="bean.rent_close_date_s" size="17" maxlength="17" readonly="true" cssClass="readOnlyTextBox" /> 
				    <input type=button class=calB onclick="g_Calendar.show(event,'bean.rent_close_date_s',false,'dd-mm-yyyy')">
				</td>				
			</tr>
			<!-- R4 End -->	
			<!-- R5 Start -->
			<tr>	
			    <td>	
			     <div id='magicDiv_payFlag_div_R1_magicDiv_payFlag_div_P1' style='display:none'>			    
			     	<g:Fieldlabel text="Payment Status" />	
			     </div>		   
			    </td>
				<td>
				   <div id='magicDiv_payFlag_div_R2_magicDiv_payFlag_div_P2' style='display:none'>				  
						<s:fielderror fieldName="bean.payFlagDesc" /> 
						<s:textfield name="bean.payFlagDesc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
					</div>					
				</td>
			    <td nowrap="nowrap">
				    <div id='magicDiv_payFlag_div_R3_magicDiv_payFlag_div_P3' style='display:none'>			    
				     <g:Fieldlabel text="Bank Transaction Done" />	
				    </div>			    
			    </td>
				<td>
				  <div id='magicDiv_payFlag_div_R4_magicDiv_payFlag_div_P4' style='display:none'>					   
					<s:select name="bean.bank_flag" label="BankFlag"
						list="bankFlagDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				 </div>		
				</td>			    	
			</tr>
			<!-- R5 End -->	
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="equipment.transaction.rentClosingReport.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Rent Closing Show" task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script>
magicDiv("bean.pay_Flag",false,"N","payFlag_div");
	
	</script>
</html>