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
	
	<s:form action="AssessmentAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<s:hidden name="dtlBean.rental_hazardous_amt" />	
		<s:hidden name="dtlBean.handling_hazardous_amt" />	
		<s:hidden name="dtlBean.transhipment_charge" />	
		<table>			
			<!-- R1 Start -->
			<tr>
			<td width="200"><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.agent_name" /> 
					<s:textfield name="bean.agent_name" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="agent_name_id"/>
					<s:hidden name="bean.agent_cd" id="agent_cd_id"/>
					<g:Lookup lookupID="lookup_Agent"	
									fieldNames="agent_name,agent_cd"
									columnNames="Agent,Agent Code"
									textFieldNames="bean.agent_name,bean.agent_cd"
									actionName="AssessmentAction.action" task="lookupAgent"
									lookupTitle="Agent" height="300" width="400" />
			   </td>
			   
			   <td ><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox" id="vcn_id"/>
					<g:Lookup lookupID="lookup_VCN"
									fieldNames="vcn,vessel_number,vessel_name"
									columnNames="VCN,Vessel Number,Vessel Name"
									textFieldNames="bean.vcn,bean.vessel_number,bean.vessel_name"
									actionName="AssessmentAction.action" task="lookupVCN"
									lookupTitle="VCN" height="300" width="400" 
									paramFieldNames="Agent"
					     			paramLists="bean.agent_cd"
					     			/>
			   </td>
			
			</tr>
			<tr>
			<td><g:Fieldlabel text="Container" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.container_no" /> 
					<s:textfield name="bean.container_no" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="container_id"/>
					<s:hidden name="bean.cont_log_srlno"/>
					<s:hidden name="bean.log_sheet_no"/>
					<s:hidden name="dtlBean.container_length_in_foot"/>
					<s:hidden name="dtlBean.h_to_origin"/>
					<s:hidden name="is_assest"/>
					<g:Lookup lookupID="lookup_container"	
									fieldNames="container_no,is_assest,cont_log_srlno,log_sheet_no,container_length_in_foot,in_date_time_s,out_date_time_s,hazardous,hazardous,rental_hazardous_amt,handling_hazardous_amt,transhipment_charge"
									columnNames="Container No.,Endorsement Status,Container Log SrlNo.,Log Sheet No.,Container size(foot)"
									textFieldNames="bean.container_no,is_assest,bean.cont_log_srlno,bean.log_sheet_no,dtlBean.container_length_in_foot,dtlBean.in_date_time_s,dtlBean.out_date_time_s,rental_hazardous,handling_hazardous,dtlBean.rental_hazardous_amt,dtlBean.handling_hazardous_amt,dtlBean.transhipment_charge"
									actionName="AssessmentAction.action" task="lookupContainer"
									lookupTitle="Container" height="300" width="800" 
									paramFieldNames="Agent,VCN"
									paramLists="bean.agent_cd,bean.vcn"
									/>
			   </td>
			   
			   <td><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td>
							<s:fielderror fieldName="dtlBean.location_name" />										
							<s:textfield name="dtlBean.location_name" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="dtlBean.location_cd"/>										
							<g:Lookup 
								  lookupID="Location"
						          fieldNames="location_name,location_cd"
								  columnNames="Location Name,LOcation Code"
							      textFieldNames="dtlBean.location_name,dtlBean.location_cd"
							      actionName="AssessmentAction.action" task="lookupLocation" 
								  lookupTitle="Location"
							      height="250"
							      width="270"											     
							/>				
				 </td>
				 </tr>
				 
				 <tr>
			   <td>  <g:Fieldlabel text="Vessel&nbsp;Number" isRequired="false" /></td>
			<td> 
			<s:fielderror fieldName="bean.vessel_number" /> 
			<s:textfield name="bean.vessel_number" readonly="true" id="vessel_number_id" cssClass="readOnlyTextBox" size="20"/>
			</td>
			
				
			  	<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			
				<td> 
				<s:fielderror fieldName="bean.vessel_name" /> 
				<s:textfield name="bean.vessel_name" readonly="true" id="vessel_name_id"  cssClass="readOnlyTextBox" size="20"/>
				</td>
			</tr>
			
			<tr>
				<td><b><g:Fieldlabel text="Services to be consumed" isRequired="false" /></b></td>
				
			</tr>
			<tr></tr>
			<tr>
				<td><g:Fieldlabel text="Rental Actual&nbsp;Date&nbsp;In" isRequired="false" /></td>
				<td><s:textfield name="dtlBean.in_date_time_s" size="20"  readonly="true"  cssClass="readOnlyTextBox" /></td>
				 
				<td><g:Fieldlabel text="Actual&nbsp;Date&nbsp;Out" isRequired="false" /></td>
				<td><s:textfield name="dtlBean.out_date_time_s" size="20"  readonly="true"  cssClass="readOnlyTextBox" /></td>
				
				<td><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
			   	<td><s:textfield name="rental_hazardous" size="5" readonly="true"  cssClass="readOnlyTextBox"/></td>
			</tr>
			
			<tr>
			
			 <td><g:Fieldlabel text="Handling (with equipment)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.h_service_id" /> 
					<s:textfield name="dtlBean.h_service_id" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="handling_id"/>
					<s:hidden name="dtlBean.h_currency" id=""/>
					<s:hidden name="dtlBean.h_service_charges" id=""/>
					<s:hidden name="dtlBean.h_loading_status" id=""/>
					<s:hidden name="dtlBean.h_origin" id=""/>
					<s:hidden name="dtlBean.h_to_origin" id=""/>
					<s:hidden name="dtlBean.h_hazardous" id=""/>
					<s:hidden name="dtlBean.h_operations" id=""/>
					<g:Lookup lookupID="lookup_handling"	
									fieldNames="handling_id,rate,currency,loading_status,origin,operations"
									columnNames="Handling Id,Rate,Currency,Loaded,Origin,Operations"
									textFieldNames="dtlBean.h_service_id,dtlBean.h_service_charges,dtlBean.h_currency,dtlBean.h_loading_status,dtlBean.h_origin,dtlBean.h_operations"
									actionName="AssessmentAction.action" task="lookupHandling"
									lookupTitle="Handling" height="350" width="450"
									paramFieldNames="vcn,Container_no"
									paramLists="bean.vcn,bean.container_no"
					/>
			   </td>
			  
			    <td><g:Fieldlabel text="Handling Date" isRequired="false" /></td>
			   <td><s:fielderror fieldName="service_consumed_date_handling" />
								<s:textfield name="service_consumed_date_handling"
									readonly="true" cssClass="readOnlyTextBox"/> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'service_consumed_date_handling',true,'dd-mm-yyyy')">
				</td>
			   
			   
			   <td><g:Fieldlabel text="Hazardous" isRequired="false" /></td>
			   <td><s:textfield name="handling_hazardous" size="5" readonly="true"  cssClass="readOnlyTextBox"/></td>
			  
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Wharfage" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.w_service_id" /> 
					<s:textfield name="dtlBean.w_service_id" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="wharfage_id"/>
					<s:hidden name="dtlBean.w_currency" id=""/>
					<s:hidden name="dtlBean.w_service_charges" id=""/>
					<s:hidden name="dtlBean.w_zone" id=""/>
					<s:hidden name="dtlBean.w_loading_status" id=""/>
					<s:hidden name="dtlBean.w_origin" id=""/>
					<g:Lookup lookupID="lookup_wharfage"	
									fieldNames="wharfage_id,rate,currency,origin,loading_status,zone"
									columnNames="Wharfage Id,Rate,Currency,Origin,Loaded,Zone"
									textFieldNames="dtlBean.w_service_id,dtlBean.w_service_charges,dtlBean.w_currency,dtlBean.w_origin,dtlBean.w_loading_status,dtlBean.w_zone"
									actionName="AssessmentAction.action" task="lookupWharfage"
									lookupTitle="Wharfage" height="300" width="400"
									paramFieldNames="vcn,Container_no"
									paramLists="bean.vcn,bean.container_no"
					 />
			   </td>
			   <td><g:Fieldlabel text="Wharfage Date" isRequired="false" /></td>
			   <td><s:fielderror fieldName="service_consumed_date_wharfage" />
								<s:textfield name="service_consumed_date_wharfage"
									readonly="true" cssClass="readOnlyTextBox"/> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'service_consumed_date_wharfage',true,'dd-mm-yyyy')">
				</td>
			   </tr>
			   <tr>
			   <td><g:Fieldlabel text="Electricty" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.e_service_id" /> 
					<s:textfield name="dtlBean.e_service_id" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="electricty_id"/>
					<s:hidden name="dtlBean.e_currency" id=""/>
					<s:hidden name="dtlBean.e_service_charges" id=""/>
					<s:hidden name="dtlBean.e_loading_status" id=""/>
					<g:Lookup lookupID="lookup_electricty"	
									fieldNames="electricity_id,rate,currency,loading_status"
									columnNames="Electricty Id,Rate,Currency,loaded"
									textFieldNames="dtlBean.e_service_id,dtlBean.e_service_charges,dtlBean.e_currency,dtlBean.e_loading_status"
									actionName="AssessmentAction.action" task="lookupElectricty"
									lookupTitle="Electricty" height="300" width="400"
									paramFieldNames="Container"
									paramLists="dtlBean.container_length_in_foot"
									 />
									
									 
			   </td>
			   
			    <td><g:Fieldlabel text="Electricty Date" isRequired="false" /></td>
			   <td><s:fielderror fieldName="service_consumed_date_electricty" />
								<s:textfield name="service_consumed_date_electricty"
									readonly="true" cssClass="readOnlyTextBox"/> <input
								type=button class=calB
								onclick="g_Calendar.show(event,'service_consumed_date_electricty',true,'dd-mm-yyyy')">
				</td>
			   
			   
			   <td>
			   <g:Fieldlabel text="In Hours" isRequired="false" /></td>
			<td> 
			<s:fielderror fieldName="dtlBean.hours" /> 
			<s:textfield name="dtlBean.hours" size="5"  maxlength="4" id="hours_id"/></td>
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
					
					<g:Lookup 
						  lookupID="lookUpPaymentMode"
				          fieldNames="descript,short_name"
						  columnNames="Payment"
					      textFieldNames="bean.payment_mode_desc,bean.payment_mode"
					      actionName="PortAssessmentAction.action" 
					      task="lookUpPaymentMode" 
						  lookupTitle="Payment Mode"
						  height="200"
					      width="150"
					/>
				</td>
			</tr>
			
			</table>
			
			
					<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton  task="onOkClickForServiceAdd" buttonId="containerOperations.transaction.assessment.ok" buttonLabel="OK" gridID="detailGrid" />
								</td>
						 	</tr>	 
					</table>
					
					<g:Grid tableLabel="Services Selected:"
					detailLinkAccessID="containerOperations.transaction.assessment.hyperlink"
						gridID="detailGrid"
						fieldNames="srl_no,transaction_type_id,container_length_in_foot,service_charge,currency,hours,rental_hazardous_amt,transhipment_charge"
						columnNames="Sl. No.,Service Id,Container size,Service Charge,Currency,Hours,Hazardous %,Transhipment %"
						columnLengths="5,15,15,15,15,10,10,10,10,5"
						 hyperLinkdField="" primaryKeys="srl_no" 
						tableHeightInPx="200"
						actionName="AssessmentAction.action" task="editDetailGridDataBeforeAdd"
						
						
						
							deleteLink="AssessmentAction.action"
							deleteLinkTask="onGridDelete"
							deleteLinkToolTip="Click to Delete this Service"
							deleteLinkConfirmationMsg="Are you sure to delete?"
							tableHeightInPx="170"
									
						 />
						 
			
			
			<!-- R1 End -->
			<table width="100%">
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.report.incident.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			</table>
		<br>
	</s:form>
	<s:form name="header" action="AssessmentAction" method="POST">
