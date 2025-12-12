<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
String v_them = "";
model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
String usrNm = usrInfo.getUser_name();
String selectedZoneName = usrInfo.getSelectedZoneName();

v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)
	v_them="them_1";
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
<s:form action="ContainerModificationAction" method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />

		<table width="100%">
		   
		    <tr>
		    	<td width="150"><g:Fieldlabel text="Terminal IN/OUT" /></td>
		    	<td>
		    	<s:select name="seltio" label="Terminal IN/OUT"
						onchange="setchitno()"	list="selioDesc" listKey="key" listValue="value" headerKey="IN" />
		    	</td>
		    </tr>

			<tr>
				<td width="150"><g:Fieldlabel text="Chit No" /></td>
				<td width="280"><s:fielderror fieldName="bean.chit_no" /> 
				<s:textfield name="bean.chit_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" />
				</td>
				<td><g:Fieldlabel text="In Time" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.gate_in_date_time_s" /> 
				<s:textfield name="bean.gate_in_date_time_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
				<input type=button class=calB onclick="g_Calendar.show(event,'bean.gate_in_date_time_s',true,'dd-mm-yyyy')">
				</td>
				
			</tr>
			<tr>
			<td><g:Fieldlabel text="Vehicle No" isRequired="true" />
				</td>
				<td ><s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield name="bean.vehicle_no" size="20" maxlength="15" />
				</td>
			<td width="150"><g:Fieldlabel text="Imp/Exp/Trans" /></td>
				<td width="280"><s:select name="bean.imp_exp_trns" label="Imp/Exp/Trans"
						list="impExpTrnsDesc" listKey="key" listValue="value" headerKey="E" />
				</td>
			</tr>
			<tr>
						<td><g:Fieldlabel text="From Location" isRequired="true" /></td>
						<td><s:textfield name="bean.fromLocationName" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.from_loc_id" />
						<!--
						<s:fielderror fieldName="bean.fromLocationName" />
							<s:textfield name="bean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
								<s:hidden name="bean.from_loc_id" /> 
								
								<g:Lookup lookupID="lookUpLocationFrom"
											fieldNames="location_name,location_cd" 
											columnNames="From Location"
											textFieldNames="bean.fromLocationName,bean.from_loc_id"
											actionName="ContainerModificationAction.action"
											task="lookupFromLocation" 
											lookupTitle="From Location" 
											height="200"
											width="270" 
											paramFieldNames="To Location"
											paramLists="bean.to_loc_id"
											isParamListsNullable="Y"
								/>
								-->
								</td>
						
