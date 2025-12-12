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
		<s:form action="LocoRequisitionAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
			<table>
			    <tr>
			       <td width="200px"><g:Fieldlabel text="IA/EA Number"  /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.ia_ea_no" /> 
					    <s:textfield name="bean.ia_ea_no" size="25"  />
					    <g:Lookup 
								  lookupID="lookIaEa"
						          fieldNames="ia_ea_no,quantity_weight,agent_name,cargo_cd_desc,vessel_no,party_cd,cargo_cd,vessel_name"
								  columnNames="IA/EA No,Cargo Quantity,Agent Name,cargo Desc"
							      textFieldNames="bean.ia_ea_no,bean.cargo_qty,bean.agentNm,bean.cargo_cd_desc,bean.vessel_no,bean.agent_cd,bean.cargo_cd,bean.vessel_name"
							      actionName="LocoRequisitionAction.action" 
							      task="lookUpIaEaNumnber" 
								  lookupTitle="IA/EA No"
							      height="500"
							      width="800"
							/>
					</td>
			    </tr>
			    <tr>
			    		<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
						<td width="300">
						   <s:fielderror  fieldName="bean.vessel_no" /> 
						   <s:textfield   name="bean.vessel_no" size="15" readonly="true" 	cssClass="readOnlyTextBox" /> 
						   <g:Lookup
											lookupID="lookUpForVslDtl"
											fieldNames="vessel_no,vessel_name"
											columnNames="Vessel No,Vessel Name"
											textFieldNames="bean.vessel_no,bean.vessel_name"
											actionName="LocoRequisitionAction.action"
											task="lookUpForVslDtl" lookupTitle="Vessel Info" height="200"
											width="350" />
						  </td>

							<td><g:Fieldlabel text="Vessel Name"  /></td>
							<td width="300">
							<s:fielderror  fieldName="bean.vessel_name" />
							 <s:textfield  name="bean.vessel_name" size="25" readonly="true" cssClass="readOnlyTextBox" />
				</tr>
				<!-- R1 Start -->
				<tr>				
					<td><g:Fieldlabel text="Indent&nbsp;Acceptance&nbsp;Date" isRequired="true" /></td>
				<td width="500">
					<s:fielderror fieldName="bean.ind_acp_ts_s" /> 
					<s:textfield name="bean.ind_acp_ts_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ind_acp_ts_s',true,'dd-mm-yyyy')" >
					</td>
					<td><g:Fieldlabel text="Indent&nbsp;Submission&nbsp;Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ind_sub_ts_s" /> 
					<s:textfield name="bean.ind_sub_ts_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ind_sub_ts_s',true,'dd-mm-yyyy')" >
					</td>
					</tr>
					<!-- R1 End -->
					<!-- R2 start -->
					<tr>
					<td><g:Fieldlabel text="Loco Number" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.loco_no" /> 
					    <s:textfield name="bean.loco_no" size="20" maxlength="10" />
					</td>
					<td><g:Fieldlabel text="Agent Name" isRequired="true" /></td>
					<td width="350px">
					    <s:fielderror fieldName="bean.agent_cd" /> 
					    <s:textfield name="bean.agentNm" size="40" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
					    <s:hidden name="bean.agent_cd" />
					    <g:Lookup 
						  lookupID="lookupAgent"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent Name"
					      textFieldNames="bean.agentNm,bean.agent_cd"
					      actionName="LocoRequisitionAction.action" task="lookupAgent" 
					      lookupTitle="Agent Name"
					      height="300"
					      width="350"
					      />
			</td>
					</tr>
					<!-- R2 end -->
					<!-- R3 Start -->
					<tr>
					<td><g:Fieldlabel text="Cargo Quantity" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.cargo_qty" /> 
					    <s:textfield name="bean.cargo_qty" size="20" maxlength="50" cssClass="rightToLeft"/><g:Fieldlabel text="   (in Tonnage)"  />
					</td>
					<td>  <g:Fieldlabel text="Cargo" /></td>
				    <td width="250">
							<s:fielderror fieldName="bean.cargo_cd" />
							<s:textfield name="bean.cargo_cd_desc" size="25" readonly="true" cssClass="readOnlyTextBox" />
							<s:hidden name="bean.cargo_cd"></s:hidden>
							<g:Lookup 
							    lookupID="lookUpCargo"
								fieldNames="cargo_cd_desc,cargo_cd" columnNames="Cargo"
								textFieldNames="bean.cargo_cd_desc,bean.cargo_cd"
								actionName="LocoRequisitionAction.action" task="lookUpCargo"
								lookupTitle="Cargo" height="200" width="350" />
					</td>
				 
					</tr>
					<!-- R3 End -->
					<!-- R4 Start -->
					<tr>
					<td><g:Fieldlabel text="Loco Hire Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.loco_hire_ts_s" /> 
					<s:textfield name="bean.loco_hire_ts_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.loco_hire_ts_s',true,'dd-mm-yyyy')" >
					</td>
					<td><g:Fieldlabel text="Loco Release Date" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.loco_rel_ts_s" /> 
					<s:textfield name="bean.loco_rel_ts_s" size="17" readonly="true"
					         cssClass="readOnlyTextBox" />     			
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.loco_rel_ts_s',true,'dd-mm-yyyy')" >
					</td>
					
					</tr>
					<!-- R4 End -->
					<!-- R5 Start -->
					<tr>
					<td><g:Fieldlabel text="Origin/Destination Station" isRequired="false" /></td>
					<td width="350px">
					    <s:fielderror fieldName="bean.from_stn_cd" /> 
					    <s:textfield name="bean.stnName" size="25" maxlength="50" readonly="true" cssClass="readOnlyTextBox"  />
					    <s:hidden name="bean.from_stn_cd" />
					    <g:Lookup 
						  lookupID="lookupStationCode"
				          fieldNames="stn_name,stn_cd"
						  columnNames="Station Name"
					      textFieldNames="bean.stnName,bean.from_stn_cd"
					      actionName="LocoRequisitionAction.action" task="lookupStationCode" 
					      lookupTitle="Station"
					      height="200"
					      width="200"
					      />
					</td>
					<td><g:Fieldlabel text="Remark" isRequired="false" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.remark" /> 
					    <s:textfield name="bean.remark" size="35" maxlength="50" />
					</td>		
				</tr>
				<!-- R5 End -->
			</table>
			</div>
			<table width="100%">	
				<tr>
					<td align="center">
						<g:SubmitButton buttonId="railwayOperation.transaction.locoRequisition.add.save" classStyle ="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Loco Requisition Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Loco Requisition "
		    fieldNames="loco_ind_no,ia_ea_no,ind_acp_ts_s,ind_sub_ts_s,loco_no,agentNm"
			columnNames="Loco Indent Number,IA/EA Number,Indent Acceptance Date,Indent Submission Date,Loco Number,Agent Name"
			columnLengths="15,20,15,15,15,25"
			hyperLinkdField="loco_ind_no" primaryKeys="loco_ind_no"
			actionName="LocoRequisitionAction.action" task="edit" 
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			tableHeightInPx="140"
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>