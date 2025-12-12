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
<s:form action="EquipmentHireChargesAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<!-- s:hidden name="bean.eq_hire_assm_id" / -->
	<s:hidden name="bean.authorized_by" />
	<s:hidden name="bean.zone_id" />
	<s:hidden name="bean.payment_mode" />	
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:250px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>
						    <!-- R1 Start -->
						    <!-- **************************************
						    	 Achintya Start - 25102012
						    	 ************************************** 
						    -->
						    <%-- The following Code Block is commented by Achintya on 25-OCT-2012, as instructed by Subhajit Da (Subhajit Saha). 
						    
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS No." /></td>
								<td>
									<s:fielderror fieldName="bean.cfs_no" /> 
									<s:textfield name="bean.cfs_no" size="20" maxlength="20"/> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
								<td>
									<s:fielderror fieldName="bean.cfs_date_s" /> 
									<s:textfield name="bean.cfs_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
									<input type=button class=calB onclick="g_Calendar.show(event,'bean.cfs_date_s',true,'dd-mm-yyyy')">
								</td>	
							</tr>
							
							--%>
							<s:hidden name="bean.cfs_no" />
							<!-- s:hidden name="bean.cfs_date_s" / -->  
							
							<!-- **************************************
						    	 Achintya End - 25102012
						    	 ************************************** 
						    -->
						    <!-- R1 End -->	
						    <tr>
								<td nowrap="nowrap"><g:Fieldlabel text="CFS No" isRequired="true"/></td>
								<td width="300">
									<s:fielderror fieldName="bean.eq_hire_assm_id" />
									<s:textfield name="bean.eq_hire_assm_id" size="25" readonly="true"  cssClass="readOnlyTextBox" />
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="CFS Date" isRequired="true"/></td>
								<td width="300">
									<s:fielderror fieldName="bean.cfs_date_s" />
									<s:textfield name="bean.cfs_date_s" size="25" readonly="true"  cssClass="readOnlyTextBox" />
								</td>
							</tr>
							<!-- R2 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Application Id" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.resource_indent_id" />
									<s:textfield name="bean.resource_indent_id" size="25" readonly="true" cssClass="readOnlyTextBox" />
									<g:Lookup 
											  lookupID="lookup_ResourceIndent"
									          fieldNames="resource_indent_id,vcn,vessel_name,vessel_no,sa_agent_name,imp_exp_flag,stevedor_agent"
											  columnNames="Resource Indent Id,VCN,Vessel Name,Vessel Number,Agent Name,ImPort or Export"
										      textFieldNames="bean.resource_indent_id,bean.vcn,bean.vessel_name,bean.vessel_no,bean.agentName,bean.imp_exp_trans_flag,bean.agent_cd"
										      actionName="EquipmentHireChargesAction.action" task="lookupResourceIndent" 
											  lookupTitle="Resource Indent Id"
										      height="200"
										      width="780"
									/>
								</td>	
							</tr>
							<!-- R2 End -->			
							<!-- R3 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="VCN" isRequired="true"/></td>
								<td width="300">
									<s:fielderror fieldName="bean.vcn" />
									<s:textfield name="bean.vcn" size="25" readonly="true"  cssClass="readOnlyTextBox" />
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true"/></td>
								<td width="300">
									<s:fielderror fieldName="bean.vessel_name" />
									<s:textfield name="bean.vessel_name" size="25" readonly="true"  cssClass="readOnlyTextBox" />
								</td>
							</tr>
							<!-- R3 End -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Number" isRequired="true"/></td>
								<td width="300">
									<s:fielderror fieldName="bean.vessel_no" />
									<s:textfield name="bean.vessel_no" size="25" readonly="true"  cssClass="readOnlyTextBox" />
								</td>		
								<td><g:Fieldlabel text="Agent" /></td>
								<td>
									<s:fielderror fieldName="bean.agentName" /> 
									<s:textfield name="bean.agentName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>
									<s:hidden name="bean.agent_cd"/>								
								</td>
							</tr>
							<!-- R4 Start -->
							<tr>
								<td><g:Fieldlabel text="Equipment or Vehicle" /></td>
								<td>
									<s:select name="bean.equip_vehicle_flag" label="EquipVehicle"
										list="equipVehicleFlagDesc" listKey="key" listValue="value" headerKey="E"
									/>
								</td>
								<td><g:Fieldlabel text="Import Export or Transhipment" /></td>
								<td>
									<s:select name="bean.imp_exp_trans_flag" label="ImpExpTrans"
										list="impExpTransFlagDesc" listKey="key" listValue="value" headerKey="I"
									/>
								</td>
							</tr>
							<!-- R4 End -->	
							<!-- R5 Start -->
							<tr>
								<td><g:Fieldlabel text="Foreign or Coastal" /></td>
								<td>
									<s:select name="bean.foreign_costal" label="ForeignCostal"
										list="foreignCostalFlagDesc" listKey="key" listValue="value" headerKey="F"
									/>
								</td>
								<td><g:Fieldlabel text="Outside Port Area" /></td>
								<td>
									<s:select name="bean.outside_port_Flag" label="OutsidePort"
										list="outsidePortFlagFlagDesc" listKey="key" listValue="value" headerKey="N"
									/>
								</td>
							</tr>
							<!-- R5 End -->	
							<!-- R6 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Grand Amount" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.grand_amt" /> 
									<s:textfield name="bean.grand_amt" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
								</td>
								
								<!-- Achintya Start - 18102012; for EDI  -->
								<!-- td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
								<td>
									<s:fielderror fieldName="bean.payment_mode" /> 
									<s:select name="bean.payment_mode" label="Payment Mode"
										list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
									/> 
								</td -->
								<!-- Achintya End - 18102012; for EDI  -->
							</tr>
							<!-- R6 End -->	
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
					
					<!-- *** Equipment Tab Starts Here *** -->
					<div class="tabbertab" style="height:350px;overflow:auto">
						<H2>Detail</H2>	
						<s:hidden name="hireAssessmentDetailEBean.eq_hire_assm_id" />
						<s:hidden name="hireAssessmentDetailEBean.hire_assm_srl_no" />	
						<s:hidden name="hireAssessmentDetailEBean.cfs_no" />
						<s:hidden name="hireAssessmentDetailEBean.cfs_date_s" />				
						<table>
							<!-- **************************************
						    	 Achintya Start - 25102012
						    	 ************************************** 
						    -->						    
							<!-- tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS No." /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.cfs_no" /> 
									<s:textfield name="hireAssessmentDetailEBean.cfs_no" size="20" maxlength="20"/> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.cfs_date_s" /> 
									<s:textfield name="hireAssessmentDetailEBean.cfs_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />									
								</td>	
							</tr -->
							<!-- **************************************
						    	 Achintya End - 25102012
						    	 ************************************** 
						    -->		
						
							<!-- R1 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="hireAssessmentDetailEBean.equipTypeDesc" />
									<s:textfield name="hireAssessmentDetailEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
									<s:hidden name="hireAssessmentDetailEBean.equip_type_cd"/>	
									<s:hidden name="hireAssessmentDetailEBean.resource_indent_id"/>
									<s:hidden name="hireAssessmentDetailEBean.equip_srl_no"/>
									<s:hidden name="hireAssessmentDetailEBean.rate_code"/>								
									<s:hidden name="hireAssessmentDetailEBean.rateDesc"/>
									<s:hidden name="hireAssessmentDetailEBean.uomDesc"/>	
									<s:hidden name="hireAssessmentDetailEBean.no_of_equip_req" /> 							
										         
									<g:Lookup 
											  lookupID="lookup_EqType"
									          fieldNames="equipTypeDesc,no_of_equip_req,start_time_s,end_time_s,rateDesc,uomDesc,rateValue,rateCd,equip_type_cd,resource_indent_id,equip_srl_no,rateValue"
											  columnNames="Equipment Type,No. Of Shift Applied,Start Time,End Time,Rate Description,UOM Description,Rate Value"
										      textFieldNames="hireAssessmentDetailEBean.equipTypeDesc,hireAssessmentDetailEBean.no_of_equip_req,hireAssessmentDetailEBean.start_time_s,hireAssessmentDetailEBean.end_time_s,hireAssessmentDetailEBean.rateDesc,hireAssessmentDetailEBean.uomDesc,hireAssessmentDetailEBean.rate_value,hireAssessmentDetailEBean.rate_code,hireAssessmentDetailEBean.equip_type_cd,hireAssessmentDetailEBean.resource_indent_id,hireAssessmentDetailEBean.equip_srl_no"
										      actionName="EquipmentHireChargesAction.action" task="lookupEquipmentType" 
										      paramLists="bean.resource_indent_id,bean.foreign_costal" 
					                          paramFieldNames="Resource Indent Id,Foreign Coastal"
											  lookupTitle="Equipment Type"
										      height="200"
										      width="520"
									/>
								</td>
								<%-- 
								<td nowrap="nowrap" ><g:Fieldlabel text="No of Equipment" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.no_of_equip_req" /> 
									<s:textfield name="hireAssessmentDetailEBean.no_of_equip_req" size="5" maxlength="5" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
								--%>
								<td nowrap="nowrap" ><g:Fieldlabel text="Service Date" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.start_time_s" /> 
									<s:hidden name="hireAssessmentDetailEBean.end_time_s"/>
									<s:textfield name="hireAssessmentDetailEBean.start_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 									
								</td>	
							</tr>
							<!-- R1 End -->	
							<!-- R2 Start -->
														
							<!-- R2 End -->	
							 <!-- R3 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Tonnes Per Hoist" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.tonnes_per_hoist" /> 
									<s:textfield name="hireAssessmentDetailEBean.tonnes_per_hoist" size="8" maxlength="8" onkeyup="decimalCheck(this)" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="No. of Hoist" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.no_of_hoist" /> 
									<s:textfield name="hireAssessmentDetailEBean.no_of_hoist" size="10" maxlength="10" onkeyup="numberCheck(this)" /> 
								</td>
							</tr>
							<!-- R3 End -->		
							<!-- R4 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Total Tonnes" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.total_tonnes" /> 
									<s:textfield name="hireAssessmentDetailEBean.total_tonnes" size="14" maxlength="14" onkeyup="decimalCheck(this)" readonly="true" cssClass="readOnlyTextBox"/> 
								</td>	
								<td nowrap="nowrap" ><g:Fieldlabel text="Packages" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.packages" /> 
									<s:textfield name="hireAssessmentDetailEBean.packages" size="10" maxlength="10" onkeyup="numberCheck(this)"  /> 
								</td>	
							</tr>							
							<!-- R4 End -->								
							<!-- R5 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="No. of Hours" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.no_of_hours" /> 
									<s:textfield name="hireAssessmentDetailEBean.no_of_hours" size="10" maxlength="10" onkeyup="numberCheck(this)" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="No. of Shift" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.no_of_shift" /> 
									<s:textfield name="hireAssessmentDetailEBean.no_of_shift" size="3" maxlength="3" onkeyup="decimalCheck(this)" /> 
								</td>								
							</tr>							
							<tr>																			
								<td nowrap="nowrap" ><g:Fieldlabel text="Amount" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.amt" /> 
									<s:textfield name="hireAssessmentDetailEBean.amt" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Rate Value" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.rate_value" /> 
									<s:textfield name="hireAssessmentDetailEBean.rate_value" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
								</td>
							</tr>
							<!-- R5 End -->	
							<!-- R6 Start -->
							<tr>				
								<td nowrap="nowrap" >
											<g:Fieldlabel id="st" text="Service Tax" />
											<g:Fieldlabel id="gst" text="GST" />
								</td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.service_tax_amt" /> 
									<s:textfield name="hireAssessmentDetailEBean.service_tax_amt" size="12" maxlength="8" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>								
							</tr>
							<tr>	
								<%-- 										
								<td nowrap="nowrap" ><g:Fieldlabel text="% Penalty" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.per_penalty" /> 
									<s:textfield name="hireAssessmentDetailEBean.per_penalty" size="5" maxlength="5"  onkeyup="decimalCheck2(this)" /> 
								</td>
								--%>	
								<td nowrap="nowrap" ><g:Fieldlabel text="TDS" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.less_tds_amt" /> 
									<s:textfield name="hireAssessmentDetailEBean.less_tds_amt" size="12" maxlength="8" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
							</tr>
							<!-- R6 End -->	
							<!-- R7 Start -->
							<tr>				
								<td nowrap="nowrap" ><g:Fieldlabel text="Penalty Amount" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.penalty_amt" />
									<s:hidden name="hireAssessmentDetailEBean.per_penalty" />	 
									<s:textfield name="hireAssessmentDetailEBean.penalty_amt" size="12" maxlength="10" onkeyup="decimalCheck2(this)" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
							</tr>
							<tr>							
							    <td nowrap="nowrap" ><g:Fieldlabel text="Total Amount" /></td>
								<td>
									<s:fielderror fieldName="hireAssessmentDetailEBean.total_amt" /> 
									<s:textfield name="hireAssessmentDetailEBean.total_amt" size="12" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
							</tr>
							<!-- R7 End -->						
						</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForEquipmentHireChargeDetailOnEditPage" buttonId="equipment.transaction.equipmentHireCharges.detailtab.ok" buttonLabel="OK" gridID="equipmentHireCharges_grid_id" />
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Equipment Hire Charges Detail List"
		    fieldNames="equipTypeDesc,start_time_s,amt,service_tax_amt,less_tds_amt,penalty_amt,total_amt"
			columnNames="Equipment Type,Sevice Date,Amount,Service Tax,TDS,Penalty,Total Amount"
			columnLengths="10,20,10,10,10,10,20,10"
			hyperLinkdField="equipTypeDesc" primaryKeys="eq_hire_assm_id,hire_assm_srl_no"
			actionName="EquipmentHireChargesAction.action" task="onGridClickForEquipmentHireChargeOnEditPage" 
			gridID="equipmentHireCharges_grid_id"
	        tableHeightInPx="160" 
	        
	        deleteLink="EquipmentHireChargesAction.action"
			deleteLinkTask="onGridDeleteClickForEquipmentHireCharge"
			deleteLinkToolTip="Click to Delete this Equipment Hire Charges"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
		/>	
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.equipmentHireCharges.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Hire Charges Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
	<script type="text/javascript" language="javascript">