<%-- 						<td><g:Fieldlabel text="IA/EA No" /> --%>
<!-- 						<td > -->
<%-- 						<s:fielderror fieldName="bean.ia_ea_no" />  --%>
<%-- 						<s:textfield name="bean.ia_ea_no" size="30" maxlength="20" /> --%>
<!-- 						</td> -->
						<td  width="150"><g:Fieldlabel text="To Location" isRequired="false" /></td>
						<td  width="280">
						<s:fielderror fieldName="bean.toLocationName" />
							<s:textfield name="bean.toLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
								<s:hidden name="bean.to_loc_id" /> 
							
							<g:Lookup
										lookupID="lookUpLocationTo"
										fieldNames="location_name,location_cd" 
										columnNames="To Location"
										textFieldNames="bean.toLocationName,bean.to_loc_id"
										actionName="ContainerModificationAction.action"
										task="lookupToLocation" 
										lookupTitle="To Location" 
										height="200"
										width="270"
										paramFieldNames="From Location"
										paramLists="bean.from_loc_id"
							/>
						</td>
						</tr>	
					<tr>
						<td><g:Fieldlabel text="BE/SB No" />
						</td>
						<td ><s:fielderror fieldName="bean.boe_no" /> 
						<s:textfield name="bean.boe_no" size="30" maxlength="20" />
						</td>
						<td><g:Fieldlabel text="EIR" isRequired="true" /></td>
						<td>
						<s:fielderror fieldName="bean.eir" /> 
						<s:textfield name="bean.eir" size="30" maxlength="20" />
						</td>
					</tr>
					<tr>
					<td  width="150"><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
					<td width="280">
						<s:fielderror fieldName="bean.vessel_no" />
						<s:textfield name="bean.vessel_no" size="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
							<s:hidden name="bean.vessel_name" /> 
							<g:Lookup
							lookupID="lookUpVesselNo"
							fieldNames="vessel_no,vessel_name" 
							columnNames="Vessel No,Vessel Name"
							textFieldNames="bean.vessel_no,bean.vessel_name"
							actionName="ContainerModificationAction.action"
							task="lookupVslNo" 
							lookupTitle="Vessel No" 
							height="200"
							width="370" />
					</td>
					<td><g:Fieldlabel text="Shipper" isRequired="false" />
					<td >
					<s:fielderror fieldName="bean.shipper" />
					<s:textfield name="bean.shipper" size="30" maxlength="100" />
					</td>
					</tr>
					<tr>
					<td><g:Fieldlabel text="Local Origin" isRequired="false" />
					</td>
					<td><s:fielderror fieldName="bean.local_origin" />
						<s:textfield name="bean.local_origin" size="30" maxlength="20" />
					</td>
					<td><g:Fieldlabel text="Transhipment Port" isRequired="false" />
					</td>
					<td >
					<s:fielderror fieldName="bean.transhipmentPortName" />
						<s:textfield name="bean.transhipmentPortName" size="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							<s:hidden name="bean.trn_shp_port" /> 
							<g:Lookup
							lookupID="lookupPortTranshipment"
							fieldNames="port_nm,port_cd" 
							columnNames="Transhipment Port,Transhipment Port Code"
							textFieldNames="bean.transhipmentPortName,bean.trn_shp_port"
							actionName="ContainerModificationAction.action"
							task="lookupPort" 
							lookupTitle="Transhipment Port" 
							height="200"
							width="340" />
					</td>
					</tr>
					<tr>
					<td><g:Fieldlabel text="Weighment" /></td>
					<td><s:select name="bean.weighment_flag" label="Weighment" 
					list="weighmentFlagDesc" listKey="key" listValue="value" headerKey="N" />
					</td>
					<td><g:Fieldlabel text="Secuirity Wall" />
					</td>
					<td><s:select name="bean.security_wall" label="Voyage"
							list="securityWallDesc" listKey="key" listValue="value" headerKey="N" />
					</td>
					</tr>
					<tr>
					<td><g:Fieldlabel text="Gate&nbsp;In&nbsp;Through" /></td>
						<td><s:select name="bean.gate_in_through" label="Gate In Through"
						list="gateInThroughDesc" listKey="key" listValue="value" headerKey="Road" />
						</td>
					<td><g:Fieldlabel text="Gate&nbsp;Out&nbsp;Through" /></td>
						<td><s:select name="bean.gate_out_through" label="Gate Out Through"
						list="gateOutThroughDesc" listKey="key" listValue="value" headerKey="Road" />
						</td>
					</tr>
					
		<table 	style='border-width: 1px; border-style: solid; border-color: #33CCFF;background-color: #F5FBFB;'width="99%">
		            <tr background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp" style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99% ;background-color: blue;'>
							<td width="150">
							<font color="blue" size="2" class="welcomeText"><b> Container :</b></font></td>
				   </tr>
				<tr>
				 <tr>
				   <td>
					<table >
					<tr>
					<td  width="175"><g:Fieldlabel text="Container No" isRequired="true" />
					</td>
					<td width="345"><s:fielderror fieldName="bean.container_no" />
					    <input type=hidden name="cno" id=cno value="">
						<s:textfield name="bean.container_no" size="20" maxlength="11" />
						</td>
					<td width="180"><g:Fieldlabel text="Container Status"  isRequired="true" />
						</td>
						<td colspan=3>
						<select id=lstat><option value='20,Load'>20 Feet Load</option><option value='20,Empty'>20 Feet Empty</option><option value='40,Load'>40 Feet Load</option><option value='40,Empty'>40 Feet Empty</option><option value='Above 40,Load'>Above 40 Feet Load</option><option value='Above 40,Empty'>Above 40 Feet Empty</option></select>
						<s:hidden name="bean.loading_status"/><s:hidden name="bean.container_size"/>
						</td>
					
				</tr>
				<tr>	
					<td width="150">
						<g:Fieldlabel text="Liner"  isRequired="true" />
	 				</td>
					<td width="280">
						<s:fielderror fieldName="bean.sical_line_name" />
							<s:textfield name="bean.sical_line_code" size="10" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:textfield name="bean.sical_line_name" size="20" readonly="true" cssClass="readOnlyTextBox" 
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							<g:Lookup	lookupID="lookupLine"
										fieldNames="sical_line_code,sical_line_name"
										columnNames="Line Code,Line Name"
										textFieldNames="bean.sical_line_code,bean.sical_line_name"
										actionName="ContainerModificationAction.action"
										task="lookupLine" 
										lookupTitle="Line Names"
										height="200" 
										width="500" 
							/>
					</td>
					<td><g:Fieldlabel text="CH Agent Name"  isRequired="true" />
	 					</td>
						<td>
						<s:fielderror fieldName="bean.party_cd" />
						<s:textfield name="bean.party_name" size="30" readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
						<s:hidden name="bean.party_cd" />
							<g:Lookup	lookupID="lookupAgent"
										fieldNames="party_cd,agent_nm"
										columnNames="CH Agent Code,CH Agent Name"
										textFieldNames="bean.party_cd,bean.party_name"
										actionName="ContainerModificationAction.action"
										task="lookupAgent" 
										lookupTitle="Agent Names"
										height="200" 
										width="500" 
							/>
						</td>
						
					
								
					
					<%-- <s:hidden name="bean.party_cd" />  --%>
						<%-- <s:textfield name="bean.agentNm" size="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							<s:hidden name="bean.party_cd" />  --%>
							<%-- <g:Lookup
							lookupID="lookUpAgent"
							fieldNames="agent_nm,party_cd" 
							columnNames="Agent"
							textFieldNames="bean.agentNm,bean.party_cd"
							actionName="ContainerGateInAction.action"
							task="lookupAgent" 
							lookupTitle="Agent" 
							height="200"
							width="270" /> --%>
					

					</tr>
					
					
						<tr>
						<td><g:Fieldlabel text="Cargo" isRequired="false" />
						</td>
						<td>
						<s:fielderror fieldName="bean.cargoDesc" />
						<s:textfield name="bean.cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox"
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
							<s:hidden name="bean.cargo_code" /> 
							<g:Lookup
							lookupID="lookupCargo"
							fieldNames="cargo_cd_desc,cargo_cd"
							columnNames="Cargo"
							textFieldNames="bean.cargoDesc,bean.cargo_code"
							actionName="ContainerModificationAction.action"
							task="lookupCargo" 
							lookupTitle="Cargo"
							height="200" 
							width="270" />
							</td>
							<td><g:Fieldlabel text="Voyage" />
							</td>
							<td><s:select name="bean.foreign_coastal_flag" label="Voyage"
									list="foreignCoastalFlagDesc" listKey="key" listValue="value" headerKey="F" />
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="Packages" />
							</td>
							<td><s:fielderror fieldName="bean.bags" /> 
							<s:textfield name="bean.bags" size="15" maxlength="10" />
							</td>
							<td><g:Fieldlabel text="Quantity (In MT)" isRequired="true" />
							</td>
							<td>
							<s:fielderror fieldName="bean.quantity" /> 
							<s:textfield name="bean.quantity" size="15" maxlength="15" cssClass="rightToLeft" />
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="ICD/CFS&nbsp;/&nbsp;FCS" /></td>
							<td>
							<s:select name="bean.icd_cfs_fsc_none" label="ICD/CFS/FCS"
								list="icdCfsFscNoneDesc" listKey="key" listValue="value" headerKey="N" />
							</td>


							<td><g:Fieldlabel text="Hazardous" />
							</td>
							<td><s:select name="bean.hazardous" label="Voyage"
									list="hazardousDesc" listKey="key" listValue="value" headerKey="N" />
							</td>
						</tr>
						<tr>
							
								
							
							<td><g:Fieldlabel text="Customs&nbsp;Examination" />
							</td>
							<td><s:hidden name="bean.authorised_by" />
							<s:select name="bean.customs_examinations"
								label="Customs Examination" list="customsExaminationsDesc"
								listKey="key" listValue="value" headerKey="N" />
							</td>
					</tr>
						
		</table>
	</td>
	</tr>
	</table>
	

	<table width="100%">
		<tr>
				<td  width="100%" align="center"><g:SubmitButton
					classStyle="button_example"	 buttonId="containerOperations.transaction.containerModification.add.save" buttonLabel="Save" />
				</td>
		</tr>
		<tr>
			<td align="right"><g:QuickLink text="Back to Container Modification Show"
					task="show" /></td>
		</tr>
	</table>

