<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<script>
		setToOrigin();
		function setToOrigin()
		{
			var fromOrigin=document.getElementById('origin_id').value;
			document.getElementById('to_origin_id').value = fromOrigin;
		}
		
		setTranshipment(); 
		function setTranshipment()
		{
			var fromOrigin=document.getElementById('origin_id').value;
			var toOrigin=document.getElementById('to_origin_id').value;
			if(fromOrigin != toOrigin){
				document.getElementById('movement_id').value = 'T';
			}
		}
	</script>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	
	<s:form action="AdvancedContainersAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		<s:hidden name="bean.total_charges" />
		<s:hidden name="bean.barge_vcn" />
		<s:hidden name="bean.barge_equip_id" />
		<s:hidden name="bean.literage_flg" />
		<s:hidden name="bean.literage_loc" />
		<s:hidden name="bean.reffer_cont_flg" />
		<s:hidden name="bean.cont_of_oth_port" />
		<s:hidden name="bean.remarks" />
		
 	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Container&nbsp;Log&nbsp;Srl&nbsp;No" isRequired="true" /></td>
				<td width="350">
						<s:textfield name="bean.cont_log_srlno" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Log Sheet No" isRequired="true" /></td>
				<td width="350">
						<s:textfield name="bean.log_sheet_no" size="25" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
						
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Container&nbsp;No" isRequired="true" /></td>
				<td>
					<s:textfield name="bean.container_no" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Container&nbsp;ISO&nbsp;Code" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.container_iso_code" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
				</td>
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Container&nbsp;size&nbsp;in&nbsp;foot" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.container_length_in_foot" label="Container size (in foot)"
								list="containerLengthList" listKey="key" listValue="value" 
								
						/>
				</td>
				<td><g:Fieldlabel text="Container type" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.container_type" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="SICAL" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.psa_sical" label="SICAL"
								list="noYesList" listKey="key" listValue="value" 
								
						/>
				</td>
				
				<td><g:Fieldlabel text="ADO Available" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.ado_available" /> 
						<s:select name="bean.ado_available" label="ADO Available"
								list="yesNoList" listKey="key" listValue="value" 
								headerKey="" headerValue="Select" 
						/>
				</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<!-- commented by Soumita <s:fielderror fieldName="bean.vcn" /> -->
					<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
					<!-- <g:Lookup lookupID="lookup_VCN"	fieldNames="calinv_vcn,agentName,agent_code"
									columnNames="VCN,Agent"
									textFieldNames="bean.vcn,bean.agent_name,bean.agent_cd"
									actionName="ChangeETAAction.action" task="getAllActiveVesselNumber"
									lookupTitle="VCN" height="300" width="400" /> -->
				</td>
				<td><g:Fieldlabel text="Agent/MLO/Line No." isRequired="false" /></td>
				
						<td width="300px">
					    <s:fielderror fieldName="bean.agent_name" /> 
						<s:textfield name="bean.agent_name" size="35" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_cd" />  
						<g:Lookup 
							  lookupID="lookupAgent"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Agent Name,Agent Code"
						      textFieldNames="bean.agent_name,bean.agent_cd"
						      actionName="AdvancedContainersAction.action" 
						      task="lookupAgent" 
							  lookupTitle="Agent"
						      height="200"
						      width="350"
						      />
					</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Gross Weight" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.gross_weight" size="20" maxlength="20" readonly="false" />
				</td>
				<td><g:Fieldlabel text="Tare Weight" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.tare_weight" size="20" maxlength="20" readonly="false"/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Actual Date In" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.in_date_time_s" /> 
					<s:textfield name="bean.in_date_time_s" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.in_date_time_s',true,'dd-mm-yyyy')">
				</td>
				<td><g:Fieldlabel text="Actual Date Out" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.out_date_time_s" /> 
					<s:textfield name="bean.out_date_time_s" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.out_date_time_s',true,'dd-mm-yyyy')">
				</td>
			</tr>
			
			
			<!--  <tr>
				<td><g:Fieldlabel text="Expected Date In" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.expected_in_date_time_s" /> 
					<s:textfield name="bean.expected_in_date_time_s" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.expected_in_date_time_s',true,'dd-mm-yyyy')">
				</td>
				<td><g:Fieldlabel text="Expected Date Out" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.expected_out_date_time_s" /> 
					<s:textfield name="bean.expected_out_date_time_s" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.expected_out_date_time_s',true,'dd-mm-yyyy')">
				</td>
			</tr>-->
			
			
				
			<tr>
				<td><g:Fieldlabel text="Port in through" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.port_in_through" label="Port in through"
								list="entryTypeList" listKey="key" listValue="value" 
							
				/>
				</td>
				<td><g:Fieldlabel text="Port out through" isRequired="false" /></td>
				<td width="350">
						<s:fielderror fieldName="bean.port_out_through" /> 
						<s:select name="bean.port_out_through" label="Port out through"
								list="entryTypeList" listKey="key" listValue="value" 
								headerKey="" headerValue="Select" 
				/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="From Origin (vessel)" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.origin" label="Origin"
								list="vesselTypeList" listKey="key" listValue="value" 
								id="origin_id"  onchange="setToOrigin();"
							
				/>
				<td><g:Fieldlabel text="To Origin (vessel)" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.to_origin" label="To Origin"
								list="vesselTypeList" listKey="key" listValue="value" 
								id="to_origin_id" onchange="setTranshipment();"
							
						/>
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Security Wall" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.security_wall" label="security wall"
								list="securityTypeList" listKey="key" listValue="value" 
							
						/>
				</td>
				<td><g:Fieldlabel text="Hazardous" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.hazardous" label="Hazardous"
								list="yesNoList" listKey="key" listValue="value" 
							
						/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Zone" isRequired="false" /></td>
				<td width="350">
							<s:select name="bean.zone" readonly="true" cssClass="readOnlyTextBox"
									list="zoneList" listKey="key" listValue="value" 
									headerKey="A" 
							/>
				</td>
				<td><g:Fieldlabel text="Movement" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.movement" label="Movement"
								list="movementTypeList" listKey="key" listValue="value" 
								id = "movement_id"
						/>
				</td>
			</tr> 
			
			<tr>
				<td><g:Fieldlabel text="Railway receipt no" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.railway_receipt" size="20" maxlength="20" />
				</td>
				
				<td><g:Fieldlabel text="Rake no" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.rake_no" size="20" maxlength="20" />
				</td>
			</tr> 
			
			<tr>
				<td><g:Fieldlabel text="Bill of entry" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.bill_of_entry" /> 
						<s:select name="bean.bill_of_entry" label="Bill of entry"
								list="yesNoList" listKey="key" listValue="value" 
								headerKey="" headerValue="Select" 
						/>
				</td>
				
				<td><g:Fieldlabel text="Location" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.location_name" />										
					<s:textfield name="bean.location_name" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.location_cd"/>										
					<g:Lookup 
						  lookupID="Location"
				          fieldNames="location_name,location_cd"
						  columnNames="Location Name,LOcation Code"
					      textFieldNames="bean.location_name,bean.location_cd"
					      actionName="AdvancedContainersAction.action" task="lookupLocationMaster" 
						  lookupTitle="Location"
					      height="250"
					      width="270"											     
					/>				
				 </td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="ICD or CFS" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.icd_or_cfs" label="security wall"
								list="icdOrCfsList" listKey="key" listValue="value" 
								headerKey="ICD" 
						/>
				</td>
				<td><g:Fieldlabel text="Loading status" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.loading_status" label="Loading status"
								list="loadingStatusList" listKey="key" listValue="value" 
								
				/>
			</tr> 
			
			<tr>
				<td><g:Fieldlabel text="Job Order Available" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.job_order_verified" label="Job Order Available"
								list="yesNoList" listKey="key" listValue="value" 
						/>
				</td>
				
				<td><g:Fieldlabel text="Active" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.active" label="active"
								list="yesNoList" listKey="key" listValue="value" 
								
						/>
				</td>
			</tr> 
			
			<!-- R1 End -->
		
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.transaction.advancedContainers.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container Rental Charges Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
	

</body>
</html>

	