function setFocus(){document.getElementById('username').focus();}

/* function enterKeyPressed(e){
	 if (e.keyCode == 13) {
		 //get(this.parentNode);
		 callAjax();
	 }
}*/

/*
function numberCheck(ObjCtrl, Event)
{ 
    var KeyPressVal;
    KeyPressVal=Event.keyCode;

    if((KeyPressVal >= 48) && (KeyPressVal < 58))
    {
        return true;
    }
    else
    {
		ObjCtrl.focus();
		return false;
    }
}

function decimalCheck(ObjCtrl, Event)
{ 
    var KeyPressVal;
    KeyPressVal=Event.keyCode;

    if(((KeyPressVal >= 48) && (KeyPressVal < 58)) || (KeyPressVal==46))
    {  
    	if((KeyPressVal==46) && ObjCtrl.value.indexOf('.')!=-1)
        {
    		ObjCtrl.focus();
    		return false;
        }
        return true;
    }
    else
    {
		ObjCtrl.focus();
		return false;
    }
    
}
*/

function numberCheck(ObjCtrl)
{
	if(ObjCtrl.value.indexOf('.')>=0)
		{
		 ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
		 return false;	
		}
	  
	  if(isNaN(ObjCtrl.value) || parseInt(ObjCtrl.value)<0){
			ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
			return;
		}
		
	callAjax(this);
}

