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

<s:form action="IGMManifestationAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="height:330px;overflow: auto;">
	<H2>Header</H2>
	<table>
	<!-- PK -->
	<s:hidden name="bean.chpoi03_document_number" />
	<s:hidden name="bean.chpoi03_amendment_number" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Custom house Code" isRequired="true" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.custom_house_code" /> 
		<s:textfield name="bean.custom_house_code" size="20" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="IGM No" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.igm_no" /> 
		<s:textfield name="bean.igm_no" size="20" maxlength="7" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="IGM Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.igm_date_s" />
		<s:textfield name="bean.igm_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="IMO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.imo_code_of_vessel" /> 
		<s:textfield name="bean.imo_code_of_vessel" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Call Sign"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_code" /> 
		<s:textfield name="bean.vessel_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Voyage no"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.voyage_no" /> 
		<s:textfield name="bean.voyage_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Shipping Line Code"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.shipping_line_code" /> 
		<s:textfield name="bean.shipping_line_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Shipping Agent Code"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.shipping_agent_code" /> 
		<s:textfield name="bean.shipping_agent_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.shipping_agent_code" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Shipping Agent" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_shipping_agent_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Master Name"/></td>
	<td width="250">
	  	<s:fielderror fieldName="bean.master_name" /> 
		<s:textfield name="bean.master_name" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Arrival Port"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.port_of_arrival" /> 
		<s:textfield name="bean.port_of_arrival_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.port_of_arrival" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Arrival Port" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_port_of_arrival_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Last Port Called"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.last_port_called" /> 
		<s:textfield name="bean.last_port_called_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.last_port_called" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Last Port Called" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_last_port_called_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Same bottom cargo" /></td>
	<td width="250">
		<s:hidden name="bean.same_bottom_cargo"></s:hidden>
		<s:select name="bean.same_bottom_cargo" label="Same bottom cargo"
		list="sameBottomCargoDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Port called prior to Last port"/></td>
  	<td width="250">
		<s:fielderror fieldName="bean.port_called_prior_lpc" /> 
		<s:textfield name="bean.port_called_prior_lpc_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.port_called_prior_lpc" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Port called prior to Last port" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_port_called_prior_lpc_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Ship Stores Declartion" /></td>
	<td width="250">
		<s:hidden name="bean.ship_stores_declaration"></s:hidden>
		<s:select name="bean.ship_stores_declaration" label="Ship Stores Declartion"
		list="shipStoresDeclartionDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Port called prior to prior to last port"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.port_called_prior_loflpc" /> 
		<s:textfield name="bean.port_called_prior_loflpc_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.port_called_prior_loflpc" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Port called prior to prior to last port" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_port_called_prior_loflpc_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Crew List Declaration" /></td>
	<td width="250">
		<s:hidden name="bean.crew_list_declaration"></s:hidden>
		<s:select name="bean.crew_list_declaration" label="Crew List Declaration"
		list="crewListDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Vessel type"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.vessel_type" /> 
		<s:textfield name="bean.vessel_type_desc" size="15" maxlength="1" readonly="true" cssClass="readOnlyTextBox" /> 
		<s:hidden name="bean.vessel_type" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Vessel type" /></td>
	<td width="250">
	<s:textfield name="bean.pcs_vsl_type_cd" size="10" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Total no. of Lines"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.total_no_of_lines" /> 
		<s:textfield name="bean.total_no_of_lines" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	</tr>
	
	<tr>
	
	<td width="150"><g:Fieldlabel text="Brief Description of Cargo"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.brief_cargo_description" /> 
		<s:textfield name="bean.brief_cargo_description" size="20" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Expected date & time of Arrival"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.eta_s" />
		<s:textfield name="bean.eta_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
	</td>
	
	<td width="150"><g:Fieldlabel text="Light house dues"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.light_house_dues" /> 
		<s:textfield name="bean.light_house_dues" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	</tr>
	
	<tr>
	
	<td width="150"><g:Fieldlabel text="Passenger List" /></td>
	<td width="250">
		<s:hidden name="bean.passenger_list"></s:hidden>
 		<s:select name="bean.passenger_list" label="Passenger List"
		list="passengerListDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Crew Effect Decleration" /></td>
	<td width="250">
		<s:hidden name="bean.crew_effect_declaration"></s:hidden>
		<s:select name="bean.crew_effect_declaration" label="Crew Effect Decleration"
		list="crewEffectDeclarationDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Maritime Declaration" /></td>
	<td width="250">
		<s:hidden name="bean.maritime_declaration"></s:hidden>
		<s:select name="bean.maritime_declaration" label="Maritime Declaration"
		list="maritimeDeclarationDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Terminal Operator code" /></td>
	<td width="250">
		<s:fielderror fieldName="bean.terminal_operator_code" /> 
		<s:textfield name="bean.terminal_operator_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Entry Inward Date Time"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.entry_inward_s" />
		<s:textfield name="bean.entry_inward_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
	</td>
	
	<td width="150"><g:Fieldlabel text="Status Flag" /></td>
	<td width="250">
		<s:hidden name="bean.status_flag"></s:hidden>
		<s:select name="bean.status_flag" label="Status Flag"
		list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" disabled="true"
		/>
	</td>
	
	</tr>
	
		<tr>
		<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="300px">
				    <s:fielderror fieldName="bean.vcn" /> 
				    <s:textfield name="bean.vcn" size="20" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.vesselName" />
				    
				    <g:Lookup 
							lookupID="lookupVCN"
							fieldNames="calinv_vcn,vessel_name"
							columnNames="VCN,Vessel Name"
							textFieldNames="bean.vcn,bean.vesselName"
							actionName="IGMManifestationAction.action" task="lookupVCN" 
							lookupTitle="VCN"
							height="200"
							width="270"											     
					/>	
				</td>	
	</tr>
