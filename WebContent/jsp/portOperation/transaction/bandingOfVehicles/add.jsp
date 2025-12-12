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
	<s:form action="BandingOfVehiclesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="250"><g:Fieldlabel text="Ban Type"  isRequired="true"/></td>
				<td width="290">
					<s:fielderror fieldName="bean.banding_type" /> 
					<s:select name="bean.banding_type" label="Banding Type"
						list="bandingTypeDesc" listKey="key" listValue="value" headerKey="S"
						onchange="enableManVehicle()"
					/>
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>	
				<td width="250">
					<div id='magicDiv_manVehicleType_div_P1' style='display:none'>
					<g:Fieldlabel text="Person Name" isRequired="true" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V1' style='display:none'>
					<g:Fieldlabel text="Vehicle Number" isRequired="true" />
					</div>
				</td>
				
				<td width="250">
					<div id='magicDiv_manVehicleType_div_P2' style='display:none'>
					<s:fielderror fieldName="bean.banned_person_nm" /> 
					<s:textfield name="bean.banned_person_nm" size="35" maxlength="100"/>
					</div>
					
					<div id='magicDiv_manVehicleType_div_V2' style='display:none'>
					<s:fielderror fieldName="bean.banned_vech_no" /> 
					<s:textfield name="bean.banned_vech_no" size="20" maxlength="10"/> 
					</div> 
				</td>
				
				<td width="290">
					<div id='magicDiv_manVehicleType_div_P3' style='display:none'>
					<g:Fieldlabel text="Id Type" isRequired="true" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V3' style='display:none'>
					<g:Fieldlabel text="Vehicle Engine Number" isRequired="true" />
					</div>
				</td>
					
				<td width="290">
					<div id='magicDiv_manVehicleType_div_P4' style='display:none'>
					<s:fielderror fieldName="bean.bannded_person_id_type" /> 
					<s:textfield name="bean.bannded_person_id_type" size="20" maxlength="30"/> 
					</div>
					
					<div id='magicDiv_manVehicleType_div_V4' style='display:none'>
					<s:fielderror fieldName="bean.banned_vech_engine_no" /> 
				    <s:textfield name="bean.banned_vech_engine_no" size="20" maxlength="30" />
				    </div>
				</td>
			</tr>
			<!-- R3 Start -->
			
			<tr>	
				<td width="250">
					<div id='magicDiv_manVehicleType_div_P5' style='display:none'>
					<g:Fieldlabel text="Id No." isRequired="true" />
					</div>
					
					<div id='magicDiv_manVehicleType_div_V5' style='display:none'>
					<g:Fieldlabel text="Vehicle Chassis Number" isRequired="true" />
					</div>
				</td>
				
				<td width="290">
					<div id='magicDiv_manVehicleType_div_P6' style='display:none'>
					<s:fielderror fieldName="bean.bannded_person_id" /> 
					<s:textfield name="bean.bannded_person_id" size="20" maxlength="30"/> 
					</div>
					
					<div id='magicDiv_manVehicleType_div_V6' style='display:none'>
					<s:fielderror fieldName="bean.banned_vech_chassis_no" /> 
				    <s:textfield name="bean.banned_vech_chassis_no" size="20" maxlength="30" />
				    </div>
				</td>
			</tr>
			 <!-- R4 Start -->
			 
			 <tr>	
				<td><g:Fieldlabel text="Banned From Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.banned_from_dt_s" /> 
					<s:textfield name="bean.banned_from_dt_s" readonly="true"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.banned_from_dt_s',false,'dd-mm-yyyy')">
				</td>
			 
				<td><g:Fieldlabel text="Banned To Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.banned_to_dt_s" /> 
					<s:textfield name="bean.banned_to_dt_s" readonly="true"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.banned_to_dt_s',false,'dd-mm-yyyy')">
				</td>	
			</tr>
			<!-- R5 Start -->
			<tr>	
				<td><g:Fieldlabel text="Banned By" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.banded_by" /> 
				    <s:textfield name="bean.banded_by" size="20" maxlength="30" />
				</td>	
			 
				<td><g:Fieldlabel text="Reason" isRequired="false" /></td>
				<td>
						<s:fielderror fieldName="bean.banding_remarks" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.banding_remarks" cols="20" rows="2" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											  id="rejectReason" /> 
				</td>
			</tr>
			<!-- R6 Start -->
			<tr>	
				<td><g:Fieldlabel text="Ban Revoked By" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.banned_revoked_by" /> 
				    <s:textfield name="bean.banned_revoked_by" size="20" maxlength="30" />
				</td>
			</tr>
			
			
		</table>
		
	
	<table width="100%">
		<tr>
			<td align="right">
				<g:SubmitButton buttonId="portOperation.transaction.bandingOfVehicles.add.save" buttonLabel="Save" />
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Banding of Vehicles Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

	
	<g:Grid tableLabel="Banding of Vehicle added by this user after his/her last login"
	    fieldNames="bandingTypeDesc,banned_person_nm,bannded_person_id_type,bannded_person_id,banned_vech_no,banned_vech_engine_no,banned_vech_chassis_no,banned_from_dt_s,banned_to_dt_s,banded_by,banned_revoked_by,banding_remarks"
		columnNames="Ban Type,Banned Person Name,Person Id Type,Person Id,Vehicle Number,Vehicle Engine Number,Vehicle Chassis Number,Banned From Date,Banned To Date,Banned By,Ban Revoked By,Reason"
		columnLengths="8,8,8,8,8,8,8,9,9,8,8,8"
		hyperLinkdField="bandingTypeDesc" primaryKeys="banding_id"
		actionName="BandingOfVehiclesAction.action" task="edit" alternetText="No Banding of Vehicles Found"
		
		/> 
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
	<script type="text/javascript"  language="javascript">
		magicDiv("bean.banding_type",false,"W","manVehicleType_div"); //Initially the fields won't appear.
		
		function enableManVehicle(){
				
			magicDiv("bean.banding_type",false,"Z","manVehicleType_div"); //If other than M(Man type)/V(Vehicle type), then also disappear.
			
			}
	</script>

</html>