function decimalCheck(ObjCtrl)
{
//	if(ObjCtrl.value.length==0)return;
    if(ObjCtrl.value=='.')return true;
	if(isNaN(ObjCtrl.value) || parseFloat(ObjCtrl.value)<0){
		ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
		return;
	}
	callAjax(this);
}

function decimalCheck2(ObjCtrl)
{
//	if(ObjCtrl.value.length==0)return;
    if(ObjCtrl.value=='.')return true;
	if(isNaN(ObjCtrl.value) || parseFloat(ObjCtrl.value)<0){
		ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
		return;
	}
	setTotalamount(this);
}

function callAjax(ObjCtrl){
//alert("hi");
      var eqTypeCd = document.getElementsByName('hireAssessmentDetailEBean.equip_type_cd')[0].value; 
     
      if(eqTypeCd == "")
      {
    	  alert("Please Enter 'Equipment Type' First"); 
    	  ObjCtrl.value = "";
    	  ObjCtrl.focus();
    	  return false;
      }
      var tonPerHoist = document.getElementsByName('hireAssessmentDetailEBean.tonnes_per_hoist')[0].value;      
      var totTonnes = document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].value;     
      var noOfHoist = document.getElementsByName('hireAssessmentDetailEBean.no_of_hoist')[0].value;     
      var packages = document.getElementsByName('hireAssessmentDetailEBean.packages')[0].value;     
      var foreignCostal = document.getElementsByName('bean.foreign_costal')[0].value;
      var rateCd = document.getElementsByName('hireAssessmentDetailEBean.rate_code')[0].value;
      var noOfHours = document.getElementsByName('hireAssessmentDetailEBean.no_of_hours')[0].value;
      var noOfShift = document.getElementsByName('hireAssessmentDetailEBean.no_of_shift')[0].value;
      var noOfEquipReq = document.getElementsByName('hireAssessmentDetailEBean.no_of_equip_req')[0].value;
      var perPenalty = document.getElementsByName('hireAssessmentDetailEBean.per_penalty')[0].value;
      var penaltyAmt = document.getElementsByName('hireAssessmentDetailEBean.penalty_amt')[0].value;
      var flag = 0;
       if(tonPerHoist!="" || totTonnes!="" || noOfHoist!="" || packages!="" )
	   	{
    	   flag = 1;
    	   document.getElementsByName('hireAssessmentDetailEBean.no_of_hours')[0].disabled=true;
    	   document.getElementsByName('hireAssessmentDetailEBean.no_of_shift')[0].disabled=true;
    	   
    	// Ayan Start
    	   if(tonPerHoist != '' && noOfHoist != '')
			{
				var tonsHandeled=parseFloat(tonPerHoist)*parseFloat(noOfHoist);
				//document.getElementById('CargoLogSheetAction_equipmentBean_tons_handled').value=tonsHandeled;
				document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].value=tonsHandeled;
			}
			else
			{
				document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].value="";
			}
    	   
    	   // Ayan End
	   	}else{
	   	   flag = 0;
	   	   document.getElementsByName('hireAssessmentDetailEBean.no_of_hours')[0].disabled=false;
	       document.getElementsByName('hireAssessmentDetailEBean.no_of_shift')[0].disabled=false;
	   	}
    
       if(flag==0)
      {
	       if(noOfHours!="" )
		   	{
	    	   flag = 2;
	   	       document.getElementsByName('hireAssessmentDetailEBean.tonnes_per_hoist')[0].disabled=true;
	   	       document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].disabled=true;
	   	       document.getElementsByName('hireAssessmentDetailEBean.no_of_hoist')[0].disabled=true;
	   	       document.getElementsByName('hireAssessmentDetailEBean.packages')[0].disabled=true;
	   	       document.getElementsByName('hireAssessmentDetailEBean.no_of_shift')[0].disabled=true;
		   	}else {
		   	   flag = 0;
		   	   document.getElementsByName('hireAssessmentDetailEBean.tonnes_per_hoist')[0].disabled=false;
	 	       document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].disabled=false;
	 	       document.getElementsByName('hireAssessmentDetailEBean.no_of_hoist')[0].disabled=false;
	 	       document.getElementsByName('hireAssessmentDetailEBean.packages')[0].disabled=false;
		       document.getElementsByName('hireAssessmentDetailEBean.no_of_shift')[0].disabled=false;
		   	}
      }
       if(flag==0)
       {
	       if(noOfShift!="" )
		   	{
	    	   flag = 3;
	  	       document.getElementsByName('hireAssessmentDetailEBean.tonnes_per_hoist')[0].disabled=true;
	  	       document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].disabled=true;
	  	       document.getElementsByName('hireAssessmentDetailEBean.no_of_hoist')[0].disabled=true;
	  	       document.getElementsByName('hireAssessmentDetailEBean.packages')[0].disabled=true;
	  	       document.getElementsByName('hireAssessmentDetailEBean.no_of_hours')[0].disabled=true;
		   	}else {
		   	   flag = 0;
		   	   document.getElementsByName('hireAssessmentDetailEBean.tonnes_per_hoist')[0].disabled=false;
		       document.getElementsByName('hireAssessmentDetailEBean.total_tonnes')[0].disabled=false;
		       document.getElementsByName('hireAssessmentDetailEBean.no_of_hoist')[0].disabled=false;
		       document.getElementsByName('hireAssessmentDetailEBean.packages')[0].disabled=false;
		       document.getElementsByName('hireAssessmentDetailEBean.no_of_hours')[0].disabled=false;
		   	}
       }
      
  //  if((eqTypeCd!="" && tonPerHoist!="" && totTonnes!="" && noOfHoist!="" && packages!="" ) || (noOfHours) || (noOfShift))
  // 	{    
		var paramNames = ["equip_type_cd","tonnes_per_hoist","total_tonnes","no_of_hoist","packages","foreign_costal","no_of_hours","no_of_shift","no_of_equip_req","per_penalty","penalty_amt","rate_cd"];	  
		var paramValues = [eqTypeCd,tonPerHoist,totTonnes,noOfHoist,packages,foreignCostal,noOfHours,noOfShift,noOfEquipReq,perPenalty,penaltyAmt,rateCd];	  
		//var paramValues = ["a","b"];
		var returnMethodName="ajaxCallReturn";
		//alert("1 "+paramValues);	
		commonAjaxCall("EquipmentHireChargesAction.action","ajaxCall",paramNames,paramValues,returnMethodName);
   //	}
}

