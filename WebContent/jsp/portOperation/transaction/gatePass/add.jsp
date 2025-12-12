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
	<s:form action="GatePassAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<!-- Page Modification has been done by PROSENJIT on 28.08.2012,as instructed by Subhabrata da -->
		
		<div align="center" ><div align="left" style="width:100%;" id="tabberidx" >
		<div style="height:240px; overflow: auto;">
		
		<!--Header starts-->
		
		<table>	
		<!-- R1 Start -->		
			<tr>
			
				<td width="190"><g:Fieldlabel text="Gate Pass Type" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.document_type" /> 
					<s:select name="bean.document_type" label="Voyage Status" id="passType"
						list="documentDesc" listKey="key" listValue="value" headerKey="M"
						onchange="enableManVehicle()"
					/>
				</td>
				
			</tr>
		<!-- R1 End -->
		<!-- R2 Start -->		
			<tr>
				<td width="190"><g:Fieldlabel text="Concession" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.concession_flag" /> 
					<s:select name="bean.concession_flag" label="Concession" 
						list="concessionDesc" listKey="key" listValue="value" headerKey="N"
						onchange="concessYesNo()"
					/>
				</td>
				
				<td width="190">
					<div id='magicDiv_concessionPct_div_Y1' style='display:none'>
					<g:Fieldlabel text="Concession Percentage" isRequired="true" />
					</div>
				</td>
				<td width="190">
					<div id='magicDiv_concessionPct_div_Y2' style='display:none'>
					<s:fielderror fieldName="bean.concession_pct" /> 
					<s:textfield name="bean.concession_pct" size="8" maxlength="5" cssClass="rightToLeft"/> 
					<g:Fieldlabel text="%" isRequired="false" />
					</div>
				</td>
			</tr>
		<!-- R2 End -->
		<!-- R3 Start -->		
			<tr>
				<td width="190"><g:Fieldlabel text="VIP" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.vip_flag" /> 
					<s:select name="bean.vip_flag" label="VIP"
						list="vipDesc" listKey="key" listValue="value" headerKey="Y"
					/>
				</td>
				<td width="190"><g:Fieldlabel text="Valid Till" isRequired="true" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.valid_till_s" /> 
					<s:textfield name="bean.valid_till_s" readonly="true" size="13"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.valid_till_s',false,'dd-mm-yyyy')">  
				</td>
			</tr>
		<!-- R4 Start -->		
			<!-- <tr>
				 <td width="190"><g:Fieldlabel text="Amount to Be Paid" isRequired="true" /></td>
				<td width="190">
				    <s:fielderror fieldName="bean.amt_to_be_paid" /> 
				    <s:textfield name="bean.amt_to_be_paid" size="18" maxlength="15" cssClass="rightToLeft" />
				</td>
			</tr>-->
			
		<!-- R5 Start -->	
			<tr>		
				<td width="190">					
					<div id='magicDiv_manVehicleType_div_M1' style='display:none'>
					<g:Fieldlabel text="Man Name" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V1' style='display:none'>
					<g:Fieldlabel text="Vehicle Type" isRequired="false" />
					</div>
				</td>
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M2' style='display:none'>
				    <s:fielderror fieldName="bean.man_name" /> 
				    <s:textfield name="bean.man_name" size="22" maxlength="50"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V2' style='display:none'>
					<s:fielderror fieldName="bean.vehicle_type" /> 
					<s:textfield name="bean.vehicleTypeDesc" size="20"  readonly="true" cssClass="readOnlyTextBox" />				    				  
				    <s:hidden name="bean.vehicle_type" />
					<g:Lookup 
							lookupID="vehicleType_Lookup"
							fieldNames="veh_type,veh_type_id"
							columnNames="Vehicle Type"
							textFieldNames="bean.vehicleTypeDesc,bean.vehicle_type"
							actionName="GatePassAction.action" task="vehicleTypeLookup" 
							lookupTitle="Vehicle Type"
							height="250"
							width="300"	
					/>
					</div>
				</td>
					
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M3' style='display:none'>
					<g:Fieldlabel text="Designation" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V3' style='display:none'>
					<g:Fieldlabel text="Gate Pass Category" isRequired="false" />
					</div>
				</td>
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M4' style='display:none'>
				    <s:fielderror fieldName="bean.designation" /> 
				    <s:textfield name="bean.designation" size="22" maxlength="20"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V4' style='display:none'>
					<s:fielderror fieldName="bean.gate_pass_category" /> 					
					<s:textfield name="bean.gatePassCategoryDesc" size="20"  readonly="true" cssClass="readOnlyTextBox" />				    				  
				    <s:hidden name="bean.gate_pass_category" />
				    <s:hidden name="bean.activeFlagDescGatepass" />					 
					<g:Lookup 
							lookupID="gatePassCategory_Lookup"
							fieldNames="gate_pass_category,activeFlagDesc,gate_pass_category_cd"
							columnNames="Gate Pass Category,Active"
							textFieldNames="bean.gatePassCategoryDesc,bean.activeFlagDescGatepass,bean.gate_pass_category"
							actionName="GatePassAction.action" task="gatePassCategoryLookup" 
							lookupTitle="Gate Pass Category"
							height="250"
							width="300"											     
					/>		
					</div>		
				</td>
			</tr>			
		<!-- R5 End -->	
		
		<!-- R6 Start -->				
			<tr>
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M5' style='display:none'>
					<g:Fieldlabel text="Organization" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V5' style='display:none'>
					<g:Fieldlabel text="Issuing Checkpost" isRequired="false" />
					</div>
				</td>
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M6' style='display:none'>
				    <s:fielderror fieldName="bean.organization_name" /> 
				    <s:textfield name="bean.organization_name" size="22" maxlength="50"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V6' style='display:none'>
					<s:fielderror fieldName="bean.issueing_checkpost" /> 
					<s:textfield name="bean.checkPost" size="20"  readonly="true" cssClass="readOnlyTextBox" />				    				  
				    <s:hidden name="bean.issueing_checkpost" />
				    <s:hidden name="bean.activeFlagDescCheckpost" />
					<g:Lookup 
							lookupID="checkpost_Lookup"
							fieldNames="gate_pass_category,activeFlagDesc,gate_pass_category_cd"
							columnNames="Issuing Checkpost,Active"
							textFieldNames="bean.checkPost,bean.activeFlagDescCheckpost,bean.issueing_checkpost"
							actionName="GatePassAction.action" task="checkpostLookup" 
							lookupTitle="Issuing Checkpost"
							height="250"
							width="300"											     
					/>
					</div>
				</td>
			
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M7' style='display:none'>
					<g:Fieldlabel text="ID No." isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V7' style='display:none'>
					<g:Fieldlabel text="Validity of Gatepass" isRequired="false" />
					</div>
				</td>
				
				
				
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M8' style='display:none'>
				    <s:fielderror fieldName="bean.document_id" /> 
				    <s:textfield name="bean.document_id" size="20" maxlength="15"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V8' style='display:none'>
					<s:fielderror fieldName="bean.gatepass_validity" /> 
					<s:textfield name="bean.gatepassValidityDesc" size="20"  readonly="true" cssClass="readOnlyTextBox" />				    				  
				    <s:hidden name="bean.gatepass_validity" />
				    <s:hidden name="bean.activeFlagDesc" />
					<g:Lookup 
							lookupID="validityPassLookup"
							fieldNames="gate_pass_category,activeFlagDesc,gate_pass_category_cd"
							columnNames="Validity of Gatepass,Active"
							textFieldNames="bean.gatepassValidityDesc,bean.activeFlagDesc,bean.gatepass_validity"
							actionName="GatePassAction.action" task="validityPassLookup" 
							lookupTitle="Validity of Gatepass"
							height="250"
							width="300"											     
					/>
					</div>
				</td>
				
			</tr>
			
			<tr>
			    <td width="190">
			    <div id='magicDiv_manVehicleType_div_V20' style='display:none'>
			    <g:Fieldlabel text="Gate Pass Area" isRequired="true" />
			    </div>
			    </td>
			    
				<td width="190">
				 <div id='magicDiv_manVehicleType_div_V19' style='display:none'>
					<s:fielderror fieldName="bean.gate_pass_area_id" /> 
					<s:select name="bean.gate_pass_area_id" label="Gate Pass Area" id="gatePassArea"
						list="gatePassAreaDesc" listKey="key" listValue="value" headerKey="I"
					/>
				 </div>
				</td>
			</tr>
			
			<tr>
			<td width="190">
					<div id='magicDiv_manVehicleType_div_M9' style='display:none'>
					<g:Fieldlabel text="ID Type" isRequired="false" />
					</div>
				</td>
				
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M10' style='display:none'>
				    <s:fielderror fieldName="bean.id_type" /> 
				    <s:textfield name="bean.id_type" size="22" maxlength="50"  />
				    </div>
			</tr>
		<!-- R6 End -->
			
		<!-- R7 Start -->			
			<tr>	
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M11' style='display:none'>
					<g:Fieldlabel text="Approved By" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V11' style='display:none'>
					<g:Fieldlabel text="Driver Name" isRequired="false" />
					</div>
				</td>
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M12' style='display:none'>
				    <s:fielderror fieldName="bean.authorized_by" /> 
				    <s:textfield name="bean.authorized_by" size="20" maxlength="10"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V12' style='display:none'>
				    <s:fielderror fieldName="bean.driver_name" /> 
				    <s:textfield name="bean.driver_name" size="22" maxlength="10"  />
				    </div>
				</td>
				
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M13' style='display:none'>
					<g:Fieldlabel text="Approved Date" isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V13' style='display:none'>
					<g:Fieldlabel text="Driver License Id" isRequired="false" />
					</div>
				</td>
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M14' style='display:none'>
					<s:fielderror fieldName="bean.authorized_on_s" /> 
					<s:textfield name="bean.authorized_on_s" readonly="true" size="13"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB  id="appDate" 
					 onclick="g_Calendar.show(event,'bean.authorized_on_s',false,'dd-mm-yyyy')">  
					 </div>
					 
					 <div id='magicDiv_manVehicleType_div_V14' style='display:none'>
				    <s:fielderror fieldName="bean.driver_license" /> 
				    <s:textfield name="bean.driver_license" size="22" maxlength="10"  />
				    </div>
				</td>
			</tr>
		<!-- R7 End -->
			
		<!-- R8 Start -->			
			<tr>	
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M15' style='display:none'>
					<g:Fieldlabel text="Approval Letter No." isRequired="false" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V15' style='display:none'>
					<g:Fieldlabel text="Cleaner Name" isRequired="false" />
					</div>
				</td>
				
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M16' style='display:none'>
				    <s:fielderror fieldName="bean.approval_letter_no" /> 
				    <s:textfield name="bean.approval_letter_no" size="20" maxlength="15"  />
				    </div>
				    
				    <div id='magicDiv_manVehicleType_div_V16' style='display:none'>
				    <s:fielderror fieldName="bean.cleaner_name" /> 
				    <s:textfield name="bean.cleaner_name" size="22" maxlength="10"  />
				    </div>
				</td>
					
				<td width="190">
					<div id='magicDiv_manVehicleType_div_M17' style='display:none'>
					<g:Fieldlabel text="Purpose" isRequired="false" />
					</div>
				</td>
				<td width="190">
				    <div id='magicDiv_manVehicleType_div_M18' style='display:none'>
				    <s:fielderror fieldName="bean.remarks" /> 
				    <s:textfield name="bean.remarks" size="20" maxlength="15"  />
				    </div>
				</td>
			</tr>
		<!-- R8 End -->	
		
		<!-- R9 Start -->					
			<tr>
				<td width="190"><g:Fieldlabel text="Driving&nbsp;License&nbsp;Validity&nbsp;Date" isRequired="false" /></td>
				<td width="190">
					<s:fielderror fieldName="bean.driving_license_validity_date_s" /> 
					<s:textfield name="bean.driving_license_validity_date_s" readonly="true" size="13"
					         cssClass="readOnlyTextBox" />	
					 <input type=button class=calB onclick="g_Calendar.show(event,'bean.driving_license_validity_date_s',true,'dd-mm-yyyy')"> 
				</td>
				
			</tr>
			
			</table>
			
			</div></div>
			</div>
		<!--Header ENDs-->
			<table width=100% >
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.gatePass.add.save" buttonLabel="Save" />
					</td>
				</tr>
				<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Gate Pass Show" 
				                 task="show" />	          
				</td>
				</tr>
			
			</table>
		<br>
	</s:form>
	
	
	<!-- Modification has been done by PROSENJIT on 29.08.2012,as instructed by Subhabrata da -->
	<g:Grid tableLabel="Gate Pass added by this user after his/her last login:"
	    fieldNames="documentDesc,concessionDesc,concession_pct,vipDesc,valid_till_s,amt_to_be_paid,statusFlagDesc"
		columnNames="Gate Pass Type,Concession,Concession Percentage,VIP,Valid Till,Amount to Be Paid,Status"
		columnLengths="12,10,10,10,12,15,10"
		hyperLinkdField="documentDesc" primaryKeys="gate_pass_document_number"
		actionName="GatePassAction.action" task="edit" 
		tableHeightInPx="150"		
		conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
	/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
	
	<!-- Magic Div has been added by PROSENJIT on 03.09.2012, as instructed by Subhabrata da. -->
	<script type="text/javascript"  language="javascript">
	magicDiv("bean.document_type",false,"W","manVehicleType_div"); //Initially the fields won't appear.
	
	function enableManVehicle(){
			
		magicDiv("bean.document_type",false,"Z","manVehicleType_div"); //If other than M(Man type)/V(Vehicle type), then also disappear.
		
		}		
	</script>
	
	<script type="text/javascript"  language="javascript">
		
		magicDiv("bean.concession_flag",false,"N","concessionPct_div");		//Initially Textfield won't appear.
		
		function concessYesNo(){
			magicDiv("bean.concession_flag",false,"N","concessionPct_div"); //If flag is 'No',then also disappear.
						
		}
	</script>
		
	
</html>