</table>
	</div>
	<!--Header ends-->
	
	<!--Cargo Detail starts-->
	<div class="tabbertab" style="height:360px;overflow: auto;" id="cargoTab" >
	<H2>Cargo Detail</H2>
	<table>
	<!-- PK -->
	<s:hidden name="cargoBean.chpoi03_document_number" />
	<s:hidden name="cargoBean.chpoi03_amendment_number" />
	<s:hidden name="cargoBean.chpoi03_srl_no" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.line_no"/> 
		<s:textfield name="cargoBean.line_no" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Sub Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.sub_line_no" /> 
		<s:textfield name="cargoBean.sub_line_no" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="B/L No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.bl_no" /> 
		<s:textfield name="cargoBean.bl_no" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="B/L Date"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.bl_date_s" />
		<s:textfield name="cargoBean.bl_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>					 
	</td>
	
	<td width="150"><g:Fieldlabel text="Load port"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.port_of_loading" /> 
		<s:textfield name="cargoBean.port_of_loading_desc" size="20" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.port_of_loading" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Load port" /></td>
	<td width="250">
	<s:textfield name="cargoBean.pcs_port_of_loading_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Destination Port"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.port_of_destination" /> 
		<s:textfield name="cargoBean.port_of_destination_desc" size="20" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.port_of_destination" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Destination Port" /></td>
	<td width="250">
	<s:textfield name="cargoBean.pcs_port_of_destination_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="MLO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.mlo_code" /> 
		<s:textfield name="cargoBean.mlo_code" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="House B/L No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.house_bl_no" /> 
		<s:textfield name="cargoBean.house_bl_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="House B/L Date"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.house_bl_date_s"/>
		<s:textfield name="cargoBean.house_bl_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Importers name"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.importer_name" /> 
		<s:textfield name="cargoBean.importer_name" size="20" maxlength="35" readonly="true" cssClass="readOnlyTextBox" /> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Address1"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.address_1" /> 
		<s:textfield name="cargoBean.address_1" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Address2"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.address_2" /> 
		<s:textfield name="cargoBean.address_2" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Address3"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.address_3" /> 
		<s:textfield name="cargoBean.address_3" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Other Notifying Party"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.name_of_any_other_np" /> 
		<s:textfield name="cargoBean.name_of_any_other_np" size="20" maxlength="35" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Address1"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.np_address_1" /> 
		<s:textfield name="cargoBean.np_address_1" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Address2"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.np_address_2" /> 
		<s:textfield name="cargoBean.np_address_2" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Address3"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.np_address_3" /> 
		<s:textfield name="cargoBean.np_address_3" maxlength="35" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Nature of Cargo"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.nature_of_cargo" /> 
		<s:textfield name="cargoBean.nature_of_cargo_desc" size="20" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.nature_of_cargo" />
	</td>
	
	<td width="150"><g:Fieldlabel text="PCS Nature of Cargo" /></td>
	<td width="250">
	<s:textfield name="cargoBean.pcs_nature_of_cargo_desc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Item Type"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.item_type" /> 
		<s:textfield name="cargoBean.item_type" size="20" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Cargo Movement"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.cargo_movement" /> 
		<s:textfield name="cargoBean.cargo_movement" size="20" maxlength="2" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Discharge Port"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.port_of_discharge" /> 
		<s:textfield name="cargoBean.port_of_discharge" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="No of Pack"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.number_of_packages" /> 
		<s:textfield name="cargoBean.number_of_packages" size="20" maxlength="8" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Type of Pack"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.type_of_packages" /> 
		<s:textfield name="cargoBean.type_of_packages" size="20" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Gross Weight"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.gross_weight" /> 
		<s:textfield name="cargoBean.gross_weight" size="20" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Unit Of Weight"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.unit_of_weight" /> 
		<s:textfield name="cargoBean.unit_of_weight" size="20" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Gross Volume"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.gross_volume" /> 
		<s:textfield name="cargoBean.gross_volume" size="20" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Unit of Volume"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.unit_of_volume" /> 
		<s:textfield name="cargoBean.unit_of_volume" size="20" maxlength="13" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Marks of Numbers"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.marks_of_numbers" /> 
		<s:textfield name="cargoBean.marks_of_numbers" size="20" maxlength="300" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Goods description"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.goods_description" /> 
		<s:textfield name="cargoBean.goods_description" size="20" maxlength="250" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="UNO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.uno_code" /> 
		<s:textfield name="cargoBean.uno_code" size="20" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="IMO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.imo_code" /> 
		<s:textfield name="cargoBean.imo_code" size="20" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Transit Bond No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.transit_bond_no" /> 
		<s:textfield name="cargoBean.transit_bond_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Carrier Agency Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.carrier_agency_code" /> 
		<s:textfield name="cargoBean.carrier_agency_code" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Mode of Transport"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.mode_of_transport" /> 
		<s:textfield name="cargoBean.mode_of_transport" size="20" maxlength="1" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>

	<tr>
	<!-- LOV modified by PROSENJIT on 23.08.2012, as instructed by Subhbrata da. -->
	<td><g:Fieldlabel text="Cargo Description"/></td>
	<td>
		<s:fielderror fieldName="cargoBean.cargo_cd" /> 
		<s:textfield name="cargoBean.cargo_cd_desc" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.cargo_cd" />
		<g:Lookup 
				lookupID="lookUpCargo"
				fieldNames="cargo_cd_desc,cargo_cd"
				columnNames="Cargo Description"
				textFieldNames="cargoBean.cargo_cd_desc,cargoBean.cargo_cd"
				actionName="IGMManifestationAction.action" 
				task="lookUpCargo" 
				lookupTitle="Cargo Description"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
		 		<g:MultiEntryButton task="okClickEditCargo" 
		 		 buttonId="portOperation.transaction.cargoDetails.tab1.ok" buttonLabel="OK" gridID="cargoGrid"/>
			</td>
		</tr>
	</table>
	
	
	<!-- Grid modified by PROSENJIT on 23.08.2012, as instructed by Subhbrata da. -->
	<g:Grid tableLabel="Cargo Detail:"
					detailLinkAccessID="portOperation.transaction.igmManifestation.cargoDetail.Grid"
	        		fieldNames="line_no,sub_line_no,bl_no,cargo_cd_desc"
					columnNames="Line No,Sub Line No,B/L No,Cargo Description"
					columnLengths="20,20,20,20"
					hyperLinkdField="line_no" 
					primaryKeys="chpoi03_document_number,chpoi03_amendment_number,chpoi03_srl_no"
					actionName="IGMManifestationAction.action" 
					task="onGridClickForCargo" 
					tableHeightInPx="100"
					gridID="cargoGrid"
					
	 />
			
			
	</div>
	<!--Cargo Detail ends-->
	
	<!--Container Detail starts-->
	<div class="tabbertab" style="height:360px;overflow: auto;" id="containerTab">
	<H2>Container Detail</H2>
	<table>
	<!-- PK -->
	<s:hidden name="containerBean.chpoi03_document_number" />
	<s:hidden name="containerBean.chpoi03_amendment_number" />
	<s:hidden name="containerBean.chpoi03_cont_srl_no" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.line_no" /> 
		<s:textfield name="containerBean.line_no" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Sub Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.sub_line_no" /> 
		<s:textfield name="containerBean.sub_line_no" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container no"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_no" /> 
		<s:textfield name="containerBean.container_no" size="20" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Container seal No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_seal_no" /> 
		<s:textfield name="containerBean.container_seal_no" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container Agent Code"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_agent_code" /> 
		<s:textfield name="containerBean.container_agent_code" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container status"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_status" /> 
		<s:hidden name="containerBean.container_status"></s:hidden>
		<s:select name="containerBean.container_status" label="Container status"
		list="containerStatusDesc" listKey="key" listValue="value" headerKey="NOR" disabled="true"
		/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Tot no. of Pack in Container"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.total_no_of_packages_in_cont" /> 
		<s:textfield name="containerBean.total_no_of_packages_in_cont" size="20" maxlength="8" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container weight"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_weight" /> 
		<s:textfield name="containerBean.container_weight" size="20" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="ISO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.iso_code" /> 
		<s:textfield name="containerBean.iso_code" size="20" maxlength="4" readonly="true" cssClass="readOnlyTextBox"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="SOC Flag"/></td>
	<td width="250">
	    <s:hidden name="containerBean.soc_flag"></s:hidden>
		<s:select name="containerBean.soc_flag" label="SOC Flag"
		list="socFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"
		/>
	</td>
	</tr>
	

	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
		 		<g:MultiEntryButton task="okClickEditContainer" 
		 		 buttonId="portOperation.transaction.containerDetails.tab2.ok" buttonLabel="OK" gridID="containerGrid"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Container Detail:"
					detailLinkAccessID="portOperation.transaction.igm.containerDetail.Grid"
	        		fieldNames="line_no,sub_line_no,container_no"
					columnNames="Line No,Sub Line No,Container no"
					columnLengths="20,20,20"
					hyperLinkdField="line_no" 
					primaryKeys="chpoi03_document_number,chpoi03_amendment_number,chpoi03_cont_srl_no"
					actionName="IGMManifestationAction.action" 
					task="onGridClickForContainer" 
					tableHeightInPx="100"
					gridID="containerGrid"
					
	 />
			
			
	</div>
	<!--Container Detail ends-->
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.igmManifestation.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="portOperation.transaction.igmManifestation.show" text="Back to IGM Manifestation Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>