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
	<jsp:include page="/jsp/common/header.jsp"/>
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
.acSpanHdr
{
	border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
}
.acSpanDtl
{
	border:1px solid;display: inline-block;margin-right:2px;
}
.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
</style>
	
	<s:form action="ContainerGateInAction" method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />

		<table width="100%">

			<tr>
				<td width="150"><g:Fieldlabel text="Chit No" />
				<td width="280"><s:fielderror fieldName="bean.chit_no" /> 
				<s:textfield name="bean.chit_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox" />
				</td>
				<td><g:Fieldlabel text="In Time" isRequired="true" />
				</td>
				<td><s:fielderror fieldName="bean.gate_in_date_time_s" /> 
				<s:textfield name="bean.gate_in_dt_time_s" size="22" readonly="true" cssClass="readOnlyTextBox" /> 
				<s:hidden name="bean.gate_in_date_time_s" />
				<!--  <input type=button class=calB onclick="g_Calendar.show(event,'bean.gate_in_date_time_s',true,'dd-mm-yyyy')">-->
				</td>
				
			</tr>
			<tr>
				<td><g:Fieldlabel text="Vehicle No" isRequired="true" />
				</td>
				<td ><s:fielderror fieldName="bean.vehicle_no" /> 
				<s:textfield tabindex="1" name="bean.vehicle_no" size="20" maxlength="15" onblur="this.value=this.value.toUpperCase()"/>
				
				
				</td>
					 
				<td width="150"><g:Fieldlabel text="Imp/Exp/Trans" /></td>
				<td width="280"><s:select name="bean.imp_exp_trns" label="Imp/Exp/Trans"
						list="impExpTrnsDesc" listKey="key" listValue="value" headerKey="E"/>
				</td>
				
						</tr>
						<tr>
						<td><g:Fieldlabel text="From Location" isRequired="true" /></td>
						<td>
						
						<s:select name="bean.from_loc_id" label="From Location"
						list="fromLocDesc" listKey="key" listValue="value" headerKey="LOC/61"/>
						
						<!--
						<s:fielderror fieldName="bean.fromLocationName" />
							<s:textfield name="bean.fromLocationName" size="30" readonly="true" cssClass="readOnlyTextBox"
								onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
								<s:hidden name="bean.from_loc_id" /> 
								
								<g:Lookup lookupID="lookUpLocationFrom"
											fieldNames="location_name,location_cd" 
											columnNames="From Location"
											textFieldNames="bean.fromLocationName,bean.from_loc_id"
											actionName="ContainerGateInAction.action"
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
							<s:textfield name="bean.toLocationName" size="35" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
								<s:hidden name="bean.to_loc_id" /> 
							
							<g:Lookup
										lookupID="lookUpLocationTo"
										fieldNames="location_name,location_cd" 
										columnNames="To Location"
										textFieldNames="bean.toLocationName,bean.to_loc_id"
										actionName="ContainerGateInAction.action"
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
						<s:textfield name="bean.boe_no" size="30" maxlength="20"/>
						</td>
						
						<td><g:Fieldlabel text="CH Agent Name" isRequired="true" />	</td>
						<td >
						<s:fielderror fieldName="bean.party_name" />
								<s:textfield name="bean.party_name" size="30" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" tabindex="2"/> 
									<s:hidden name="bean.party_cd" />								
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
					</tr>
					<tr>
					<td><g:Fieldlabel text="Vessel Name" />
					</td>
					<td><s:textfield name="bean.vessel_name" size="30" 
							onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" tabindex="3"/>
							<g:Lookup
							lookupID="lookUpVesselNo"
							fieldNames="vessel_name,vessel_no,voyage_number" 
							columnNames="Vessel Name,Vessel No,Voyage Number"
							textFieldNames="bean.vessel_name,bean.vessel_no,bean.vcn"
							actionName="ContainerGateInAction.action"
							task="lookupVslNo" 
							lookupTitle="Vessel No" 
							height="200"
							width="500" />
					       
					</td>
					<td  width="150"><g:Fieldlabel text="Vessel No" isRequired="false" /></td>
					<td width="280">
						<s:fielderror fieldName="bean.vessel_no" />
						<s:textfield name="bean.vessel_no" size="30" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
						
					</td>
					
					</tr>
					<tr>
							    <td  width="150"><g:Fieldlabel text="Voyage Number" isRequired="false" /></td>
								<td width="280">
									<s:fielderror fieldName="bean.vcn" />
									<s:textfield name="bean.vcn" size="30" readonly="true" cssClass="readOnlyTextBox"
									onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />
									
							</td>
							<td><g:Fieldlabel text="Shipper" isRequired="false" />
							<td >
							<s:fielderror fieldName="bean.shipper" />
							<s:textfield name="bean.shipper" size="30" maxlength="100" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<input type="hidden" name="dummy" />
							<g:Lookup lookupID="lookUpShipper"
													fieldNames="consign_name" 
													columnNames="Shipper"
													textFieldNames="bean.shipper"
													actionName="ContainerGateInAction.action"
													task="lookupShipper" 
													lookupTitle="Shipper" 
													height="200"
													width="270" 
													
										/>
							</td>
					</tr>
					<tr>
					
								<td><g:Fieldlabel text="Local Origin" isRequired="false" />
								</td>
								<td ><s:fielderror fieldName="bean.local_origin" />
									<s:textfield name="bean.local_origin" size="30" maxlength="20"/>
								</td>
								<td><g:Fieldlabel text="Port Of Destination" isRequired="false" />
							</td>
							<td >
							<s:fielderror fieldName="bean.transhipmentPortName" />
								<s:textfield name="bean.transhipmentPortName" size="30"	onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
									<s:hidden name="bean.trn_shp_port" /> 
									<g:Lookup
									lookupID="lookupPortTranshipment"
									fieldNames="port_nm,man_port_cd" 
									columnNames="Transhipment Port,Transhipment Port Code"
									textFieldNames="bean.transhipmentPortName,bean.trn_shp_port"
									actionName="ContainerGateInAction.action"
									task="lookupPort" 
									lookupTitle="Transhipment Port" 
									height="200"
									width="340" />
							</td>
					</tr>
					
				<tr>
				
					<td><g:Fieldlabel text="Weighment" /></td>
					<td><s:select name="bean.weighment_flag" label="Weighment" 
					list="weighmentFlagDesc" listKey="key" listValue="value" headerKey="N"/>
					</td>
					<td><g:Fieldlabel text="Secuirity Wall" /></td>
						<td><s:select name="bean.security_wall" label="Voyage"
								list="securityWallDesc" listKey="key" listValue="value" headerKey="N"/>
						</td>
				</tr>
				
				<tr>
					
					
					<td><g:Fieldlabel text="Gate&nbsp;In&nbsp;Through" /></td>
						<td><s:select name="bean.gate_in_through" label="Gate In Through"
						list="gateInThroughDesc" listKey="key" listValue="value" headerKey="Road"/>
					</td>
					
				</tr>
			
		</table>
		<table style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;background-color: #F5FBFB;'>
		 <tr background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp" style='border-width: 1px; border-style: solid; border-color: #33CCFF;width:99% ;background-color: blue;'>
					<td width="150">
					<font color="blue" size="2" class="welcomeText"><b> Container :</b></font></td>
		 </tr>
		
		  <tr>
		  <td>
			<table >
	
				<tr>
					<td  width="175"><g:Fieldlabel text="Container No" isRequired="true" />
					</td>
					<td width="345"><s:fielderror fieldName="bean.container_no" />
						<s:textfield name="bean.container_no" size="20" maxlength="11" tabindex="4" onblur="contNoVal();this.value=this.value.toUpperCase();" id="contNo"/>
					</td>
					<td width="180"><g:Fieldlabel text="Container Status"  isRequired="true" />
						</td>
					  	<td colspan=3>
						<select id=lstat tabindex="5" onkeypress="specificTabIndex();" onchange="specificTabIndex();"><option value='20,Load' >20 Feet Load</option><option value='20,Empty'>20 Feet Empty</option><option value='40,Load'>40 Feet Load</option><option value='40,Empty'>40 Feet Empty</option><option value='Above 40,Load'>Above 40 Feet Load</option><option value='Above 40,Empty'>Above 40 Feet Empty</option></select>
						<s:hidden name="bean.loading_status"/><s:hidden name="bean.container_size"/>
						</td>
				<!--  		<td width="280"><s:select name="bean.loading_status" label="Container Status"
						list="containerStatusDesc" listKey="key" listValue="value" headerKey="20,Load" onkeypress="specificTabIndex();" onchange="specificTabIndex();"/>
						</td>-->
				</tr>
				
						<!-- tr>
						<td><g:Fieldlabel text="Container Status"  isRequired="true" />
						</td>
						<td colspan=3>
						<select id=lstat><option value='20,Load'>20 Feet Load</option><option value='20,Empty'>20 Feet Empty</option><option value='40,Load'>40 Feet Load</option><option value='40,Empty'>40 Feet Empty</option><option value='Above 40,Load'>Above 40 Feet Load</option><option value='Above 40,Empty'>Above 40 Feet Empty</option></select>
						<s:hidden name="bean.loading_status"/><s:hidden name="bean.container_size"/>
						</td>
						</tr -->
					<tr>
						<td><g:Fieldlabel text="Cargo" isRequired="false" />
						</td>
						<td>
						<s:fielderror fieldName="bean.cargoDesc" />
						<s:textfield name="bean.cargoDesc" size="30" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" id="cargoDescId"/> 
							<s:hidden name="bean.cargo_code" id="cargoCdId"/> 
							<g:Lookup
									lookupID="lookupCargo"
									fieldNames="cargo_cd_desc,cargo_cd"
									columnNames="Cargo"
									textFieldNames="bean.cargoDesc,bean.cargo_code"
									actionName="ContainerGateInAction.action"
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
							<s:textfield name="bean.bags" size="15" maxlength="10" id="bagsId"/>
						</td>
						
						<td><g:Fieldlabel text="Quantity (In MT)" isRequired="true" />
							</td>
							<td>
							<s:fielderror fieldName="bean.quantity" /> 
							<s:textfield name="bean.quantity" size="15" maxlength="15" cssClass="rightToLeft" id="quanId"/>
						</td>
					</tr>
					
				<tr>
				<td width="150">
						<g:Fieldlabel text="Liner"  isRequired="true" />
	 				</td>
					<td width="150">
						<s:fielderror fieldName="bean.sical_line_name" />
							<s:textfield name="bean.sical_line_code" size="10" readonly="true" cssClass="readOnlyTextBox" /> 
							<s:textfield name="bean.sical_line_name" size="20" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
							<g:Lookup	lookupID="lookupLine"
										fieldNames="sical_line_code,sical_line_name"
										columnNames="Line Code,Line Name"
										textFieldNames="bean.sical_line_code,bean.sical_line_name"
										actionName="ContainerGateInAction.action"
										task="lookupLine" 
										lookupTitle="Line Names"
										height="200" 
										width="500" 
							/>
					</td>	
					
					<!-- td><g:Fieldlabel text="CH Agent Code"  isRequired="true" />
	 					</td>
						<td>
						<s:fielderror fieldName="bean.party_cd" />
						
													
						</td -->
								
						
				
						<td><g:Fieldlabel text="EIR" isRequired="true" /></td>
						<td >
						<s:fielderror fieldName="bean.eir" /> 
						<s:textfield name="bean.eir" size="30" maxlength="20" />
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
							<td><g:Fieldlabel text="ICD/CFS&nbsp;/&nbsp;FCS" /></td>
							<td>
							<s:select name="bean.icd_cfs_fsc_none" label="ICD/CFS/FCS"
								list="icdCfsFscNoneDesc" listKey="key" listValue="value" headerKey="C" />
							</td>
							<td><g:Fieldlabel text="Hazardous" />
							</td>
							<td><s:select name="bean.hazardous" label="Voyage"
									list="hazardousDesc" listKey="key" listValue="value" headerKey="N"/>
							</td>
							</tr>
							<tr>
							<!-- td><g:Fieldlabel text="Authorised By" /></td>
							<td ><s:fielderror fieldName="bean.authorised_by" />
								<s:textfield name="bean.authorised_by" size="20" readonly="true" cssClass="readOnlyTextBox" />
							</td -->
							<td><g:Fieldlabel text="Customs Examination" />
							</td>							
							<td>
							<s:hidden name="bean.authorised_by" /> 
							<s:select name="bean.customs_examinations"
								label="Customs Examination" list="customsExaminationsDesc"
								listKey="key" listValue="value" headerKey="N"/>
							</td>
							
							<td><g:Fieldlabel text="Shut Out" />
							<td><s:select name="bean.shut_out" label="Shut Out" 
							list="shutOutDesc" listKey="key" listValue="value" headerKey="N"/>
							</td>
							</tr>
							
							<!-- Added by Soumita on 26-06-2014 as instructed by Supratim Da -->
							<tr>
							<td><g:Fieldlabel text="Terminal Operator" isRequired="true"/>
							<td><s:fielderror fieldName="bean.terminal_operator" /> 
							<s:select name="bean.terminal_operator" label="Terminal Operator" 
								list="terminalOperatorDesc" listKey="key" listValue="value" headerKey="PSA SICAL"/>
							</td>
							</tr>
							<!-- Adding Ends - Soumita -->
		</table>
		</td>
	</tr>
	</table>
    
	<table width="100%">
		<tr>
				<td  width="100%" align="center"><g:SubmitButton
					classStyle="button_example"	buttonId="containerOperations.transaction.gateIn.add.save" buttonLabel="Save"/>
				</td>
		</tr>
		<tr>
			<td align="right"><g:QuickLink text="Back to Container Gate In Show"
					task="show" /></td>
		</tr>
	</table>
	<g:PopupMessage height="100" width="40" top="70" left="140"/>
