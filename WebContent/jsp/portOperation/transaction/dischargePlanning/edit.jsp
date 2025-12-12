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
<s:form action="DischargePlanningAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.stopln_document_number" />
	<s:hidden name="bean.stopln_amendment_number" />
	<s:hidden name="bean.record_type" />
	<s:hidden name="bean.stopln_closure" />
	<s:hidden name="bean.stopln_activity" />
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Discharge Planning Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:240px;overflow:auto">
		<H2>Header</H2>
	
		<table>
		   
		<tr>
			<td width="150" height="10"><g:Fieldlabel text="VCN" isRequired="true" /></td>
			<td width="350" height="10">
			<s:fielderror fieldName="bean.vcn" /> 
			<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
						
               <!-- g:Lookup
 					lookupID="lookup_vcn" 
					fieldNames="calinv_vcn,call_sign,imo_number,voyage_number,vessel_name"
					columnNames="CalInv_VCN,Call Sign,IMO Number,Voyage Number,Vessel Name" 
					textFieldNames="bean.vcn,bean.call_sign_vessel_code,bean.imo_no,bean.voyage_number"
					actionName="StowagePlanningAction.action"
					task="lookUpVcn" 
					lookupTitle="VCN" 
					height="200"
					width="420" /--> 
			</td>
	
			<td><g:Fieldlabel text="IMO Number" isRequired="true" /></td>
			<td><s:fielderror fieldName="bean.imo_no" /> 
			    <s:textfield name="bean.imo_no" size="20" readonly="true" cssClass="readOnlyTextBox" /></td>
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Call Sign" isRequired="true" /></td>
			<td><s:fielderror fieldName="bean.call_sign_vessel_code" /> 
			    <s:textfield name="bean.call_sign_vessel_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox" />
			</td>
						
			<td><g:Fieldlabel text="Voyage Number" isRequired="true" />
			</td>
			<td><s:fielderror fieldName="bean.voyage_number" /> 
			    <s:textfield name="bean.voyage_number" size="20"
					maxlength="10" readonly="true" cssClass="readOnlyTextBox" /></td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Status Flag" isRequired="false" /></td>
			<td>
			    <s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" id="statusId"
				/>
			</td>
		</tr>
		</table>	
	</div>
	<!-- *** Discharge Planning Header Tab Ends Here *** -->
	
	<!-- *** Discharge Planning Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:380px;overflow: auto;" >
	<H2>Discharge Plan</H2>
	<table>
		
		<s:hidden name="detailBean.dtl_sl_number"/>	        
		<s:hidden name="detailBean.stopln_document_number"/>
		<s:hidden name="detailBean.stopln_amendment_number" /> 
		
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="detailBean.created_by" />
		<s:hidden name="detailBean.created_on" />
		
		<tr>	
			<td><g:Fieldlabel text="Equipment Status" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.equipment_status" />
				<s:textfield name="detailBean.equipment_status" size="25" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td width="100"><g:Fieldlabel text="Container Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.container_number" />
				<s:textfield name="detailBean.container_number" size="20" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Bill Of Lading Number/Shipping Bill Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.bl_sb_no" />
				<s:textfield name="detailBean.bl_sb_no" size="20" maxlength="7" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Vessel Bay" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.vessel_bay" />
				<s:textfield name="detailBean.vessel_bay" size="15" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Vessel Row" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.vessel_row" />
				<s:textfield name="detailBean.vessel_row" size="15" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td><g:Fieldlabel text="Vessel Tier" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.vessel_tier" />
				<s:textfield name="detailBean.vessel_tier" size="15" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>			
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Vessel Sub Tier" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.vessel_sub_tier" />
				<s:textfield name="detailBean.vessel_sub_tier" size="15" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td><g:Fieldlabel text="Deck Hold Indicator" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.deck_hold_indicator" />
				<s:textfield name="detailBean.deck_hold_indicator" size="10" maxlength="1" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Discharge hook Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.discharge_hook_no" />
				<s:textfield name="detailBean.discharge_hook_no" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			
			<td><g:Fieldlabel text="Load Hook Number" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="detailBean.load_hook_no" />
				<s:textfield name="detailBean.load_hook_no" size="10" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
		</tr>	
		<tr>
			<td><g:Fieldlabel text="Discharge Sequence" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="detailBean.discharge_sequence" />
				<s:textfield name="detailBean.discharge_sequence" size="15" maxlength="5" />
			</td>
		</tr>			
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">
		 	<!-- Commented by Soumita -->	 		
				<%-- <g:MultiEntryButton task="onOkClickForDischargePlanDtlOnEditPage" buttonId="portOperation.application.stowagePlan.ok" buttonLabel="OK" gridID="dischargePlanDtl_grid_id"/> --%>
				
			<!-- Added by Soumita -->
				<g:MultiEntryButton task="onOkClickForDischargePlanDtlOnEditPage" buttonId="portOperation.transaction.dischargePlanning.edit.save" buttonLabel="OK" gridID="dischargePlanDtl_grid_id"/>
				
			</td>
	 	</tr>	 
		</table>
		
				
		<g:Grid tableLabel="Discharge Planning Detail List"
	    fieldNames="equipment_status,container_number,bl_sb_no,vessel_bay,vessel_row,vessel_tier,vessel_sub_tier,deck_hold_indicator,discharge_hook_no,load_hook_no,discharge_sequence"
		columnNames="Equipment Status,Container Number,Bill of Lading Number / Shipping BillNumber,Vessel Bay,Vessel Row,Vessel Tier,Vessel Sub Tier,Deck Hold Indicator,Discharge hook Number,Load Hook Number,Discharge Sequence"
		columnLengths="9,9,9,9,9,9,9,9,9,9,9"
		hyperLinkdField="equipment_status" 
		primaryKeys="stopln_document_number,stopln_amendment_number,dtl_sl_number"
		actionName="DischargePlanningAction.action" 
		task="onGridClickForDischargePlanOnEditPage" 
		gridID="dischargePlanDtl_grid_id"            
        tableHeightInPx="160"        
        
		deleteLink="DischargePlanningAction.action"
		deleteLinkTask="onGridDeleteClickForDischargePlan"
		deleteLinkToolTip="Click to Delete this Discharge Planning Details"
		deleteLinkConfirmationMsg="Are You Sure To Delete Parmanently ?"
		/>
		</div>
		<!-- *** Discharge Planning Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.dischargePlanning.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Discharge Planning Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
<script type="text/javascript">
statusView();
function statusView() 
{
	var elem1 = document.getElementById("statusId");
	elem1.disabled = true;
}
</script>
</body>
</html>