</s:form>

		<g:Grid tableLabel="Last Gate In Container"
		fieldNames="chit_no,gate_in_date_time_s,container_no,party_name,eir,vessel_no,loadingStatusDesc,containerSizeDesc,foreignCoastalFlagDesc"
		columnNames="Chit No,In&nbsp;Time&nbsp;(dd-mm-yyyy&nbsp;hh:mi),Container No,Agent,EIR,Vessel No,Loading Status,Container Size,Voyage"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="chit_no" 
		primaryKeys="chit_no"
		actionName="ContainerModificationAction.action" 
		task="edit"
		tableHeightInPx="75"
		/>

	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script>
function setchitno(){
	var sel = document.getElementById('ContainerModificationAction_seltio');
	var chitnos = "<%=session.getAttribute("ChitNo")%>".split('####');
	var chitno = document.forms[0].elements['bean.chit_no'];
	if(sel.value=='IN')chitno.value=chitnos[0];
	else chitno.value=chitnos[1];
}
setchitno();

SetQuantity();

function SetQuantity()
{
	var loadingStatus=document.forms[0].elements['bean.loading_status'].value;
	if(loadingStatus=='E')
		{
		document.forms[0].elements['bean.quantity'].value=0;
		}
		else
			document.forms[0].elements['bean.quantity'].value='0';
}

function setLoadSize(){
	document.forms[0].elements['bean.container_size'].value="20";
	document.forms[0].elements['bean.loading_status'].value="Load";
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