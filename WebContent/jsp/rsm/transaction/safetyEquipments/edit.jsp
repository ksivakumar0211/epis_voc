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

	<br>
	<s:form action="SafetyEquipmentsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="false" readonly="true" cssClass="readOnlyTextBox"/> 
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpVcnHeader" -->
<!-- 					          fieldNames="calinv_vcn" -->
<!-- 							  columnNames="VCN" -->
<!-- 						      textFieldNames="bean.vcn" -->
<!-- 						      actionName="SafetyEquipmentsAction.action"  -->
<!-- 						      task="lookUpVcn"  -->
<!-- 							  lookupTitle="VCN" -->
<!-- 						      height="200" -->
<!-- 						      width="400" -->
<!-- 						/> -->
				</td>
				
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="30" readonly="false" readonly="true" cssClass="readOnlyTextBox"/> 
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpUnNoHeader" -->
<!-- 					          fieldNames="imdg_un_no" -->
<!-- 							  columnNames="VCN" -->
<!-- 						      textFieldNames="bean.imdg_un_no" -->
<!-- 						      actionName="SafetyEquipmentsAction.action"  -->
<!-- 						      task="lookUpUnNo"  -->
<!-- 							  lookupTitle="UN No." -->
<!-- 						      height="200" -->
<!-- 						      width="400" -->
<!-- 						/> -->
				</td>
			
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.equipment_type_cd" /> 
					<s:textfield name="bean.equipment_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.equipment_type_cd" /> 
					<s:hidden name="bean.equipment_id" /> 
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpEquipmentTypeHeader" -->
<!-- 					          fieldNames="equip_type_desc,equip_type_cd" -->
<!-- 							  columnNames="Equipment Type" -->
<!-- 						      textFieldNames="bean.equipment_name,bean.equipment_type_cd" -->
<!-- 						      actionName="SafetyEquipmentsAction.action"  -->
<!-- 						      task="lookUpEquipmentType"  -->
<!-- 							  lookupTitle="Equipment Type" -->
<!-- 						      height="200" -->
<!-- 						      width="400" -->
<!-- 						/> -->
					
				</td>
			
				<td><g:Fieldlabel text="Number of equipments required" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.equipments_required" /> 
					<s:textfield name="bean.equipments_required" size="10" maxlength="20" readonly="false" /> 
				</td>
			</tr>
						
			
			<tr>
				<td><g:Fieldlabel text="From Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.from_date_s" />
					<s:textfield name="bean.from_date_s" readonly="true" size="20" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.from_date_s',true,'dd-mm-yyyy')"> 
				</td>	
				
				<td><g:Fieldlabel text="To Date" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.to_date_s" />
					<s:textfield name="bean.to_date_s" readonly="true" size="20" cssClass="readOnlyTextBox" />					 
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.to_date_s',true,'dd-mm-yyyy')"> 
				</td>	
			
			</tr>	
			
			<tr>
				<!-- <td><g:Fieldlabel text="Location" isRequired="true" /></td> 
				<td width="350">
					<s:fielderror fieldName="bean.location_name" /> 
					<s:textfield name="bean.location_name" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.location_cd" /> 
				-->	
					
<%-- 					<g:Lookup  --%>
<!-- 							  lookupID="lookUpLocationHeader" -->
<!-- 					          fieldNames="location_name,location_cd" -->
<!-- 							  columnNames="Location" -->
<!-- 						      textFieldNames="bean.location_name,bean.location_cd" -->
<!-- 						      actionName="SafetyEquipmentsAction.action"  -->
<!-- 						      task="lookUpLocation"  -->
<!-- 							  lookupTitle="Location" -->
<!-- 						      height="200" -->
<!-- 						      width="400" -->
<!-- 						/> -->
					
				</td>				
				
				<td><g:Fieldlabel text="Equipments Availability" isRequired="false" /></td>
				<td width="350">
						<s:fielderror fieldName="bean.available" /> 
						<s:textarea name="bean.available" rows="3" cols="30" onkeypress="return imposeTextAreaMaxLength(event, this, 256);"  readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			</tr>		
			
			<!-- R1 End -->
			
			
			<tr>
				
				<td colspan="4" align="right"/>	
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.safetyEquipments.add" buttonLabel="Save" />
				</td>
				
			</tr>
			
		</table>
			<!--  
			<br>
			<br> <b>Safety Equipments required as per IMO / Safety Regulation of Port - </b><br>
			<%= session.getAttribute("equipmentsAsPerIMO")%>
			<br>
			-->
			<!--
			<br>
			<td> <b>Safety Equipments required as per Agent Document - </b>
			<br>
			<!%= session.getAttribute("equipmentsAsPerAgent")%>
			
			<br>
			<td><g:Fieldlabel text="Equipments Availble" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.equipments_availability_status" label="Equipments Checked"
								list="equipmentsAvailabilityStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.equipments_availability_status','','','equipments checked')"
						/>
			</td>
			
			<br>
			<td><g:Fieldlabel text="Remarks on Equipments availability" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.equipments_remarks" size="50" maxlength="500" readonly="false"/> 
				</td>
			<br>
			<tr>
				<td colspan="4" align="left">
					<g:SubmitButton buttonId="rsm.transaction.safetyEquipments.edit.save" buttonLabel="Save" />
				</td>
				<td colspan="4" align="left">
				</td>
			</tr>
			<br>
			<br>
			<tr>	
				<td><g:Fieldlabel text= "In case of non-availabilty of Equipments, send notice" isRequired="false" /></td>
			
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.safetyEquipments.edit.send" buttonLabel="Send" />
				</td>
			</tr>
			
			-->
			
	</s:form>

	<br>
	<table width="100%">
		<tr>
				<td colspan="4" align="right"/>
				<td align="right">	          
					<g:QuickLink text="Back to Safety Equipments Availability Show" task="show" />	          
				</td>
		</tr>
	</table>

	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>