<s:hidden name="task" value="onChangeAgent" />
<s:hidden name="pk" id=""/>
<s:hidden name="lpk" value="" />
<s:hidden name="agent_cd"  id="agent_cd_f1" />
<s:hidden name="agent_name"  id="agent_name_f1" />
</s:form>
	
		
	<table width="100%">
		<tr>
			<td width="350" align="right"/>
			<td align="right">	          
				<g:QuickLink text="Back to Endorsement Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
<script>

function afterLookup(lookupID)
{ 
	
	if(lookupID=='lookup_Agent')
		{
		
		document.getElementById("vcn_id").value='';
		document.getElementById("container_id").value='';
		document.getElementById("rental_id").value='';
		document.getElementById("handling_id").value='';
		document.getElementById("wharfage_id").value='';
		document.getElementById("electricty_id").value='';
		document.getElementById("tot_ass_amt_id").value='';
		document.getElementById("hours_id").value='';
		document.getElementById("vessel_number_id").value='';
		document.getElementById("vessel_name_id").value='';
		
		document.getElementById("agent_cd_f1").value=document.getElementById("agent_cd_id").value;
		document.getElementById("agent_name_f1").value=document.getElementById("agent_name_id").value;
		document.forms[1].submit(); 
		}
	 
	 if(lookupID=='lookup_VCN')
		{	
		 document.getElementById("hours_id").disabled=true;
		
			document.getElementById("container_id").value='';
			document.getElementById("rental_id").value='';
			document.getElementById("handling_id").value='';
			document.getElementById("wharfage_id").value='';
			document.getElementById("electricty_id").value='';
			document.getElementById("tot_ass_amt_id").value='';
			document.getElementById("hours_id").value='';
		}
		 if(lookupID=='lookup_container')
		{
			
				document.getElementById("rental_id").value='';
				document.getElementById("handling_id").value='';
				document.getElementById("wharfage_id").value='';
				document.getElementById("electricty_id").value='';
				document.getElementById("tot_ass_amt_id").value='';
				document.getElementById("hours_id").value='';
		
		}
		 if(lookupID=='lookup_rantal')
			{

				
				
			
			}
		 if(lookupID=='lookup_handling')
			{
			 
			
			}
		 if(lookupID=='lookup_wharfage')
			{
			
			}
		 if(lookupID=='lookup_electricty')
			{
			 var eid=document.getElementById("electricty_id").value;
			 if(eid.length>0)
			 document.getElementById("hours_id").disabled=false;
			
			}
 

}

</script>