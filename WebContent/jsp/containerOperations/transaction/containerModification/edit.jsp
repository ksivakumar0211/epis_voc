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
	<s:form action="ContainerModificationAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.del_flag" />
		<s:hidden name="bean.in_port_status" />
		<s:hidden name="bean.chit_no" />
		<s:hidden name="bean.gate_in_through" />
		<s:hidden name="bean.from_loc_id" />
		<s:hidden name="bean.to_loc_id" /> 
		<s:hidden name="bean.boe_no" /> 
		<s:hidden name="bean.eir" /> 
		<s:hidden name="bean.vessel_no" /> 
		<s:hidden name="bean.vessel_name" /> 
		<s:hidden name="bean.security_wall" /> 
		<s:hidden name="bean.shipper" /> 
		<s:hidden name="bean.local_origin" /> 
		<s:hidden name="bean.trn_shp_port" /> 
		<s:hidden name="bean.weighment_flag" /> 
		<s:hidden name="bean.vehicle_no" />
		<s:hidden name="bean.authorised_by" /> 
		<s:hidden name="bean.customs_examinations" /> 
		<s:hidden name="bean.icd_cfs_fsc_none" /> 
		<s:hidden name="bean.hazardous" /> 
		<s:hidden name="bean.bags" /> 
		<s:hidden name="bean.quantity" /> 
		
		
		 <div style='border-width: 1px; border-style: solid; overflow:auto;border-color: #33CCFF;width:99%;height:50%;background-color: #F5FBFB;'>
		<table width="100%">
		<tr>
		
		</tr>
			<tr>
				<td width="150">
					<g:Fieldlabel text="Container No" isRequired="true" />
				</td>
				<td width="280">
					<s:fielderror fieldName="bean.container_no" />
					<s:textfield name="bean.container_no" size="20" maxlength="11" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Imp/Exp/Trans" /></td>
				<td width="280">
					<s:select name="bean.imp_exp_trns" label="Imp/Exp/Trans"
						list="impExpTrnsDesc" listKey="key" listValue="value" headerKey="E" />
				</td>
			</tr>
			<tr>
				<td width="150"><g:Fieldlabel text="TPT In Time"  />
				</td>
				<td width="280"><s:fielderror fieldName="bean.gate_in_date_time_s" /> 
				<s:textfield name="bean.gate_in_date_time_s" size="17" onblur="check_date(this);"/>
				
				</td>
				
				<td width="150"><g:Fieldlabel text="TPT Out Time"  />
				</td>
				<td width="280"><s:fielderror fieldName="bean.gate_out_date_time_s" /> 
				<s:textfield name="bean.gate_out_date_time_s" size="17" onblur="check_date(this);" /> 
				</td>
				
			</tr>
						
			<tr>
				<td width="150"><g:Fieldlabel text="TCT In Time"  />
				</td>
				<td width="280"><s:fielderror fieldName="bean.sical_in_date_time_s" /> 
				<s:textfield name="bean.sical_in_date_time_s" size="17" onblur="check_date(this);" /> 
				</td>
				
				<td width="150"><g:Fieldlabel text="TCT Out Time" />
				</td>
				<td width="280"><s:fielderror fieldName="bean.sical_out_date_time_s" /> 
				<s:textfield name="bean.sical_out_date_time_s" size="17" onblur="check_date(this);" /> 
				</td>
				
			</tr>


			<tr>
				<td width="150"><g:Fieldlabel text="Sical Landing Time"  />
				</td>
				<td width="280"><s:fielderror fieldName="bean.sical_landing_date_time_s" /> 
				<s:textfield name="bean.sical_landing_date_time_s" size="17" onblur="check_date(this);" /> 
				</td>
				
				<td>
					<g:Fieldlabel text="Voyage" />
				</td>
				<td
					><s:select name="bean.foreign_coastal_flag" label="Voyage"
									list="foreignCoastalFlagDesc" listKey="key" listValue="value" headerKey="F" />
				</td>
				
			</tr>

						
			<tr>
				
					
				<td width="150">
					<g:Fieldlabel text="Liner Code"  isRequired="true" />
	 			</td>
				<td width="280">
					<s:fielderror fieldName="bean.sical_line_name" />
					<s:textfield name="bean.sical_line_code" size="10" readonly="true" cssClass="readOnlyTextBox" /> 
					
							
					<g:Lookup	lookupID="lookupLine"
								fieldNames="sical_line_code,sical_line_name"
								columnNames="Line Code,Line Name"
								textFieldNames="bean.sical_line_code,bean.sical_line_name"
								actionName="ContainerModificationAction.action"
								task="lookupLine" 
								lookupTitle="Line"
								height="200" 
								width="500" 
					/>
				</td>
				
				<td width="150">
					<g:Fieldlabel text="Liner Name"  isRequired="true" />
	 			</td>
				<td width="280">
					<s:textfield name="bean.sical_line_name" size="30" readonly="true" cssClass="readOnlyTextBox" 
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
			</tr>
			
			<tr>	
				<td >
					<g:Fieldlabel text="CH Agent Code"  isRequired="true" />
	 			</td>
				<td >
					<s:fielderror fieldName="bean.party_cd" />
					<s:textfield name="bean.party_cd" size="10" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					
					<g:Lookup	lookupID="lookupAgent"
										fieldNames="party_cd,agent_nm"
										columnNames="CH Agent Code,CH Agent Name"
										textFieldNames="bean.party_cd,bean.party_name"
										actionName="ContainerGateInAction.action"
										task="lookupAgent" 
										lookupTitle="Agent Names"
										height="200" 
										width="500" 
							/>
					
				</td>	
								
				<td >
					<g:Fieldlabel text="CH Agent Name" isRequired="false" />
				</td>
				
				<td >
					<s:fielderror fieldName="bean.party_name" />
					<s:textfield name="bean.party_name" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
				</td>
					
			</tr>
			
			<tr>
				<td>
					<g:Fieldlabel text="Loading Status"  isRequired="true" />
				</td>
						<td colspan=3>
						<select id=lstat><option value='20,Load'>20 Feet Load</option><option value='20,Empty'>20 Feet Empty</option><option value='40,Load'>40 Feet Load</option><option value='40,Empty'>40 Feet Empty</option><option value='Above 40,Load'>Above 40 Feet Load</option><option value='Above 40,Empty'>Above 40 Feet Empty</option></select>
						<s:hidden name="bean.loading_status"/><s:hidden name="bean.container_size"/>
						</td>
			</tr>
			
			<tr>
				<td>
					<g:Fieldlabel text="Cargo" isRequired="false" />
				</td>
				<td >
					<s:fielderror fieldName="bean.cargoDesc" />
					<s:textfield name="bean.cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
					<s:hidden name="bean.cargo_code" /> 
					<g:Lookup lookupID="lookupCargo"
							  fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
							  textFieldNames="bean.cargoDesc,bean.cargo_code"
							  actionName="ContainerModificationAction.action"
							  task="lookupCargo" 
							  lookupTitle="Cargo"
							  height="200" 
							  width="270" 
					/>
				</td>
		
			</tr>
		
			
		
			
			
			
		</table>