</s:form>

		<g:Grid tableLabel="Last Gate In Container"
		fieldNames="chit_no,gate_in_date_time_s,container_no,party_name,eir,vessel_no,loadingStatusDesc,containerSizeDesc,foreignCoastalFlagDesc"
		columnNames="Chit No,In&nbsp;Time&nbsp;(dd-mm-yyyy&nbsp;hh:mi),Container No,Agent,EIR,Vessel No,Container Status,Container Size,Voyage"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="chit_no" 
		primaryKeys="chit_no"
		actionName="ContainerGateInAction.action" 
		task="edit"
		tableHeightInPx="75"
		/>

	<jsp:include page="/jsp/common/footer.jsp" />
</body>
<script>
SetQuantity();
onload();
function onload()
{
  var dt=document.forms[0].elements['bean.gate_in_date_time_s'].value;
  var dts=dt.split(":");
  var date=dts[0]+":"+dts[1];
  document.forms[0].elements['bean.gate_in_dt_time_s'].value=date;
}
function specificTabIndex()
{
  var val=document.getElementById('lstat').value.split(',')[1];
	
	 if(val=='Empty')
		{
		
		 //document.getElementById("_submitButton").tabIndex=8;	//modified on 03.06.2013 as instructed by Supratim da.
		
		 document.getElementById("cargoDescId").value="";
		 document.getElementById('bagsId').value=0;
		 document.getElementById('quanId').value=0;
		 document.getElementById("cargoCdId").value=null;
		 
		 document.getElementsByName("bean.sical_line_name")[0].tabIndex=6;	
		 //Added by Soumita on 26-06-2014
		 document.getElementsByName("bean.terminal_operator")[0].tabIndex=7;	
		 document.getElementById("_submitButton").tabIndex=8;
		 document.getElementsByName("bean.cargoDesc")[0].tabIndex=-1;
		 document.getElementsByName("bean.quantity")[0].tabIndex=-1;
		 document.getElementsByName("bean.bags")[0].tabIndex=-1;
		}
	 else if(val=='Load')
		{
		 document.getElementsByName("bean.cargoDesc")[0].tabIndex=6;
		 document.getElementsByName("bean.bags")[0].tabIndex=7;
		 document.getElementsByName("bean.quantity")[0].tabIndex=8;
		 document.getElementsByName("bean.sical_line_name")[0].tabIndex=9;
		 //Added by Soumita on 26-06-2014
		 document.getElementsByName("bean.terminal_operator")[0].tabIndex=10;	
	     document.getElementById("_submitButton").tabIndex=11;
		}

}
function SetQuantity()
{
	var loadingStatus=document.forms[0].elements['bean.loading_status'].value;
	if(loadingStatus!='E' && document.forms[0].elements['bean.quantity'].value.length>0 &&  document.forms[0].elements['bean.quantity'].value!='0')return;
	if(loadingStatus=='E')
	{
		document.forms[0].elements['bean.quantity'].value=0;
	}
	else document.forms[0].elements['bean.quantity'].value='0';
	
	document.forms[0].elements['bean.toLocationName'].value='TCT(PSA CONTAINER BERTH VII)';
	document.forms[0].elements['bean.to_loc_id'].value='LOC/37';
}

