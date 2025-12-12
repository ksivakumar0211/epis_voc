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
	<s:form action="RakeDepartureAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:360px;">
			<H2>Rake Departure</H2>
			<table>
			<!-- 1 -->
				<tr>
				<s:hidden name="bean.departure_rake_no" />
					<td><g:Fieldlabel text="Arrival Rake No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.rake_no" /> 
						<s:textfield name="bean.rake_no" size="16" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>  
						<g:Lookup 
							  lookupID="lookUpRakeNo"
					          fieldNames="rake_no"
							  columnNames="Rake No"
						      textFieldNames="bean.rake_no"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpRakeNo" 
							  lookupTitle="Rake No"
						      height="200"
						      width="350"
						/>
						
					</td>
					
					<td><g:Fieldlabel text="Departure Date Time " isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.departure_date_s" /> 
						<s:textfield name="bean.departure_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>  
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.departure_date_s',true,'dd-mm-yyyy')">
					</td>
					
					
				</tr>
			<!-- 1 -->
			
			<!-- 2 -->
				<tr>
					
					<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.agent_cd" /> 
						<s:textfield name="bean.agentName" size="35" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>  
						<s:hidden name="bean.agent_cd" />
						<g:Lookup 
							  lookupID="lookUpAgent"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Agent"
						      textFieldNames="bean.agentName,bean.agent_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpAgent" 
							  lookupTitle="Agent"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Remark" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.remark" /> 
						<s:textfield name="bean.remark" size="20" maxlength="20" 
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
					</td>
				</tr>
			<!-- 2 -->
			
			<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Gate Pass No"  /></td>
					<td>
						<s:fielderror fieldName="bean.gate_pass_no" /> 
						<s:textfield name="bean.gate_pass_no" size="16" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>  
						<g:Lookup 
							  lookupID="lookUpGatePassNo"
					          fieldNames="gate_pass_no"
							  columnNames="Gate Pass No"
						      textFieldNames="bean.gate_pass_no"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpGatePassNo" 
							  lookupTitle="Gate Pass No"
							  paramFieldNames="Rake No"
						      paramLists="bean.rake_no"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
			<!-- 3 -->
			</table>
			</br>
			<div class="tabbertab" id="vesselTab" style="height:360px;  >
			<H2>Vessel Details</H2>
			<s:hidden name="vesselDetailBean.departure_rake_no" />
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="vesselDetailBean.vessel_no" /> 
						<s:textfield name="vesselDetailBean.vessel_no" size="25" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 
							  lookupID="lookUpForVslDtl"
					          fieldNames="vessel_no,vessel_name,agent,party_cd"
							  columnNames="Vessel No,Vessel Name,Agent"
						      textFieldNames="vesselDetailBean.vessel_no,vesselDetailBean.vessel_name,vesselDetailBean.agentName,vesselDetailBean.agent_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpVesselNo" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="350"
						/>
					</td>
					
					<td><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="vesselDetailBean.vessel_name" /> 
						<s:textfield name="vesselDetailBean.vessel_name" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="vesselDetailBean.agentName" /> 
						<s:textfield name="vesselDetailBean.agentName" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="vesselDetailBean.agent_cd" /> 
					</td>
					<td><g:Fieldlabel text="Import/Export" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="vesselDetailBean.import_export_flag" /> 
						<s:select name="vesselDetailBean.import_export_flag" label="Import/Export"
							list="impExpFlagDesc" listKey="key" listValue="value" headerKey="I" />
					</td>
				</tr>
			<!-- 2 -->
			</table>
			</div>
			<table width="100%">
				<tr>
					<td align="center">
		 				<g:MultiEntryButton task="okClickEditVessel" 
		 								    buttonId="railwayOperation.transaction.rakeDeparture.tab2.ok" 
		 								    classStyle ="button_example"
		 								    buttonLabel="OK" 
		 								    gridID="VESSEL_DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			<g:Grid tableLabel="Vessel:"
					fieldNames="vessel_no,vessel_name,agentName,importExportFlagDesc"
					columnNames="Vessel No,Vessel Name,Agent,Import/Export Flag"
					columnLengths="10,25,25"
					hyperLinkdField="vessel_no" 
					primaryKeys="departure_rake_no,vessel_no"
					actionName="RakeDepartureAction.action" 
					task="onGridClickVessel" 
					tableHeightInPx="140"
					gridID="VESSEL_DETAIL_GRID"
					
        			deleteLinkAccessID="railwayOperation.transaction.rakeDeparture.tab2.delete"
					deleteLink="RakeDepartureAction.action"
					deleteLinkTask="onGridDeleteVessel"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
			</div>
			</div>
			<div class="tabbertab" id="rakeDepartureTab" style="height:360px;overflow: auto;"  >
			<H2>Rake Departure Detail</H2>
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
			<table>
			<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Wagon No" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="rakeDepartureBean.wagon_no" /> 
					<s:textfield name="rakeDepartureBean.wagon_no" size="25" maxlength="25" readonly="true" cssClass="readOnlyTextBox"/>  
					<s:hidden name="rakeDepartureBean.loadEmptyDesc" />
					<s:hidden name="rakeDepartureBean.cargoContFlagDesc" />
					<s:hidden name="rakeDepartureBean.cont1LoadEmptyDesc" />
					<s:hidden name="rakeDepartureBean.cont2LoadEmptyDesc" />
					<s:hidden name="rakeDepartureBean.contSize1Desc" />
					<s:hidden name="rakeDepartureBean.contSize2Desc" />
					<s:hidden name="rakeDepartureBean.cargo_category" />
				    <s:hidden name="rakeDepartureBean.cargoTypeName" />
					<g:MultiLookup 
							  lookupID="lookUpWagonNo"
					          fieldNames="rake_no,wagon_no,cargodesc,cargo_category,cargo_quantity,cont_no1,cont_size1,cont_no2,cont_size2,consignornm,consigneenm,load_empty_flag,cargo_cont_flag,cons_cd,consig_cd,cargo_type,cargotypedesc,cargo_cd,cont1_load_empty_flag,cont2_load_empty_flag"
							  columnNames="Rake Number,Wagon No,Cargo,Cargo Category,Quantity,Container1,Size,Container 2,Size"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpWagonNo" 
							  lookupTitle="Wagon No"
						      height="250"
						      width="900"
						      buttonLabel="Wagons"
							  primaryKeys="rake_no,wagon_no"
						      
						      paramFieldNames="Rake No"
						      paramLists="bean.rake_no"
						/>
			</tr>
			<!-- 1 -->
			<!-- 2 -->
			
			<tr>
			<s:hidden name="rakeDepartureBean.load_empty_flag" />
				<td><g:Fieldlabel text="Load/Empty" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.load_empty_flag" />
						
						<s:select name="rakeDepartureBean.load_empty_flag" label="Load/Empty"
							list="loadEmptyFlagDesc" listKey="key" listValue="value" headerKey="L" disabled="true"/>
						
				</td>
				
				<td><g:Fieldlabel text="Cargo/Container" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.cargo_cont_flag" /> 
						<s:select name="rakeDepartureBean.cargo_cont_flag" label="Cargo/Container"
							list="cargoContainerFlagDesc" listKey="key" listValue="value" headerKey="C" disabled="true"  />
						<s:hidden name="rakeDepartureBean.cargo_cont_flag" />
				</td>
			
			</tr>
			<!-- 2 -->
			
			<!-- 3 -->
			<tr>
				<td><g:Fieldlabel text="Container No 1" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="rakeDepartureBean.cont_no1" /> 
					<s:textfield name="rakeDepartureBean.cont_no1" size="15" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />   
					
				</td>
				
				<td><g:Fieldlabel text="Container No 2" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="rakeDepartureBean.cont_no2" /> 
					<s:textfield name="rakeDepartureBean.cont_no2" size="15" maxlength="15"  readonly="true" cssClass="readOnlyTextBox" />    
					
				</td>
			</tr>
			<!-- 3 -->
			
			<!-- 4 -->
			<tr>
				<td><g:Fieldlabel text="Container Size 1" isRequired="false" /></td>
				<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.cont_size1" /> 
						<s:select name="rakeDepartureBean.cont_size1" label="Seal"
							list="contSize1Desc" listKey="key" listValue="value" headerKey="T" disabled="true"/>
						<s:hidden name="rakeDepartureBean.cont_size1" />
				</td>
				
				<td><g:Fieldlabel text="Container Size 2" isRequired="false" /></td>
				<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.cont_size2" /> 
						<s:select name="rakeDepartureBean.cont_size2" label="Seal"
							list="contSize2Desc" listKey="key" listValue="value" headerKey="T" disabled="true"/>
						<s:hidden name="rakeDepartureBean.cont_size2" />
				</td>
			</tr>
			<!-- 4 -->
			<!-- 5 -->
			<tr>
				<td><g:Fieldlabel text="Container 1 Load/Empty" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="rakeDepartureBean.cont1_load_empty_flag" /> 
					<s:select name="rakeDepartureBean.cont1_load_empty_flag" label="Load/Empty"
							list="cont1loadEmpFlagDesc" listKey="key" listValue="value" headerKey="L" disabled="true"/>
						<s:hidden name="rakeDepartureBean.cont1_load_empty_flag" />
				</td>
				
				<td><g:Fieldlabel text="Container 2 Load/Empty" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="rakeDepartureBean.cont2_load_empty_flag" /> 
					<s:select name="rakeDepartureBean.cont2_load_empty_flag" label="Load/Empty"
							list="cont2loadEmpFlagDesc" listKey="key" listValue="value" headerKey="L" disabled="true"/>
						<s:hidden name="rakeDepartureBean.cont2_load_empty_flag" />
				</td>
			</tr>
			<!-- 5 -->
			<!-- 6 -->
				<tr>
				   <td><g:Fieldlabel text="Cargo" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="rakeDepartureBean.cargoName" /> 
						<s:textfield name="rakeDepartureBean.cargoName" size="30" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>  
						<!-- g:Lookup 
							  lookupID="lookUpCargo"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Cargo"
						      textFieldNames="rakeDepartureBean.cargoName,rakeDepartureBean.cargo_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpCargo" 
							  lookupTitle="Cargo"
						      height="200"
						      width="350"
						      
						      paramFieldNames="Cargo Type"
						      paramLists="rakeDepartureBean.cargo_type_cd"
						/-->
					</td>
					<td><g:Fieldlabel text="Cargo Type" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.cargo_category" /> 
						<s:textfield name="rakeDepartureBean.cargo_category" size="30" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>  
						<!-- g:Lookup 
							  lookupID="lookUpCargoType"
					          fieldNames="cargo_type_desc,cargo_type_cd"
							  columnNames="Cargo Type"
						      textFieldNames="rakeDepartureBean.cargoTypeName,rakeDepartureBean.cargo_type_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpCargoType" 
							  lookupTitle="Cargo Type"
						      height="200"
						      width="350"
						/-->
						
					</td>
					
				</tr>
			<!-- 6 -->
			<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Consignor" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="rakeDepartureBean.consName" /> 
						<s:textfield name="rakeDepartureBean.consName" size="35" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>  
						<s:hidden name="rakeDepartureBean.cons_cd" />
						<!--g:Lookup 
							  lookupID="lookUpConsignor"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Consignor"
						      textFieldNames="rakeDepartureBean.consName,rakeDepartureBean.cons_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpConsignor" 
							  lookupTitle="Consignor"
						      height="200"
						      width="350"
						/-->
						
					</td>
					<td><g:Fieldlabel text="Consignee" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="rakeDepartureBean.consigName" /> 
						<s:textfield name="rakeDepartureBean.consigName" size="35" maxlength="25" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>  
						<s:hidden name="rakeDepartureBean.consig_cd" />
						<!--g:Lookup 
							  lookupID="lookUpConsignee"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Consignee"
						      textFieldNames="rakeDepartureBean.consigName,rakeDepartureBean.consig_cd"
						      actionName="RakeDepartureAction.action" 
						      task="lookUpConsignee" 
							  lookupTitle="Consignee"
						      height="200"
						      width="350"
						/-->
						<s:hidden name="rakeDepartureBean.cargo_type_cd" />
						<s:hidden name="rakeDepartureBean.cargo_cd" />
						
						
					</td>
				</tr>
			<!-- 7 -->

			<!-- 8 -->
			<tr>
				<td><g:Fieldlabel text="Cargo Quantity" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="rakeDepartureBean.cargo_quantity" /> 
					<s:textfield name="rakeDepartureBean.cargo_quantity" size="13" maxlength="11" cssClass="rightToLeft" /> 
					
				</td>
			</tr>
			<!-- 8 -->
			
			</table>
			</div>
			<table width="100%">
				<tr>
					<td align="center">
		 				<g:MultiEntryButton task="okClickEditRakeDeparture" 
		 								    buttonId="railwayOperation.transaction.rakeDeparture.tab1.ok" 
		 								    classStyle ="button_example"
		 								    buttonLabel="OK" 
		 								    gridID="RAKE_DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Rake Departure Details:"
					fieldNames="sl_no,wagon_no,cargoName,cargo_quantity,consName,consigName"
					columnNames="SL No.,Wagon No,Cargo,Quantity(in MT),Consignor,Consignee"
					columnLengths="5,10,15,10,20,20"
					hyperLinkdField="wagon_no" 
					primaryKeys="departure_rake_no,wagon_no"
					actionName="RakeDepartureAction.action" 
					task="onGridClickRakeDeparture" 
					tableHeightInPx="270"
					gridID="RAKE_DETAIL_GRID"
					
        			deleteLinkAccessID="railwayOperation.transaction.rakeDeparture.tab1.delete"
					deleteLink="RakeDepartureAction.action"
					deleteLinkTask="onGridDeleteRakeDeparture"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
			</div>
			
		</div>
		</div>
		<table width="100%">
			<tr>			
				<td align="center">
				<!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
				<%-- <g:SubmitButton buttonId="railwayOperation.transaction.rakeDeparture.add.save" 
								classStyle ="button_example"
								buttonLabel="Save"/> --%>
				<g:SubmitButton buttonId="railwayOperation.transaction.rakeDeparture.edit.save" 
										classStyle ="button_example"
										buttonLabel="Save"/>
				</td>
			</tr>
		</table>	
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Rake Departure Show" 
							     linkAccessId="railwayOperation.transaction.rakeDeparture.show"
							     task="show" />	          
				</td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>

</body>
</html>