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
	<s:form action="WeighmentAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>	
		<!-- PK field -->
		<s:hidden name="bean.weighment_no" />
		
		<!-- R1 Start -->
		<tr>
			<td width="180"><g:Fieldlabel text="Weighment Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.weighment_date_s" /> 
						<s:textfield name="bean.weighment_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />
							<!--input type=button class=calB onclick="g_Calendar.show(event,'bean.weighment_date_s',true,'dd-mm-yyyy')" -->		
					</td> 
					
			<td width="160"><g:Fieldlabel text="Machine Id" isRequired="true" /></td>				
					<!-- <td width="350">
						<s:fielderror fieldName="bean.machine_id" /> 
						<s:textfield name="bean.machine_id" size="20" maxLength="10" />
					</td>  -->
				<td width="300">
					<s:fielderror fieldName="bean.machine_id" /> 
					<s:select name="bean.machine_id" label="Do/Dc"
						list="machineIdDesc" listKey="key" listValue="value" headerKey="ewb1" />
					 
				</td>
		</tr>
		
		
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>		
			<td><g:Fieldlabel text="Vehicle No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.vehicle_no" />
					<s:textfield name="bean.vehicle_no" size="17" maxLength="12" />
				</td>
			<td><g:Fieldlabel text="Empty Vehicle Wt" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.empty_vehicle_wt" /> 
					<s:textfield name="bean.empty_vehicle_wt" size="15" maxLength="11" cssClass="rightToLeft"/>
					<!--  onchange="makeReadOnly();makeEditable()"  -->
				</td>
		
		</tr>
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>
			<td><g:Fieldlabel text="Loaded Vehicle Wt" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.loaded_vehicle_wt" /> 
					<s:textfield name="bean.loaded_vehicle_wt" size="15" maxLength="11" cssClass="rightToLeft" onblur="tareWtCalc()"/>
					<!--  onchange="makeReadOnly();makeEditable()"  -->
				</td>
					
			<td><g:Fieldlabel text="Tare Vehicle Wt" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="tare_vehicle_wt" /> 
				<s:textfield name="tare_vehicle_wt" size="20" maxLength="11" cssClass="rightToLeftReadOnlyTextBox" />					
			</td>
		</tr>
		
		<tr>		
			<td><g:Fieldlabel text="Shift" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="shift_code" /> 
					<s:textfield name="shift_code" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 					
				</td>
			
			<td><g:Fieldlabel text="IA/EA Application No" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.ia_ea_no" /> 
				<s:hidden name="bean.ia_ea_date_s" />
				<s:hidden name="app_type" />
				<s:hidden name="agent" />
				<s:hidden name="cargo_desc" />
				<s:hidden name="cargo_typ" />
				<s:hidden name="vcn" />
				<s:hidden name="q_wt" />
				<s:hidden name="uom_desc" />
				<s:hidden name="q_uom" />
				<s:hidden name="party_cd" />
				<s:hidden name="cargo_typ" />
				<s:hidden name="cargo_cd" />
				<s:hidden name="bean.item_no" />
				
				<s:textfield name="bean.ia_ea_no" size="25" maxLength="10" readonly="true" cssClass="readOnlyTextBox"  onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
					<g:Lookup 
							  lookupID="lookup_IaEA"
					          fieldNames="ia_ea_no,ia_ea_date_s,ref_cfs_no,ref_assessment_date_s,application_type,agent_name,cargo_desc,cargo_type_desc,vcn,quantity_weight,uom_desc,quantity_uom,party_cd,cargo_type_cd,cargo_cd,item_no,assessed_weight,qty_already_weighed,balance_qty"
							  columnNames="IA/EA Application No,IA/EA Date,CFS No,CFS Date,Application Type,Agent,Cargo Description,Cargo Type Description,VCN,Quantity,UOM"
						      textFieldNames="bean.ia_ea_no,bean.ia_ea_date_s,bean.cfs_no,bean.cfs_date_s,app_type,agent,cargo_desc,cargo_typ,vcn,q_wt,uom_desc,q_uom,party_cd,cargo_typ,cargo_cd,bean.item_no,bean.assessedWeight,bean.qtyAlreadyWeighed,bean.balanceQty"
						      actionName="WeighmentAction.action" 
						      task="lookupIaEA" 
							  lookupTitle="IA/EA Application No"
						      height="370"
						      width="900"
					/>
						<%-- <g:Lookup 
								  lookupID="lookupVCN"
						          fieldNames="ia_ea_no,ia_ea_date,item_no,application_type,agent_name,cargo_desc,cargo_type_desc,vcn,quantity_weight,uom_desc,quantity_uom,party_cd,cargo_type_cd,cargo_cd"
								  columnNames="IA/EA Application No,IA/EA Date,Item No,Application Type,Agent,Cargo Description,Cargo Type Description,VCN,Quantity,UOM"
							      textFieldNames="bean.ia_ea_no,d,bean.item_no"
							      actionName="WeighmentAction.action" 
							      task="lookupIaEA" 
								  lookupTitle="IA/EA Application No"
							      height="250"
							      width="790"
						/> --%>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="CFS No" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.cfs_no" /> 
					<s:textfield name="bean.cfs_no" size="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()"  />
				</td> 
				<%-- <td><g:Fieldlabel text="Item No" isRequired="true" />
				<td width="350">
				<s:fielderror fieldName="bean.item_no" /> 
				<s:textfield name="bean.item_no" size="8" maxLength="3" readonly="true" cssClass="readOnlyTextBox" />
				</td> 	 --%>
			
				<td><g:Fieldlabel text="CFS Date" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.cfs_date_s" /> 
					<s:textfield name="bean.cfs_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td> 
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Assessed Weight" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.assessedWeight" /> 
					<s:textfield name="bean.assessedWeight" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td> 
				<%-- <td><g:Fieldlabel text="Item No" isRequired="true" />
				<td width="350">
				<s:fielderror fieldName="bean.item_no" /> 
				<s:textfield name="bean.item_no" size="8" maxLength="3" readonly="true" cssClass="readOnlyTextBox" />
				</td> 	 --%>
			
				<td><g:Fieldlabel text="Quantity Already Weighed" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.qtyAlreadyWeighed" /> 
					<s:textfield name="bean.qtyAlreadyWeighed" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td> 
			</tr>
			
			<tr>	
				<td><g:Fieldlabel text="Balance Quantity" isRequired="false" /></td>
					<td>
					<s:fielderror fieldName="bean.balanceQty" /> 
					<s:textfield name="bean.balanceQty" size="20" readonly="true" cssClass="readOnlyTextBox" />
				</td> 
				
				<td><g:Fieldlabel text="Weighment Quantity" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.qty_tonnage" /> 
					<s:textfield name="bean.qty_tonnage" size="10" maxLength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
				</td> 
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.weighment.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Weighment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script>
	
