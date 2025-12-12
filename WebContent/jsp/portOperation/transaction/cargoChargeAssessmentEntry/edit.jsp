<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CargoChargeAssessmentEntryAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" ><div align="left" style="width:99%;" id="tabberidx" class="tabber">
		
			<!-- Header Starts -->
			<div class="tabbertab" style="height:330px;overflow: auto;">
			<H2>Assessment Header</H2>
			<table>
			<!-- Hidden Field for DB persistence, done by PROSENJIT on 05.09.2012. -->
			<!-- PK -->
			<s:hidden name="bean.assess_document_number" />
			<s:hidden name="bean.reqcoc_document_number" />
			<s:hidden name="bean.reqcoc_amendment_number" />
			<!-- PK -->			
			<s:hidden name="bean.tds_to_deducted" /> 
			<s:hidden name="bean.service_category" />
			<s:hidden name="bean.vcn" />
			<s:hidden name="bean.zone_id" />
			<!-- Hidden Field for DB persistence, done by PROSENJIT on 05.09.2012. -->
			
			
			<tr>			
			<td width="150"><g:Fieldlabel text="Application Type" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.appl_type_flag" /> 
			<s:select name="bean.appl_type_flag" label="Application Type"
			list="applTypeFlagDesc" listKey="key" listValue="value" headerKey="I"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Assessment Date" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.assess_date_s" /> 
			<s:textfield name="bean.assess_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.assess_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
			
			<tr>
				<td width="150"><g:Fieldlabel text="Application Number" /></td>
				<td width="250">
				<s:fielderror fieldName="" /> 
				<s:textfield name="" size=""/>
				</td>
			
			<!-- Assessed Zone LOV added by PROSENJIT on 05.09.2012, as instructed by Subhabrata da. -->
			<td width="150"><g:Fieldlabel text="Assessed Zone" isRequired="true" /></td>
			<!-- <td width="250">
			<s:fielderror fieldName="bean.assessed_zone" /> 
			<s:textfield name="bean.assessed_zone" size="10" maxlength="10"/>
			</td>-->				
				<td width="200" >
					<s:fielderror fieldName="bean.assessed_zone" /> 
					<s:textfield name="bean.zoneDesc" size="15" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.assessed_zone" />   
					  
				<g:Lookup 
						  lookupID="lookup_Zone"
				          fieldNames="zone,zone_id"
						  columnNames="Assessed Zone,Assessed Zone Code"
					      textFieldNames="bean.zoneDesc,bean.assessed_zone"
					      actionName="CargoChargeAssessmentEntryAction.action" task="lookupZone" 
						  lookupTitle="Assessed Zone"
					      height="250"
					      width="300"
				/>	         
				</td>		
				<!-- End of Addition by PROSENJIT on 05.09.2012, as instructed by Subhabrata da. -->	
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="IGM Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.igm_no" /> 
			<s:textfield name="bean.igm_no" size="10" maxlength="10"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Shipping Bill Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sb_number" /> 
			<s:textfield name="bean.sb_number" size="10" maxlength="10"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="IGM Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.igm_date_s" /> 
			<s:textfield name="bean.igm_date_s" size="10" maxlength="10"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Shipping Bill Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sb_date_s" /> 
			<s:textfield name="bean.sb_date_s" size="10" maxlength="10"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Line Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.line_no" /> 
			<s:textfield name="bean.line_no" size="10" maxlength="7"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Rotation Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.rotation_number" /> 
			<s:textfield name="bean.rotation_number" size="10" maxlength="7"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Sub Line Number" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sub_line_no" /> 
			<s:textfield name="bean.sub_line_no" size="10" maxlength="7"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Rotation Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.rotation_date_s" /> 
			<s:textfield name="bean.rotation_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.rotation_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
			
			
			
			<tr>
			<td><g:Fieldlabel text="Assessed Amount"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.assessed_amount" /> 
			<s:textfield name="bean.assessed_amount" size="10" maxlength="7"/>
			</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Party"/></td>
			<td>
				<s:fielderror fieldName="bean.party_name" /> 
				<s:textfield name="bean.party_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.party_code" />
				<g:Lookup 
						lookupID="lookUpParty"
						fieldNames="agent_nm,party_cd"
						columnNames="Party"
						textFieldNames="bean.party_name,bean.party_code"
						actionName="CargoChargeAssessmentEntryAction.action" 
						task="lookUpParty" 
						lookupTitle="Party"
						height="200"
						width="350"
					/>
			</td>
			
			<td><g:Fieldlabel text="Cargo"/></td>
			<td>
				<s:fielderror fieldName="bean.cargo_cd_desc" /> 
				<s:textfield name="bean.cargo_cd_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.cargo_code" />
				<g:Lookup 
						lookupID="lookUpCargo"
						fieldNames="cargo_cd_desc,cargo_cd"
						columnNames="Cargo"
						textFieldNames="bean.cargo_cd_desc,bean.cargo_code"
						actionName="CargoChargeAssessmentEntryAction.action" 
						task="lookUpCargo" 
						lookupTitle="Cargo"
						height="200"
						width="350"
					/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Bill to party" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.bill_party_code" /> 
			<s:textfield name="bean.bill_party_nm" size="25" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.bill_party_code" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Cargo trade" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_trade" /> 
			<s:select name="bean.cargo_trade" label="Cargo trade"
			list="cargoTradeDesc" listKey="key" listValue="value" headerKey="V" />
			</td>
			</tr>
			<!-- Zone_id LOV has been added by PROSENJIT on 27.08.2012,as instructed by Subhabrata da. -->
			<!-- Zone_id LOV has been omitted by PROSENJIT on 05.09.2012,as instructed by Subhabrata da. -->
			<!-- <tr>
				<td width="150" height="30"><g:Fieldlabel text="Zone" isRequired="true" /></td>
				<td width="250" height="30">
					<s:fielderror fieldName="bean.zone_id" />
					<s:textfield name="bean.zoneDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />
					<s:hidden name="bean.zone_id" />   
					  
				<g:Lookup 
						  lookupID="lookup_Zone"
				          fieldNames="zone,zone_id"
						  columnNames="Zone Description,Zone Code"
					      textFieldNames="bean.zoneDesc,bean.zone_id"
					      actionName="CargoChargeAssessmentEntryAction.action" task="lookupZone" 
						  lookupTitle="Zone"
					      height="200"
					      width="330"
				/>	         
				</td>
			</tr> -->
			<!-- End of Zone_id LOV. -->
			<!-- Priyanka Starts -->
			<tr>
			<td><g:Fieldlabel text="Warehouse Type" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.warehouseTypeName" /> 
						<s:textfield name="bean.warehouseTypeName" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.warehouse_type" />
						<g:Lookup 
							  lookupID="lookupWareHouseType"
					          fieldNames="descript,field_code"
							  columnNames="Warehouse"
						      textFieldNames="bean.warehouseTypeName,bean.warehouse_type"
						      actionName="CargoChargeAssessmentEntryAction.action" 
						      task="lookupWareHouseType" 
							  lookupTitle="Warehouse"
						      height="200"
						      width="350"
						/>
			</td>
			</tr>
			<!-- Priyanka Ends -->
			</table>
			</div>
			<!-- Header Ends -->
			
			<!-- Detail Starts -->
			<div class="tabbertab" style="height:360px;overflow: auto;" id="detailTab" >
			<H2>Cargo Service Detail</H2>
			<table>
			<!-- PK -->
			<s:hidden name="detailBean.assess_dtl_serial" />
			<s:hidden name="detailBean.assess_document_number" />
			<s:hidden name="detailBean.reqcoc_document_number" />
			<s:hidden name="detailBean.reqcoc_amendment_number" />
			<!-- PK -->
			<tr>
			<td width="250"><g:Fieldlabel text="Service Type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.service_type" /> 
			<s:textfield name="detailBean.service_type_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.service_type" />
			</td>
			
			<td><g:Fieldlabel text="Quantity"/></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.quantity_weight1" /> 
			<s:textfield name="detailBean.quantity_weight1" size="15" maxlength="7"/>
			</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="Service Name" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.sub_service_type" /> 
			<s:textfield name="detailBean.sub_service_type_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.sub_service_type" />
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity1" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom1" /> 
			<s:textfield name="detailBean.uom_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.uom1" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo Type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_type"/> 
			<s:textfield name="detailBean.cargo_type_desc" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.cargo_type" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Quantity 2" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.quantity_weight2" /> 
			<s:textfield name="detailBean.quantity_weight2" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Handling type" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.handling_type" /> 
			<s:select name="detailBean.handling_type" label="Handling type"
			list="handlingTypeDesc" listKey="key" listValue="value" headerKey="M" />
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity2" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom2" /> 
			<s:textfield name="detailBean.uom2_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.uom2" />
			</td>
			</tr>
			
			<tr>
			
			<td width="150"><g:Fieldlabel text="Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.volume" /> 
			<s:textfield name="detailBean.volume" size="10" maxlength="11"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Unit Of Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.unit_of_volume" /> 
			<s:textfield name="detailBean.unit_of_volume_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.unit_of_volume" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo CIF Value" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_value_cif" /> 
			<s:textfield name="detailBean.cargo_value_cif" size="10" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="General landing Date" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.landing_date_s" /> 
			<s:textfield name="detailBean.landing_date_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'detailBean.landing_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo FOB Value" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.cargo_value_fob" /> 
			<s:textfield name="detailBean.cargo_value_fob" size="10" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="No of DO" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.no_of_do" /> 
			<s:textfield name="detailBean.no_of_do" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="No of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.no_of_package" /> 
			<s:textfield name="detailBean.no_of_package" size="10" maxlength="6"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Back to town" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.back_to_town" /> 
			<s:select name="detailBean.back_to_town" label="Back to town"
			list="backToTownDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Type of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.type_of_package" /> 
			<s:textfield name="detailBean.type_of_package_desc" size="10" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.type_of_package" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Disposal Mode" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.disposal_mode" /> 
			<s:select name="detailBean.disposal_mode" label="Disposal Mode"
			list="disposalModeDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			</tr>
			
			<tr>
			<td width="300"><g:Fieldlabel text="Weight of Cargo for Demurrage" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.weight_demurrage" /> 
			<s:textfield name="detailBean.weight_demurrage" size="15" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Area Occupied" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.area_occupied" /> 
			<s:textfield name="detailBean.area_occupied" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="UOM For Demurrage Quantity" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.uom_demurrage" /> 
			<s:textfield name="detailBean.uom_demurrage_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="detailBean.uom_demurrage" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Is Charitable" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.is_charitable" /> 
			<s:select name="detailBean.is_charitable" label="Is Charitable"
			list="isCharitableDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="Date till demurrage to be paid" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.date_demurrage_paid_s" /> 
			<s:textfield name="detailBean.date_demurrage_paid_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'detailBean.date_demurrage_paid_s',true,'dd-mm-yyyy')">
			</td>
			
			<td width="150"><g:Fieldlabel text="ICD Case" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.icd_code" /> 
			<s:textfield name="detailBean.icd_code" size="5" maxlength="6"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Mode of Operation" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.mode_of_operation" /> 
			<s:select name="detailBean.mode_of_operation" label="Destination Nepal/Bhutan"
			list="modeOfOperationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="250"><g:Fieldlabel text="Service Wise Assesssed Amount" /></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.service_charge_amt" /> 
			<s:textfield name="detailBean.service_charge_amt" size="10" maxlength="6"/>
			</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="Destination Nepal/Bhutan" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="detailBean.destination" /> 
			<s:select name="detailBean.destination" label="Destination Nepal/Bhutan"
			list="destinationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			</tr>
			
			
			</table>
			
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="portOperation.transaction.cargoChargeAssessmentEntry.assessmentDetail.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Detail :"
					fieldNames="service_type_desc,sub_service_type_desc,service_charge_amt"
					columnNames="Service type,Service Name,Service Wise Assessed Amount"
					columnLengths="20,20,20"
					hyperLinkdField="service_type_desc" 
					primaryKeys="assess_dtl_serial,assess_document_number,reqcoc_document_number,reqcoc_amendment_number"
					actionName="CargoChargeAssessmentEntryAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
					
					childLink="CargoChargeAssesmentEntryDODAction.action"
        			childLinkAccessID="portOperation.transaction.cargoChargeAssesmentEntry.tab1.grid.child"
        			childLinkTask="openDofD"
        			childLinkToolTip="click here to add Details"
					
			/>
			</div>
			<!-- Detail Ends -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.cargoChargeAssessmentEntry.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
  <table width="100%">
		<tr>
		<td align="right">	        
			<g:QuickLink text="Back to Assessment Header Show" 
			linkAccessId="portOperation.transaction.cargoChargeAssessmentEntry.show"
			task="show" />	          
		</td>
		</tr>
  </table>
  
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>