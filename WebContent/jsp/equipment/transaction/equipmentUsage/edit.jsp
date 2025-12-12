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
<s:form action="EquipmentUsageAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="bean.eq_hire_assm_id" />
	<s:hidden name="bean.hire_assm_srl_no" />
	<s:hidden name="bean.created_by" />
	<s:hidden name="bean.created_on" />
	<s:hidden name="bean.resource_indent_id" />
	<s:hidden name="bean.equip_srl_no" />
	<s:hidden name="bean.equip_type_cd" />
	<s:hidden name="bean.no_of_equip_req" />
	<s:hidden name="bean.amt" />
	<s:hidden name="bean.service_tax_amt" />
	<s:hidden name="bean.less_tds_amt" />
	<s:hidden name="bean.per_penalty" />
	<s:hidden name="bean.penalty_amt" />
	<s:hidden name="bean.total_amt" />
	<s:hidden name="bean.income_code" />
	<s:hidden name="bean.free_days" />
	<s:hidden name="bean.rate_code" />
	<s:hidden name="bean.rate_value" />
	<s:hidden name="bean.start_time" />
	<s:hidden name="bean.end_time" />
	<s:hidden name="bean.tonnes_per_hoist" />
	<s:hidden name="bean.no_of_hoist" />	
	<s:hidden name="bean.modified_by" />
	<s:hidden name="bean.modified_on" />	
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
		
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
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS No" /></td>
								<td>
									<s:fielderror fieldName="bean.cfs_no" /> 
									<s:textfield name="bean.cfs_no" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS Date" /></td>
								<td>
									<s:fielderror fieldName="bean.cfs_date_s" /> 
									<s:textfield name="bean.cfs_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R1 End -->		
							
							<!-- R4 Start -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel No" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.vesselNo" />
									<s:textfield name="bean.vesselNo" size="25" readonly="true"  cssClass="readOnlyTextBox" />	
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" /></td>
								<td>
									<s:fielderror fieldName="bean.vesselName" /> 
									<s:textfield name="bean.vesselName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
							</tr>
							<tr>								
								<td nowrap="nowrap"><g:Fieldlabel text="Agent" /></td>
								<td>
									<s:fielderror fieldName="bean.agentName" /> 
									<s:textfield name="bean.agentName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Payment Status" /></td>
								<td>
									<s:fielderror fieldName="bean.paymentRealizeFlag" /> 
									<s:textfield name="bean.paymentRealizeFlag" size="17" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
							</tr>
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text=" Filed Shift" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.no_of_shift" />
									<s:textfield name="bean.no_of_shift" size="25" readonly="true" cssClass="readOnlyTextBox" />									
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Hours" /></td>
								<td>
									<s:fielderror fieldName="bean.no_of_hours" /> 
									<s:textfield name="bean.no_of_hours" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />									
								</td>	
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Tonnage" /></td>
								<td>
									<s:fielderror fieldName="bean.total_tonnes" /> 
									<s:textfield name="bean.total_tonnes" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Package" /></td>
								<td>
									<s:fielderror fieldName="bean.packages" /> 
									<s:textfield name="bean.packages" size="17" readonly="true" cssClass="readOnlyTextBox" /> 						
								</td>	
							</tr>
							<!-- R3 End -->	
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Balance" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.balance_Usage" />
									<s:textfield name="bean.balance_Usage" size="14" readonly="true"  cssClass="readOnlyTextBox" />	
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Actual" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.actualUsage" />
									<s:textfield name="bean.actualUsage" size="14" readonly="true"  cssClass="readOnlyTextBox" />	
								</td>								
							</tr>
							<!-- R4 End -->																		
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				<div class="tabbertab" style="height:300px;overflow: auto;" >
				<H2>Usage</H2>
				<table>
				<!-- R1 Start -->
				<!-- Hidden Field (Composite PK):: cfs_no, usage_srl_no -->
				    <s:hidden name="equipmentUsageEBean.eq_hire_assm_id" />
	                <s:hidden name="equipmentUsageEBean.hire_assm_srl_no" />
					<s:hidden name="equipmentUsageEBean.cfs_no"/>	        
					<s:hidden name="equipmentUsageEBean.usage_srl_no"/>								
					
					
					<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
					<s:hidden name="equipmentUsageEBean.created_by" />
					<s:hidden name="equipmentUsageEBean.created_on" />
					<s:hidden name="equipmentUsageEBean.tran_type" value="S"/>
					<s:hidden name="equipmentUsageEBean.idle_flag" value="N"/>
					<!-- s:hidden name="resourceEquipmentAllocationDOFDEBean.zone_id" /-->
					<s:hidden name="allocEqEditflag"/>
				
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.equipTypeDesc" />
						<s:textfield name="equipmentUsageEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="equipmentUsageEBean.equip_type_cd"/>	
						<g:Lookup 
								  lookupID="lookup_EqDesc"
						          fieldNames="eqTypeDesc,equip_no,equip_type_cd"
								  columnNames="Equipment Type,Equipment No."
							      textFieldNames="equipmentUsageEBean.equipTypeDesc,equipmentUsageEBean.equip_no,equipmentUsageEBean.equip_type_cd"
							      actionName="EquipmentUsageAction.action" task="lookupEquipmentDesc" 
								  lookupTitle="Equipment Type"
								  paramLists="bean.equip_type_cd" 
					              paramFieldNames="Resource Indent Id"
							      height="200"
							      width="230"
						/>
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="equipmentUsageEBean.equip_no" /> 
						<s:textfield name="equipmentUsageEBean.equip_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>	
				</tr>
				
				<!-- R1 End -->	
				<!-- R2 Start -->
				<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Location" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.location_cd" />
						<s:textfield name="equipmentUsageEBean.locationDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
						<s:hidden name="equipmentUsageEBean.location_cd"/>
						<s:hidden name="equipmentUsageEBean.no_of_shifts"/>
						<s:hidden name="equipmentUsageEBean.no_of_hrs"/>
						<g:Lookup 
								  lookupID="lookup_Location"
						          fieldNames="location_name,location_cd"
								  columnNames="Location"
							      textFieldNames="equipmentUsageEBean.locationDesc,equipmentUsageEBean.location_cd"
							      actionName="EquipmentUsageAction.action" task="lookupLocationDesc" 
								  lookupTitle="Location"
							      height="200"
							      width="230"
						/>
					</td>					
					<td nowrap="nowrap" ><g:Fieldlabel text="Shift" /></td>
					<td>
						<s:select name="equipmentUsageEBean.shift" label="Shift"
							list="shiftFlagDesc" listKey="key" listValue="value" headerKey="1"
						/>
					</td>					
				</tr>
				<!-- R2 End -->	
				<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="From Time" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.from_time_s" /> 
						<s:textfield tabindex="1" name="equipmentUsageEBean.from_time_s" size="20" maxLength="20" onblur='check_date(this,16)' /> 
						
						<input type=button class=calB onclick="g_Calendar.show(event,'equipmentUsageEBean.from_time_s',true,'dd-mm-yyyy')">						
						<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
					</td>
					<td nowrap="nowrap" ><g:Fieldlabel text="To Time" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="equipmentUsageEBean.to_time_s" /> 
						<s:textfield tabindex="2" name="equipmentUsageEBean.to_time_s" size="20" maxLength="20" onblur='check_date(this,16)' /> 
						
						<input type=button class=calB onclick="g_Calendar.show(event,'equipmentUsageEBean.to_time_s',true,'dd-mm-yyyy')">						
						<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
					</td>	
				</tr>
				<!-- R2 End -->	
				<!-- R3 Start -->
				<!-- tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="No of Shift" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.no_of_shifts" />
						<s:textfield name="equipmentUsageEBean.no_of_shifts" size="5" maxLength="5" onkeyup="decimalCheck(this)" />
					</td>
					
					<td nowrap="nowrap" ><g:Fieldlabel text="No of Hours" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.no_of_hrs" />
						<s:textfield name="equipmentUsageEBean.no_of_hrs" size="8" maxLength="8" onkeyup="numberCheck(this)" />
					</td>
					
				</tr -->
				<!-- R3 End -->	
				
				<!-- R3 Start -->
				<tr>
				<td nowrap="nowrap" >
					<div id="id_no_ton_nonmand"  >
					<g:Fieldlabel text="No of Tonnes" isRequired="false"/>
					</div>
					
					<div id="id_no_ton_mand"  >
					<g:Fieldlabel text="No of Tonnes" isRequired="true"/>
					</div>
				</td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.tons_handled" />
						<s:textfield name="equipmentUsageEBean.tons_handled" size="14" maxLength="14" onkeyup="decimalCheck2(this)" /><!--  -->
					</td>
					
					<td nowrap="nowrap" >
						<div id="id_no_hoist_nonmand"  >
						<g:Fieldlabel text="No. of Hoist" isRequired="false"/>
						</div>
						
						<div id="id_no_hoist_mand"  >
						<g:Fieldlabel text="No. of Hoist" isRequired="true"/>
						</div>
					</td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.no_of_hoist" />
						<s:textfield name="equipmentUsageEBean.no_of_hoist" size="5" maxLength="5" onkeyup="numberCheck(this)" /><!--  -->
					</td>
					
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
				<td nowrap="nowrap" >
					<div id="id_pack_nonmand"  >
					<g:Fieldlabel text="No of Packages"  isRequired="false"/>
					</div>
					
					<div id="id_pack_mand"  >
					<g:Fieldlabel text="No of Packages"  isRequired="true"/>
					</div>
				</td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.no_of_pack" />
						<s:textfield name="equipmentUsageEBean.no_of_pack" size="5" maxLength="5" onkeyup="numberCheck(this)"  /><!--  -->
					</td>
					
					<td nowrap="nowrap" ><g:Fieldlabel text="Tonnes per Hoist" /></td>
					<td width="300">
						<s:fielderror fieldName="equipmentUsageEBean.tonnes_per_hoist" />
						<s:textfield name="equipmentUsageEBean.tonnes_per_hoist" size="8" maxLength="8" readonly="true" cssClass="readOnlyTextBox" />
					</td>
					
				</tr>
				<!-- R4 End -->								
			</table>			
			<table width="100%">
				<tr>
				 	<td align="right">	 		
						<g:MultiEntryButton tabindex="3" task="onOkClickForEquipmentUsageOnEditPage" buttonId="equipment.transaction.equipmentUsage.detailtab.ok" buttonLabel="OK" gridID="equipmentUsage_grid_id" />
				
					</td>
			 	</tr>	 
		   </table>	
		
		<g:Grid tableLabel="Equipment Usage List"
		    fieldNames="equipTypeDesc,equip_no,shiftTypeDesc,from_time_s,to_time_s,locationDesc"
			columnNames="Equipment Type,Equipment No,Shift,From Time,To Time,Location"
			columnLengths="10,20,10,15,15,30"
			hyperLinkdField="equipTypeDesc" primaryKeys="eq_hire_assm_id,hire_assm_srl_no,usage_srl_no"
			actionName="EquipmentUsageAction.action" task="onGridClickForEquipmentUsageOnEditPage" 
			gridID="equipmentUsage_grid_id"
	        tableHeightInPx="160"   
		/>	
		
		<!-- g:Grid tableLabel="Equipment Usage List"
		    fieldNames="equipTypeDesc,equip_no,shiftTypeDesc,from_time_s,to_time_s,locationDesc"
			columnNames="Equipment Type,Equipment No,Shift,From Time,To Time,Location"
			columnLengths="10,20,10,15,15,30"
			hyperLinkdField="equipTypeDesc" primaryKeys="eq_hire_assm_id,hire_assm_srl_no,usage_srl_no"
			actionName="EquipmentUsageAction.action" task="onGridClickForEquipmentUsageOnEditPage" 
			gridID="equipmentUsage_grid_id"
	        tableHeightInPx="160" 
	        
	        deleteLink="EquipmentUsageAction.action"
			deleteLinkTask="onGridDeleteClickForEquipmentUsage"
			deleteLinkToolTip="Click to Delete this Equipment Usage"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/ -->
	
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.equipmentUsage.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Usage show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script type="text/javascript" language="javascript">

	setInitialiseDetail();
	function  setInitialiseDetail()
	{
		
		document.getElementsByName('equipmentUsageEBean.tonnes_per_hoist')[0].value = document.getElementsByName('bean.tonnes_per_hoist')[0].value;
		
		   if(document.getElementsByName('bean.no_of_shift')[0].value == null || document.getElementsByName('bean.no_of_shift')[0].value =="")
			{
			   document.getElementsByName('equipmentUsageEBean.no_of_shifts')[0].disabled=true;
			}
		   else{
			   document.getElementsByName('equipmentUsageEBean.no_of_shifts')[0].value = document.getElementsByName('bean.no_of_shift')[0].value;
		   }
		   
		   if(document.getElementsByName('bean.no_of_hours')[0].value == null || document.getElementsByName('bean.no_of_hours')[0].value =="")
			{
			   document.getElementsByName('equipmentUsageEBean.no_of_hrs')[0].disabled=true;
			}
		   else{
			   document.getElementsByName('equipmentUsageEBean.no_of_hrs')[0].value = document.getElementsByName('bean.no_of_hours')[0].value;
		   }
		   
		   if(document.getElementsByName('bean.no_of_hoist')[0].value == null || document.getElementsByName('bean.no_of_hoist')[0].value =="")
			{
			   document.getElementsByName('equipmentUsageEBean.no_of_hoist')[0].disabled=true;
			}
		   /* else{
			   document.getElementsByName('equipmentUsageEBean.no_of_hoist')[0].value = document.getElementsByName('bean.no_of_hoist')[0].value;
			   document.getElementById('id_no_hoist_nonmand').style.display = "none";
		       document.getElementById('id_no_hoist_mand').style.display = "block";
		   } */
		   
		   if(document.getElementsByName('bean.packages')[0].value == null || document.getElementsByName('bean.packages')[0].value =="")
			{
			   document.getElementsByName('equipmentUsageEBean.no_of_pack')[0].disabled=true;
			}
		   /* else{
			   document.getElementsByName('equipmentUsageEBean.no_of_pack')[0].value = document.getElementsByName('bean.packages')[0].value;
			   document.getElementById('id_pack_nonmand').style.display = "none";
		       document.getElementById('id_pack_mand').style.display = "block";
		   } */
		   
		   if(document.getElementsByName('bean.total_tonnes')[0].value == null || document.getElementsByName('bean.total_tonnes')[0].value =="")
			{
			   document.getElementsByName('equipmentUsageEBean.tons_handled')[0].disabled=true;
			}
		   /* else{
			   document.getElementsByName('equipmentUsageEBean.tons_handled')[0].value = document.getElementsByName('bean.total_tonnes')[0].value;
			   document.getElementById('id_no_ton_nonmand').style.display = "none";
		       document.getElementById('id_no_ton_mand').style.display = "block";
		   } */
		   
	}
	onload();
	function onload(){
		if(document.getElementsByName('bean.tonnes_per_hoist')[0].value != null && document.getElementsByName('bean.tonnes_per_hoist')[0].value != "")
		{ 
			document.getElementById('id_no_hoist_nonmand').style.display = "none";
		    document.getElementById('id_no_hoist_mand').style.display = "block";
		    document.getElementById('id_pack_nonmand').style.display = "none";
		    document.getElementById('id_pack_mand').style.display = "block";
		    document.getElementById('id_no_ton_nonmand').style.display = "none";
		    document.getElementById('id_no_ton_mand').style.display = "block";
		}else{
			document.getElementById('id_no_hoist_nonmand').style.display = "block";
		    document.getElementById('id_no_hoist_mand').style.display = "none";
		    document.getElementById('id_pack_nonmand').style.display = "block";
		    document.getElementById('id_pack_mand').style.display = "none";
		    document.getElementById('id_no_ton_nonmand').style.display = "block";
		    document.getElementById('id_no_ton_mand').style.display = "none";
		}
	}

	function numberCheck(ObjCtrl)
	{
		var noHoist = document.getElementsByName('equipmentUsageEBean.no_of_hrs')[0].value;
		var tonPerHoist = document.getElementsByName('equipmentUsageEBean.tonnes_per_hoist')[0].value;
		
		if(ObjCtrl.value.indexOf('.')>=0)
			{
			 ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
			 return false;	
			}
		  
		  if(isNaN(ObjCtrl.value) || parseInt(ObjCtrl.value)<0){
				ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
				return;
			}	
		//document.getElementsByName('equipmentUsageEBean.tons_handled')[0].value = parseFloat(noHoist)*parseFloat(tonPerHoist);
	}
	
	function decimalCheck(ObjCtrl)
	{  
	
		if(ObjCtrl.value.substring(ObjCtrl.value.indexOf('.')) !='.' && ObjCtrl.value.indexOf('.')>=0 && ObjCtrl.value.substring(ObjCtrl.value.indexOf('.')+1) != 5)
		{
		 ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
		 return false;	
		}
	
		if((isNaN(ObjCtrl.value) || parseFloat(ObjCtrl.value)<0) && ObjCtrl.value!='.'){
			ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
			return;
		}
		
	}
	
	
	function decimalCheck2(ObjCtrl)
	{
	    if(ObjCtrl.value=='.')return true;
		if(isNaN(ObjCtrl.value) || parseFloat(ObjCtrl.value)<0){
			ObjCtrl.value = ObjCtrl.value.substring(0,ObjCtrl.value.length-1);
			return;
		}	
	}

</script>
</html>