//////// empty/loaded vehicle wt (which has value) became readonly at edit pg for onload calling:starts //////////
	load();
	function load(){
	var emptyVehicleWt = document.forms[0].elements['bean.empty_vehicle_wt'].value;
	var loadedVehicleWt = document.forms[0].elements['bean.loaded_vehicle_wt'].value;
	
	if(emptyVehicleWt!='')
		{
			document.forms[0].elements['bean.empty_vehicle_wt'].readOnly=true;
			document.forms[0].elements['bean.empty_vehicle_wt'].className='readOnlyTextBox';
		}

	if(loadedVehicleWt!='')
		{
			document.forms[0].elements['bean.loaded_vehicle_wt'].readOnly=true;
			document.forms[0].elements['bean.loaded_vehicle_wt'].className='readOnlyTextBox';
		}
	}
////////empty/loaded vehicle wt (which has value) became readonly at edit pg for onload calling:ends //////////

	function calculateQty()
	{
		var emptyVehicleWt = document.forms[0].elements['bean.empty_vehicle_wt'].value;
		var loadedVehicleWt = document.forms[0].elements['bean.loaded_vehicle_wt'].value;
		if(emptyVehicleWt!='' && loadedVehicleWt!='')
			{
				var qty=(loadedVehicleWt-emptyVehicleWt);
				document.forms[0].elements['bean.qty_tonnage'].value=qty;
			}
		else
			{
				document.forms[0].elements['bean.qty_tonnage'].value=0;
			}
		
	}
	
	function makeReadOnly()
	{
		var emptyVehicleWt = document.forms[0].elements['bean.empty_vehicle_wt'].value;
		var loadedVehicleWt = document.forms[0].elements['bean.loaded_vehicle_wt'].value;
		
		if(emptyVehicleWt!='')
			{
				document.forms[0].elements['bean.loaded_vehicle_wt'].readOnly=true;
				document.forms[0].elements['bean.loaded_vehicle_wt'].className='readOnlyTextBox';
				document.forms[0].elements['bean.empty_vehicle_wt'].readOnly=false;
				document.forms[0].elements['bean.empty_vehicle_wt'].className='none';
			}
		
		if(loadedVehicleWt!='')
			{
				document.forms[0].elements['bean.empty_vehicle_wt'].readOnly=true;
				document.forms[0].elements['bean.empty_vehicle_wt'].className='readOnlyTextBox';
				document.forms[0].elements['bean.loaded_vehicle_wt'].readOnly=false;
				document.forms[0].elements['bean.loaded_vehicle_wt'].className='none';	
			}
	}
	function makeEditable()
	{
		var emptyVehicleWt = document.forms[0].elements['bean.empty_vehicle_wt'].value;
		var loadedVehicleWt = document.forms[0].elements['bean.loaded_vehicle_wt'].value;
		
			if(emptyVehicleWt=='' && loadedVehicleWt=='')
			{
				document.forms[0].elements['bean.loaded_vehicle_wt'].readOnly=false;
				document.forms[0].elements['bean.loaded_vehicle_wt'].className='';
				document.forms[0].elements['bean.empty_vehicle_wt'].readOnly=false;
				document.forms[0].elements['bean.empty_vehicle_wt'].className='';
			}
	}
	//calculateQty();	
	
	/* magicDiv("bean.do_dc_flag",false,"O","doDoc_div");	
	
	function doDocFlagChanged()
	{			
		magicDiv("bean.do_dc_flag",false,"Z","doDoc_div");
		
	} */

	function tareWtCalc(){
		//Tare weight calculation.
		var empty_wt= parseFloat(document.forms[0].elements['bean.empty_vehicle_wt'].value);
		var load_wt= parseFloat(document.forms[0].elements['bean.loaded_vehicle_wt'].value);

		var tare_wt= load_wt-empty_wt;
		var tare_wt_f = parseFloat(tare_wt);

		if(isNumber(tare_wt_f)){
			document.forms[0].elements['tare_vehicle_wt'].value=tare_wt_f;
			document.getElementsByName("bean.qty_tonnage")[0].value=tare_wt_f;
		}
		else{
			document.forms[0].elements['tare_vehicle_wt'].value='';
			document.getElementsByName("bean.qty_tonnage")[0].value='';
		}
	}
	function isNumber (o) {
		 //alert("func - "+! isNaN (o-0) && o !== null && o !== "" && o !== false) ;
		 return ! isNaN (o-0) && o !== null && o !== "" && o !== false;
		} 
	</script>
	
</body>
</html>