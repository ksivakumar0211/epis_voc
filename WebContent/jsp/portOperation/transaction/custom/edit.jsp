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

<s:form action="CustomAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<div align="center" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!--Header starts-->
	<div class="tabbertab" style="height:330px;overflow: auto;">
	<H2>Header</H2>
	<table>
	<!-- PK -->
	<s:hidden name="bean.custom_doc_id" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Custom Doc No" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.custom_doc_no" /> 
		<s:textfield name="bean.custom_doc_no" size="20" maxlength="20"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Custom Doc App Date" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.custom_doc_app_dt_s" />
		<s:textfield name="bean.custom_doc_app_dt_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
		<input type=button class=calB 
		onclick="g_Calendar.show(event,'bean.custom_doc_app_dt_s',false,'dd-mm-yyyy')">
	</td>
	
	<td width="150"><g:Fieldlabel text="Custom house ID"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.custom_house_id" /> 
		<s:textfield name="bean.custom_house_id" size="20" maxlength="20"/> 
	</td>
	</tr>
	
	<tr>

		
	<td width="150"><g:Fieldlabel text="VCN"/></td>
		<td width="250">
			<s:fielderror fieldName="bean.vcn_no" /> 
			<s:textfield name="bean.vcn_no" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
			<g:Lookup 
					lookupID="lookUpVCN"
					fieldNames="vcn"
					columnNames="VCN"
					textFieldNames="bean.vcn_no"
					actionName="CustomAction.action" 
					task="lookUpVCN" 
					lookupTitle="VCN"
					height="200"
					width="500"
				/>
		</td> 
		
		<td width="150"><g:Fieldlabel text="Arrival Port"/></td>
		<td width="250">
		<s:fielderror fieldName="bean.port_of_arrival" /> 
		<s:textfield name="bean.port_of_arrival_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.port_of_arrival" />
		<g:Lookup 
				lookupID="lookUpPortOfArrival"
				fieldNames="port_nm,port_cd"
				columnNames="Port Of Arrival"
				textFieldNames="bean.port_of_arrival_desc,bean.port_of_arrival"
				actionName="CustomAction.action" 
				task="lookUpPortOfArrival" 
				lookupTitle="Arrival Port"
				height="200"
				width="350"
			/>
	    </td>
		           
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Last Port Called"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.last_port_called" /> 
		<s:textfield name="bean.last_port_called_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.last_port_called" />
		<g:Lookup 
				lookupID="lookUpLastPortCalled"
				fieldNames="port_nm,port_cd"
				columnNames="Last Port Called"
				textFieldNames="bean.last_port_called_desc,bean.last_port_called"
				actionName="CustomAction.action" 
				task="lookUpLastPortCalled" 
				lookupTitle="Last Port Called"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Port called prior to Last port"/></td>
  	<td width="250">
		<s:fielderror fieldName="bean.port_called_prior_lpc" /> 
		<s:textfield name="bean.port_called_prior_lpc_desc" size="15" maxlength="6" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="bean.port_called_prior_lpc" />
		<g:Lookup 
				lookupID="lookUpPcpl"
				fieldNames="port_nm,port_cd"
				columnNames="Port called prior to Last port"
				textFieldNames="bean.port_called_prior_lpc_desc,bean.port_called_prior_lpc"
				actionName="CustomAction.action" 
				task="lookUpPcpl" 
				lookupTitle="Port called prior to Last port"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Purpose" /></td>
	<td width="250">
		<s:select name="bean.purpose" label="Purpose"
		list="purposeDesc" listKey="key" listValue="value" headerKey="E"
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
	<s:hidden name="cargoBean.custom_doc_id" />
	<s:hidden name="cargoBean.srl_no" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.line_no"/> 
		<s:textfield name="cargoBean.line_no" size="20" maxlength="4"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Sub Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.sub_line_no" /> 
		<s:textfield name="cargoBean.sub_line_no" size="20" maxlength="4"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="CIF Value"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.fob_cif_value" /> 
		<s:textfield name="cargoBean.fob_cif_value" size="20" maxlength="15"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Port Of Loading"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.port_of_loading" /> 
		<s:textfield name="cargoBean.port_of_loading_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.port_of_loading" />
		<g:Lookup 
				lookupID="lookUpLoadPort"
				fieldNames="port_nm,port_cd"
				columnNames="Port Of Loading"
				textFieldNames="cargoBean.port_of_loading_desc,cargoBean.port_of_loading"
				actionName="CustomAction.action" 
				task="lookUpLoadPort" 
				lookupTitle="Port Of Loading"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Port Of Destination"/></td>
	<td width="250">
	<s:fielderror fieldName="cargoBean.port_of_destination"></s:fielderror>
	<s:textfield name="cargoBean.port_of_destination_desc" size="15" readonly="true" cssClass="readOnlyTextBox"></s:textfield>
	<s:hidden name="cargoBean.port_of_destination"></s:hidden>
	<g:Lookup textFieldNames="cargoBean.port_of_destination_desc,cargoBean.port_of_destination" 
			  lookupID="lookUpDestPort" 
			  task="lookUpDestPort" 
			  actionName="CustomAction" 
			  columnNames="Port Of Destination"
			  fieldNames="port_nm,port_cd"
			  lookupTitle="Port Of Destination"
			  height="200"
			  width="350"
			  paramFieldNames="Port Of Loading"
			  paramLists="cargoBean.port_of_loading"
	/>
	</td>
	
	<td width="150"><g:Fieldlabel text="House B/L No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.house_bl_no" /> 
		<s:textfield name="cargoBean.house_bl_no" size="20" maxlength="4"/> 
	</td>
	
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Importer's name"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.importer_name" /> 
		<s:textfield name="cargoBean.importer_name" size="20" maxlength="35"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Importer's address"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.address" /> 
		<s:textfield name="cargoBean.address" size="20" maxlength="35"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="House B/L Date"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.house_bl_date_s" />
		<s:textfield name="cargoBean.house_bl_date_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>					 
		<input type=button class=calB 
		onclick="g_Calendar.show(event,'cargoBean.house_bl_date_s',false,'dd-mm-yyyy')">
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="No of Pack"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.number_of_packages" /> 
		<s:textfield name="cargoBean.number_of_packages" size="20" maxlength="8"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Type of Pack"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.type_of_packages" /> 
		<s:textfield name="cargoBean.type_of_packages" size="20" maxlength="3"/> 
	</td>
	</tr>
		
	<tr>
	<td width="150"><g:Fieldlabel text="Gross Volume"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.gross_volume" /> 
		<s:textfield name="cargoBean.gross_volume" size="20" maxlength="13"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Unit of Volume"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.unit_of_volume" /> 
		<s:textfield name="cargoBean.unit_of_volume_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.unit_of_volume" />
		<g:Lookup 
				lookupID="lookUpUOMVol"
				fieldNames="uom_desc,uom_cd"
				columnNames="Unit of Volume"
				textFieldNames="cargoBean.unit_of_volume_desc,cargoBean.unit_of_volume"
				actionName="CustomAction.action" 
				task="lookUpUOMVol" 
				lookupTitle="Unit of Volume"
				height="200"
				width="350"
			/>
	</td>
	</tr>
	
	<tr>
		<td width="150"><g:Fieldlabel text="Gross Weight"/></td>
		<td width="250">
			<s:fielderror fieldName="cargoBean.gross_weight" /> 
			<s:textfield name="cargoBean.gross_weight" size="20" maxlength="13"/> 
		</td>
		
		<td width="150"><g:Fieldlabel text="Unit Of Weight"/></td>
		<td width="250">
			<s:fielderror fieldName="cargoBean.unit_of_weight" /> 
			<s:textfield name="cargoBean.unit_of_weight_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
			<s:hidden name="cargoBean.unit_of_weight" />
			<g:Lookup 
					lookupID="lookUpUOMWt"
					fieldNames="uom_desc,uom_cd"
					columnNames="Unit Of Weight"
					textFieldNames="cargoBean.unit_of_weight_desc,cargoBean.unit_of_weight"
					actionName="CustomAction.action" 
					task="lookUpUOMWt" 
					lookupTitle="Unit Of Weight"
					height="200"
					width="350"
				/>
		</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Marks Of Numbers"/></td>
	<td width="250">
	<s:fielderror fieldName="cargoBean.marks_of_numbers"></s:fielderror>
	<s:textfield name="cargoBean.marks_of_numbers" size="20" maxlength="300"></s:textfield>
	</td>
	
	<td width="150"><g:Fieldlabel text="Goods Description"/></td>
	<td width="250">
	<s:fielderror fieldName="cargoBean.goods_description"></s:fielderror>
	<s:textfield name="cargoBean.goods_description" size="20" maxlength="250"></s:textfield>
	</td>
	
	<td width="150"><g:Fieldlabel text="Cargo"/></td>
	<td width="250">
	<s:fielderror fieldName="cargoBean.cargo_cd"></s:fielderror>
	<s:textfield name="cargoBean.cargo_desc" size="15" readonly="true" cssClass="readOnlyTextBox"></s:textfield>
	<s:hidden name="cargoBean.cargo_cd"></s:hidden>
	<g:Lookup 
			textFieldNames="cargoBean.cargo_desc,cargoBean.cargo_cd" 
			lookupID="lookUpCargo" 
			task="lookUpCargo" 
			actionName="CustomAction" 
			columnNames="Cargo" 
			fieldNames="cargo_cd_desc,cargo_cd" 
			lookupTitle="Cargo"
			height="200"
			width="350"
			/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="UNO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.uno_code" /> 
		<s:textfield name="cargoBean.uno_code" size="20" maxlength="5"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="IMO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.imo_code" /> 
		<s:textfield name="cargoBean.imo_code" size="20" maxlength="3"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Transit Bond No"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.transit_bond_no" /> 
		<s:textfield name="cargoBean.transit_bond_no" size="20" maxlength="10"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Carrier Agency"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.carrier_agency_code" /> 
		<s:textfield name="cargoBean.carrier_agency_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.carrier_agency_code" />
		<g:Lookup 
				lookupID="lookUpCarrierAgencyCd"
				fieldNames="agent_nm,party_cd"
				columnNames="Carrier Agency"
				textFieldNames="cargoBean.carrier_agency_desc,cargoBean.carrier_agency_code"
				actionName="CustomAction.action" 
				task="lookUpCarrierAgencyCd" 
				lookupTitle="Carrier Agency"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Mode of Transport" /></td>
	<td width="250">
		<s:select name="cargoBean.mode_of_transport" label="Mode of Transport"
		list="modeOfTransportDesc" listKey="key" listValue="value" headerKey="R"
		/>
	</td>
	
	<td width="150"><g:Fieldlabel text="MLO"/></td>
	<td width="250">
		<s:fielderror fieldName="cargoBean.mlo_code" /> 
		<s:textfield name="cargoBean.mlo_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="cargoBean.mlo_code" />
		<g:Lookup 
				lookupID="lookUpMLO"
				fieldNames="agent_nm,party_cd"
				columnNames="MLO"
				textFieldNames="cargoBean.mlo_desc,cargoBean.mlo_code"
				actionName="CustomAction.action" 
				task="lookUpMLO" 
				lookupTitle="MLO"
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
		 		 buttonId="portOperation.transaction.custom.cargoDetail.tab1.edit.ok" buttonLabel="OK" gridID="cargoGrid"/>
			</td>
		</tr>
	</table>
	
		<g:Grid tableLabel="Cargo Detail:"
					detailLinkAccessID="portOperation.transaction.custom.cargoDetail.grid"
	        		fieldNames="line_no,sub_line_no,house_bl_no"
					columnNames="Line No,Sub Line No,House B/L No"
					columnLengths="20,20,20"
					hyperLinkdField="line_no" 
					primaryKeys="custom_doc_id,srl_no"
					actionName="CustomAction.action" 
					task="onGridClickForCargo" 
					tableHeightInPx="100"
					gridID="cargoGrid"
					
					deleteLinkAccessID="portOperation.transaction.custom.cargoDetail.show.delete"
					deleteLink="CustomAction.action"
					deleteLinkTask="onGridDeleteCargo"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" />
	</div>
	<!--Cargo Detail ends-->
	
	<!--Container Detail starts-->
	<div class="tabbertab" style="height:360px;overflow: auto;" id="containerTab" >
	<H2>Container Detail</H2>
	<table>
	<!-- PK -->
	<s:hidden name="containerBean.custom_doc_id" />
	<s:hidden name="containerBean.srl_no" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.line_no" /> 
		<s:textfield name="containerBean.line_no" size="20" maxlength="4"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Sub Line No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.sub_line_no" /> 
		<s:textfield name="containerBean.sub_line_no" size="20" maxlength="4"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container no"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_no" /> 
		<s:textfield name="containerBean.container_no" size="20" maxlength="11"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Container seal No"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_seal_no" /> 
		<s:textfield name="containerBean.container_seal_no" size="20" maxlength="15"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container Agent Code"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_agent_code" /> 
		<s:textfield name="containerBean.container_agent_desc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
		<s:hidden name="containerBean.container_agent_code" />
		<g:Lookup 
				lookupID="lookUpContainerAgent"
				fieldNames="agent_nm,party_cd"
				columnNames="Container Agent Code"
				textFieldNames="containerBean.container_agent_desc,containerBean.container_agent_code"
				actionName="CustomAction.action" 
				task="lookUpContainerAgent" 
				lookupTitle="Container Agent Code"
				height="200"
				width="350"
			/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Container status"/></td>
	
	<td width="250">
		<s:fielderror fieldName="containerBean.container_status" /> 
		<s:select name="containerBean.container_status" label="Container status"
		list="containerStatusDesc" listKey="key" listValue="value" headerKey="NOR"
		/>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Tot no. of Pack in Container"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.total_no_of_packages_in_cont" /> 
		<s:textfield name="containerBean.total_no_of_packages_in_cont" size="20" maxlength="8"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Container weight"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.container_weight" /> 
		<s:textfield name="containerBean.container_weight" size="20" maxlength="15"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="ISO Code"/></td>
	<td width="250">
		<s:fielderror fieldName="containerBean.iso_code" /> 
		<s:textfield name="containerBean.iso_code" size="20" maxlength="4"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="SOC Flag"/></td>
	<td width="250">
		<s:select name="containerBean.soc_flag" label="SOC Flag"
		list="socFlagDesc" listKey="key" listValue="value" headerKey="N"
		/>
	</td>
	</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
		 		<g:MultiEntryButton task="okClickEditContainer" 
		 		 buttonId="portOperation.transaction.custom.containerDetail.tab2.edit.ok" buttonLabel="OK" gridID="containerGrid"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Container Detail:"
					detailLinkAccessID="portOperation.transaction.custom.containerDetail.grid"
	        		fieldNames="line_no,sub_line_no,container_no"
					columnNames="Line No,Sub Line No,Container no"
					columnLengths="20,20,20"
					hyperLinkdField="line_no" 
					primaryKeys="custom_doc_id,srl_no"
					actionName="CustomAction.action" 
					task="onGridClickForContainer" 
					tableHeightInPx="100"
					gridID="containerGrid"
					
					deleteLinkAccessID="portOperation.transaction.custom.containerDetail.show.delete"
					deleteLink="CustomAction.action"
					deleteLinkTask="onGridDeleteContainer"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" />
	</div>
	<!--Container Detail ends-->
	
	</div></div>
	
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.custom.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
</s:form>

<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="portOperation.transaction.custom.show" text="Back to Custom Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>