function setLoadSize(){

	 if(document.forms[0].elements['bean.container_size'].value!='')
	 document.getElementById('lstat').value = document.forms[0].elements['bean.container_size'].value+ ',' + document.forms[0].elements['bean.loading_status'].value;
	 getLoadSize();
}
function getLoadSize(){
	document.forms[0].elements['bean.container_size'].value = document.getElementById('lstat').value.split(',')[0]; 
	document.forms[0].elements['bean.loading_status'].value = document.getElementById('lstat').value.split(',')[1];
	setTimeout(function(){getLoadSize();},200);
}
setLoadSize();
specificTabIndex();

$(document).ready(function(){

	//setAutoComplete('ContainerGateInAction.action','lookupFromLocation','',0, ',170', null);
	setAutoComplete('ContainerGateInAction.action','lookUpToLocation','bean.toLocationName,bean.to_loc_id',0, 'To Location,220', 'bean.from_loc_id');
	setAutoComplete('ContainerGateInAction.action','lookUpVslNo','bean.vessel_name,bean.vessel_no,bean.vcn',2, 'Vessel Name,240,Vessel No,150,Voyage Number,120', null);
	setAutoComplete('ContainerGateInAction.action','lookUpAgent','bean.party_name,bean.party_cd',2, 'CH Agent Name,300,CH Agent Code,100', null);
	setAutoComplete('ContainerGateInAction.action','lookUpPort','bean.transhipmentPortName,bean.trn_shp_port',3, 'Transhipment Port,300,Transhipment Port Code,200', null);
	setAutoComplete('ContainerGateInAction.action','lookUpCargo','bean.cargoDesc,bean.cargo_code',2, 'Cargo,300,Cargo Code,100', null);
	setAutoComplete('ContainerGateInAction.action','lookUpLine','bean.sical_line_name,bean.sical_line_code',2, 'Line Name,300,Line Code,100', null);
	setAutoComplete('ContainerGateInAction.action','lookUpShipper','bean.shipper,dummy',0, 'Shipper,320', null);
	 
	//document.forms[0].elements['bean.vehicle_no'].focus();
	if(!focusRequiredField())document.forms[0].elements['bean.vehicle_no'].focus();
	
	 $('#_submitButton').blur(function() {document.forms[0].elements['bean.vehicle_no'].focus(); });
});

function contNoVal(){
 var value = document.getElementById('contNo').value;
 if (value.length < 11) {
 alert("Length of Container No should be 11");
 document.forms[0].elements['bean.container_no'].focus();
 return;
 }
}

</script>
</html>