<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
<s:form name="Header1" action="AssessmentAction" method="POST">
<s:hidden name="task" value="editSave" />
<s:hidden name="pk" value="" />
<s:hidden name="lpk" value="" />
<s:hidden name="mver" id="mver_id"/>
		<div align="center">
			<div align="left" style="width: 99%;" id="tabberidx" >
				
				<div class="tabbertab" id="detailEditTab" style="height: 400px; overflow: auto; ">
					<table>		
					
					<tr>
					<td><g:Fieldlabel text="No" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.assessment_no" /> 
					<s:textfield name="bean.assessment_no" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="agent_name_id"/>
			   </td>
					
					</tr>	
			<!-- R1 Start -->
			<tr>
			<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_name" /> 
					<s:textfield name="bean.agent_name" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="agent_name_id"/>
					<s:hidden name="bean.agent_cd" id="agent_cd_id"/>
			   </td>
			   <td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox" id="vcn_id"/>
			   </td>
			</tr>
			<tr>
			
				
			  <td>  <g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
			<td> 
			<s:fielderror fieldName="bean.vessel_number" /> 
			<s:textfield name="bean.vessel_number" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			
			  <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			
			<td> 
			<s:fielderror fieldName="bean.vessel_name" /> 
			<s:textfield name="bean.vessel_name" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			   
			
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Container" isRequired="false" /></td>
			<td>
					<s:fielderror fieldName="bean.container_no" /> 
					<s:textfield name="bean.container_no" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="container_id"/>
					<s:hidden name="bean.cont_log_srlno"/>
					<s:hidden name="bean.log_sheet_no"/>
					<s:hidden name="dtlBean.container_length_in_foot"/>
			   </td>
			
			
			
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Total&nbsp;Amount" isRequired="false" /></td>
			<td> <s:textfield name="bean.total_assessment_amount" size="20"    readonly="true"  cssClass="readOnlyTextBox" id="tot_ass_amt_id"/></td>
			<td><g:Fieldlabel text="Service Tax" isRequired="false" /></td>
			<td> <s:textfield name="bean.service_tax_amt" size="20"    readonly="true"  cssClass="readOnlyTextBox" id="tot_ass_amt_id"/></td>
			</tr>
			<tr>
			<td><g:Fieldlabel text="TDS Amount" isRequired="false" /></td>
			<td> <s:textfield name="bean.less_tds_amt" size="20"    readonly="true"  cssClass="readOnlyTextBox" id="tot_ass_amt_id"/></td>
			<td><g:Fieldlabel text="Grand Total" isRequired="false" /></td>
			<td> <s:textfield name="bean.grand_amt" size="20"    readonly="true"  cssClass="readOnlyTextBox" id="tot_ass_amt_id"/></td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.payment_mode_desc" /> 
					<s:textfield name="bean.payment_mode_desc" size="10" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.payment_mode" />
					
					
				</td>
			</tr>
			
			</table>
					
	<g:PopupMessage height="100" width="40" top="70" left="140" />
	<jsp:include page="/jsp/common/footer.jsp" />
				
					<g:Grid tableLabel="Services Selected:"
					detailLinkAccessID="containerOperations.transaction.assessment.hyperlink"
						gridID="detailGridEdit"
						fieldNames="cfs_no,transaction_type_id,container_length_in_foot,service_charge,currency,hours"
						columnNames="CFS No.,Service Id,Container size(Foot),Service Charge,Currency,Hours"
						columnLengths="15,15,15,15,15,15"
						 hyperLinkdField="" primaryKeys="srl_no" 
						tableHeightInPx="200"
						actionName="AssessmentAction.action" task="editDetailGridDataBeforeAdd"
						 />
				
				</div>

			</div>
		</div>
		<%-- <table width="100%">
			<tr>
				<td align="right"><g:SubmitButton
						buttonId="vessel.transaction.servicePlan.waterSupply.edit.save"
						buttonLabel="Save" /></td>
			</tr>
		</table> --%>
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Endorsement Show"
						task="show" /></td>
			</tr>
		</table>
	 </s:form>
</body>


</html>