function ajaxCallReturn(data)
{
	// alert("2 "+data);
	 var splitData=data.split("|||");
	 
	 if(splitData[0] == 0.0)
	 {
		 document.getElementsByName('hireAssessmentDetailEBean.amt')[0].value = "";
		 document.getElementsByName('hireAssessmentDetailEBean.service_tax_amt')[0].value = "";
		 document.getElementsByName('hireAssessmentDetailEBean.less_tds_amt')[0].value = "";
		 document.getElementsByName('hireAssessmentDetailEBean.total_amt')[0].value = "";		 
	 }else{
		 document.getElementsByName('hireAssessmentDetailEBean.amt')[0].value=splitData[0]; 
		 document.getElementsByName('hireAssessmentDetailEBean.service_tax_amt')[0].value=splitData[1];
		 document.getElementsByName('hireAssessmentDetailEBean.less_tds_amt')[0].value=splitData[2];
		 document.getElementsByName('hireAssessmentDetailEBean.total_amt')[0].value=splitData[3];
	 }
	 
	 document.getElementsByName('hireAssessmentDetailEBean.per_penalty')[0].value = "";
	 document.getElementsByName('hireAssessmentDetailEBean.penalty_amt')[0].value = "";
	 
	 
	// if(data == 'Y'){
//		 alert("qqq "+data);
 //        window.location='LoginAction.action';
  //       try{window.parent.location='<%=request.getContextPath()%>/';}catch(e){}
  //   }else{
   // 	 alert("rrr "+data);
   // 	 document.getElementById('login_btn').style.display = "block";
    //     document.getElementById('login_msg').innerHTML = document.getElementById('hdnAppMsg').value;
    //     document.getElementById('logout_msg').innerHTML = "";
  //   }  
	// document.getElementById('login_btn').style.display = "block";
	//alert(data);
}

	function setTotalamount(ObjCtrl)
	{
		var perPenalty = document.getElementsByName('hireAssessmentDetailEBean.per_penalty')[0].value;
	    var penaltyAmt = document.getElementsByName('hireAssessmentDetailEBean.penalty_amt')[0].value;
	    var amount = document.getElementsByName('hireAssessmentDetailEBean.amt')[0].value;
	    var servAmount = document.getElementsByName('hireAssessmentDetailEBean.service_tax_amt')[0].value;
	    var totAmount = document.getElementsByName('hireAssessmentDetailEBean.total_amt')[0].value;
	    var tdsAmount = document.getElementsByName('hireAssessmentDetailEBean.less_tds_amt')[0].value;
	    
	    if(amount == "")
	      {
	    	  alert("Please Enter 'Amount' First"); 
	    	  ObjCtrl.value = "";
	    	  ObjCtrl.focus();
	    	  return false;
	      }
	    
	    
	    if(perPenalty!="" )
    	{
	    	document.getElementsByName('hireAssessmentDetailEBean.penalty_amt')[0].disabled=true;	    	
    	}else{
    		document.getElementsByName('hireAssessmentDetailEBean.penalty_amt')[0].disabled=false;
    	}
	    
	    if(penaltyAmt!="" )
    	{
	    	document.getElementsByName('hireAssessmentDetailEBean.per_penalty')[0].disabled=true;	    	
    	}else{
    		document.getElementsByName('hireAssessmentDetailEBean.per_penalty')[0].disabled=false;
    	}
	    
	    var paramNames = ["amt","service_tax_amt","per_penalty","penalty_amt","total_amt","less_tds_amt"];	  
		var paramValues = [amount,servAmount,perPenalty,penaltyAmt,totAmount,tdsAmount];	  
		
		var returnMethodName="ajaxCallPenaltyReturn";
		
	//	if(perPenalty!="" || penaltyAmt!="")
	//    {
		  commonAjaxCall("EquipmentHireChargesAction.action","ajaxPenaltyCall",paramNames,paramValues,returnMethodName);
	//    }
	    
	}
	
	function ajaxCallPenaltyReturn(data)
	{		 	
		 document.getElementsByName('hireAssessmentDetailEBean.total_amt')[0].value=data;		
	}

	//Added for GST Implementation 	
	stGstToggle();
	    
	    function stGstToggle()
	    {
	    	var cfsDt = document.forms[0].elements['bean.cfs_date_s'].value;
	    	var assessDt = document.forms[0].elements['hireAssessmentDetailEBean.start_time_s'].value;
	    		                
	        var to_date ='30-06-2017';
	        var toDate = to_date.split('-');
	        to_date = new Date();
	        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
	        
	        if(cfsDt!=null)
	        {
	        	if(cfsDt!=''){
		        	var cfsDate = cfsDt.split('-');
			        var cfsYr = cfsDate[2].split(' ');
			        cfsYr[0]='20'+cfsYr[0];
			        cfsDt = new Date();
			        cfsDt.setFullYear(cfsYr[0],cfsDate[1]-1,cfsDate[0]);
			        if (cfsDt > to_date ) 
			        {
			        	document.getElementById('gst').style.display="inline-block";
			        	document.getElementById('st').style.display="none";
			        }
			        else
		        	{
			        	document.getElementById('gst').style.display="none";
			        	document.getElementById('st').style.display="inline-block";
		        	}
	        	}
	        	 if(assessDt!=null){
	        		 if(assessDt!=''){
			        	var assessDate = assessDt.split('-');
				        var yr = assessDate[2].split(' ');
				        yr[0]='20'+yr[0];
				        assessDt = new Date();
				        assessDt.setFullYear(yr[0],assessDate[1]-1,assessDate[0]);
				        if (assessDt > to_date ) 
				        {
				        	document.getElementById('gst').style.display="inline-block";
				        	document.getElementById('st').style.display="none";
				        }
				        else
			        	{
				        	document.getElementById('gst').style.display="none";
				        	document.getElementById('st').style.display="inline-block";
			        	}
	        		 }
		        }
	        }
		}
</script>
</html>