</div>	
		<table width="100%">
			<tr>
				<td width="100%" align="right">
					<g:SubmitButton
						buttonId="containerOperations.transaction.containerModification.edit.save" buttonLabel="Save" />
				</td>
			</tr>
		<tr>
			<td align="right"><g:QuickLink text="Back to Container Modification Show"
					task="show" /></td>
		</tr>
	</table>
</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script>
//SetQuantity();

function SetQuantity()
{
	var loadingStatus=document.forms[0].elements['bean.loading_status'].value;
	if(loadingStatus=='E')
		{
		document.forms[0].elements['bean.quantity'].value=0;
		}
	else if(document.forms[0].elements['bean.quantity'].value==0 || document.forms[0].elements['bean.quantity'].value=='')
		document.forms[0].elements['bean.quantity'].value='';
	}
	
function setLoadSize(){
	document.getElementById('lstat').value = document.forms[0].elements['bean.container_size'].value+ ',' + document.forms[0].elements['bean.loading_status'].value;
	getLoadSize();
}
function getLoadSize(){
	document.forms[0].elements['bean.container_size'].value = document.getElementById('lstat').value.split(',')[0]; 
	document.forms[0].elements['bean.loading_status'].value = document.getElementById('lstat').value.split(',')[1];
	setTimeout(function(){getLoadSize();},200);
}
setLoadSize();
	
</script>
</html>