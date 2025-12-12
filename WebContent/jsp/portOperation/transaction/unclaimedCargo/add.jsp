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
	<s:form action="UnclaimedCargoAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>	
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="IA/EA No" isRequired="false" /></td>
				<td width="290">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="30" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					
				<g:Lookup 
						  lookupID="lookupIaEaNo"
				          fieldNames="ia_ea_no,item_no,vcn,party_name,cargo_name,quantity_weight,uom"
						  columnNames="IA/EA No,Item No,VCN,Agent,Cargo,Weight Quantity,UOM"
					      textFieldNames="bean.ia_ea_no,bean.item_no"
					      actionName="UnclaimedCargoAction.action" 
					      task="lookupIaEaNo" 
						  lookupTitle="IA/EA No"
					      height="200"
					      width="400"
				/>
				</td> 
				
		<td><g:Fieldlabel text="Item No" isRequired="false" />
				</td>
				<td width="300">
					<s:fielderror fieldName="bean.item_no" /> 
					<s:textfield name="bean.item_no" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
				</td> 
			</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		
		<td><g:Fieldlabel text="Log Sheet Id" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.logsheet_id" />
					<s:textfield name="bean.logsheet_id" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupLogSheet"
				          fieldNames="log_sheet_no,cargo_log_srlno"
						  columnNames="Log Sheet Id,Cargo Log Sheet Srl No"
					      textFieldNames="bean.logsheet_id,bean.cargo_log_srlno"
					      actionName="UnclaimedCargoAction.action" 
					      task="lookupLogSheet" 
						  lookupTitle="Log Sheet"
					      height="200"
					      width="400"
					/>				
					</td>
					
					<td><g:Fieldlabel text="Cargo Log Srl No" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.cargo_log_srlno" /> 
					<s:textfield name="bean.cargo_log_srlno" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
		
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Cargo&nbsp;Admission&nbsp;Chit No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_admision_doc_no" /> 
					<s:textfield name="bean.cargo_admision_doc_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
					<g:Lookup 
						  lookupID="lookupCargoAdmission"
				          fieldNames="cargo_admision_doc_no,dc_time,dc_qty,party_name,cargo_name,uom"
						  columnNames="Cargo Admission Chit No,Admission Time,Admission Quantity,Party Name,Cargo Name,UOM"
					      textFieldNames="bean.cargo_admision_doc_no"
					      actionName="UnclaimedCargoAction.action" 
					      task="lookupCargoAdmission" 
						  lookupTitle="Cargo Admission"
					      height="300"
					      width="650"
					/>	
				</td>
			
				
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
			<tr>
			<td><g:Fieldlabel text="Unclaimed From" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.unclaimed_from_s" /> 
					<s:textfield name="bean.unclaimed_from_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.unclaimed_from_s',true,'dd-mm-yyyy')" >		
				</td> 
			<td><g:Fieldlabel text="Unclaimed Upto" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.unclaimed_upto_s" /> 
					<s:textfield name="bean.unclaimed_upto_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
				    <!-- <input type=button class=calB id="unclaimedDateID" onclick="unclaimedDate;" /> -->
				    <input type=button class=calB id="unclaimedDateID" onclick="g_Calendar.show(event,'bean.unclaimed_upto_s',true,'dd-mm-yyyy')"> 
				</td> 
			
				</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
			<tr>
			<td><g:Fieldlabel text="Billing Agent" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.billingAgentNm" />
				<s:textfield name="bean.billingAgentNm" size="35" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.billing_agent_cd" />
				<g:Lookup 
						  lookupID="lookupAgentForBilling"
				          fieldNames="agent_nm,party_cd,active_flag"
						  columnNames="Billing Agent Name,Party Code,Active"
					      textFieldNames="bean.billingAgentNm,bean.billing_agent_cd"
					      actionName="UnclaimedCargoAction.action" 
					      task="lookupAgent" 
						  lookupTitle="Billing Agent"
					      height="200"
					      width="400"
				/>
				</td>
				<td><g:Fieldlabel text="Paying Agent" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.payingAgentNm" />
				<s:textfield name="bean.payingAgentNm" size="35" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.paying_agent_cd" />
				<g:Lookup 
						  lookupID="lookupAgentForPaying"
				          fieldNames="agent_nm,party_cd,active_flag"
						  columnNames="Paying Agent Name,Party Code,Active"
					      textFieldNames="bean.payingAgentNm,bean.paying_agent_cd"
					      actionName="UnclaimedCargoAction.action" 
					      task="lookupAgent" 
						  lookupTitle="Paying Agent"
					      height="200"
					      width="400"
				/>
				</td>
				</tr>
				<!-- R5 End -->
				
				<!-- R6 Start -->
				<tr>
				<td>
				<g:Fieldlabel text="Vessel No." isRequired="false"/></td>
				<td>
				<s:fielderror fieldName="bean.vessel_no" />
				<s:textfield name="bean.vesselName" size="35" realonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="bean.vessel_no" />
					<g:Lookup lookupID="lookupVesselNo"
					fieldNames="vessel_no,vessel_name"
					columnNames="Vessel No.,Vessel Name"
					textFieldNames="bean.vessel_no,bean.vesselName"
					actionName="UnclaimedCargoAction.action"
					task="lookupVesselNo"
					lookupTitle="Vessel No."
					height="200"
					width="400"
					/>
				</td>
				
				<td>
				<g:Fieldlabel text="Quantity" isRequired="false"/></td>
				<td>
					<s:fielderror fieldName="bean.quantity" />
					<s:textfield name="bean.quantity" size="17" cssClass="rightToLeft"/>
				</td>
				</tr>
				<!-- R6 End -->
				
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.unclaimedCargo.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Unclaimed Cargo Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Unclaimed Cargo added by this user after his/her last login"
	    fieldNames="unclaimed_id,ia_ea_no,item_no,logsheet_id,cargo_log_srlno,cargo_admision_doc_no,unclaimed_from_s,unclaimed_upto_s,unclaimedActivityDesc"
		columnNames="Unclaimed Id,IA/EA No,Item No,Log Sheet Id,Cargo Log Srl No,Cargo Admission Document No,Unclaimed From,Unclaimed Upto,Unclaimed Activity"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="unclaimed_id" 
		primaryKeys="unclaimed_id"
		tableHeightInPx="300"
		actionName="UnclaimedCargoAction.action" task="edit"
		
		deleteLinkAccessID="portOperation.transaction.unclaimedCargo.delete"
		deleteLink="UnclaimedCargoAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
unclaimedDate();
function unclaimedDate()
{
    var date=new Date();
	var month=date.getMonth()+1;
	var day=date.getDate();
	var year=date.getFullYear();
	var today=day+"-"+month+"-"+year;

	var elem = document.getElementById("unclaimedDateID");
		document.forms[0].elements['bean.unclaimed_upto_s'].value=today;
		document.forms[0].elements['bean.unclaimed_upto_s'].readOnly=true;
		document.forms[0].elements['bean.unclaimed_upto_s'].className ='readOnlyTextBox';
		elem.disabled = true;
}	
</script>	
</body>
</html>