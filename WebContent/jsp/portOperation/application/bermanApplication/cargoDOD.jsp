<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html;charset=UTF-8">
</head>

<body>

  <jsp:include page="/jsp/common/header.jsp" />

	<s:form action="BermanApplicationDODAction" method="POST">

		<s:hidden name="task" value="done" />
		<s:hidden name="pk" value="" />

		<s:hidden name="bermanDODBean.berman_document_number" />
		<s:hidden name="bermanDODBean.berman_ammendment_number" />
		<s:hidden name="bermanDODBean.car_sum_number" />
		<s:hidden name="bermanDODBean.car_dtl_number" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<div align="center" style="overflow: auto;">
			<div align="left" style="width: 100%; overflow: auto;" id="tabberidx" class="tabber">

				<div class="tabbertab" style="height: 360px; overflow: auto;">
					<H2>Cargo Summary</H2>
					<table>
						
						<tr>
						<td><g:Fieldlabel text="Import/ Export/ Transshipment Flag" />
							</td>
							<td><s:select name="bean.imp_exp_trns_flg" label="Active"
									list="impExpTrnsFlg" listKey="key" listValue="value"
									headerKey="N" disabled="true" /></td>
							<td><g:Fieldlabel text="Cargo Description"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.cargo_desc" /> <s:textfield
									name="bean.cargo_desc" size="20" readonly="true" cssClass="readOnlyTextBox" /></td>

							
						</tr>

						<tr>
						
							<td><g:Fieldlabel text="Agent Code" isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.agent_cd" />
								<s:textfield name="bean.party_name6" size="14" maxlength="15"
									readonly="true" cssClass="readOnlyTextBox" /> 
								<s:hidden name="bean.agent_cd"></s:hidden>
								<%-- <g:Lookup
									lookupID="lookup_agentCdDOD" 
									fieldNames="agent_nm,pcs_party_cd,party_cd"
									columnNames="Agent Name,PCS Party Code"
									textFieldNames="bean.party_name6,bean.pcs_party_cd6,bean.agent_cd"
									actionName="BermanApplicationAction.action"
									task="lookupAgentCd" 
									lookupTitle="Agent Code" 
									height="200"
									width="270" /> --%> 
							</td>
							<td><g:Fieldlabel text="PCS Party Code" />
							</td>
							<td><s:textfield name="bean.pcs_party_cd6" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>

							
						</tr>
<tr>
							<td><g:Fieldlabel text="Cargo Origin Country"
									isRequired="false" /></td>
							<td><s:fielderror
									fieldName="bean.origin_country_cd" /> <s:textfield
									name="bean.country_name_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox"/> 
									<s:hidden name="bean.origin_country_cd"></s:hidden>
									<%-- <g:Lookup
									lookupID="lookupOriginCountryCd" 
									fieldNames="country_name,pcs_country_cd,country_cd"
									columnNames="Cargo origin Country,PCS Country Code"
									textFieldNames="bean.country_name_cargo,bean.pcs_country_cd_cargo,bean.origin_country_cd"
									actionName="BermanApplicationAction.action"
									task="lookupOriginCountryCd" 
									lookupTitle="Cargo origin Country"
									height="200" 
									width="270" /> --%>
									</td>
									<td><g:Fieldlabel text="PCS Country Code" />
							</td>
							<td><s:textfield name="bean.pcs_country_cd_cargo" size="20"
									maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>

<tr>
							<td><g:Fieldlabel text="Transshipment Port"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.trans_port_cd" />
								<s:textfield name="bean.port_nm_trans" size="14" maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.trans_port_cd"></s:hidden>
								<%-- <g:Lookup
									lookupID="lookup_transPortCd" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Pcs Port Code"
									textFieldNames="bean.port_nm_trans,bean.pcs_port_cd_trans,bean.trans_port_cd"
									actionName="BermanApplicationAction.action"
									task="lookupTransPortCd" 
									lookupTitle="Transshipment Port"
									height="200" 
									width="270" /> --%>
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_trans" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>
						<tr>
							<td><g:Fieldlabel text="Cargo Destination"
									isRequired="false" /></td>
							<td><s:fielderror fieldName="bean.cargo_dest" />
								<s:textfield name="bean.port_nm_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" /> 
									<s:hidden name="bean.cargo_dest"></s:hidden>
								<%-- <g:Lookup
									lookupID="lookup_cargoDest" 
									fieldNames="port_nm,pcs_port_cd,port_cd"
									columnNames="Port Name,Pcs Port Code"
									textFieldNames="bean.port_nm_cargo,bean.pcs_port_cd_cargo,bean.cargo_dest"
									actionName="BermanApplicationAction.action"
									task="lookupCargoDest" 
									lookupTitle="Cargo destination"
									height="200" 
									width="270" />  --%>
							</td>
							<td><g:Fieldlabel text="PCS Port Code" />
							</td>
							<td><s:textfield name="bean.pcs_port_cd_cargo" size="20"
									maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
</tr>

						<tr>
							<td><g:Fieldlabel text="Type of Cargo" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.cargo_type" />
								<s:textfield name="bean.descript_cargo" size="14"
									maxlength="15" readonly="true" cssClass="readOnlyTextBox" />
								<s:hidden name="bean.cargo_type"></s:hidden>
<%-- <g:Lookup
									lookupID="lookup_cargoType" 
									fieldNames="descript,field_code"
									columnNames="Type of Cargo" 
									textFieldNames="bean.descript_cargo,bean.cargo_type"
									actionName="BermanApplicationAction.action"
									task="lookupCargoType" 
									lookupTitle="Type of Cargo" 
									height="200"
									width="270" />  --%>

							</td>
							<td><g:Fieldlabel text="Total Cargo Tonnage"
									isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bean.tot_car_tonn" /> <s:textfield
									name="bean.tot_car_tonn" size="20" maxlength="11" 
									cssClass="readOnlyTextBox" readonly="true"
									/></td>
						</tr>


					</table>
				</div>



				<div class="tabbertab" style="height: 360px;">
					<H2>Cargo Details</H2>
					<table>
						<tr>
							<td><g:Fieldlabel text="Cargo Tonnage" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bermanDODBean.cargo_tonnage" /> <s:textfield
									name="bermanDODBean.cargo_tonnage" size="20" maxlength="12"/></td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="HS Code" isRequired="false" />
							</td>
							<td><s:fielderror fieldName="bermanDODBean.hs_code" /> <s:textfield
									name="bermanDODBean.hs_code" size="20" maxlength="10"/></td>
						</tr>

						<tr>
							<td><g:Fieldlabel text="ITHS / Cargo Description"
									isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bermanDODBean.cargo_desc" /> <s:textfield
									name="bermanDODBean.cargo_desc" size="20" /></td>
						</tr>


					</table>

					<table width="100%">
						<tr>
							<td align="right"><g:MultiEntryButton
									task="okClickForCargoDOD"
									buttonId="portOperation.application.bermanApplication.DOD.ok"
									buttonLabel="OK" gridID="CARGO_DOD_GRID" />
							</td>
						</tr>
					</table>

					<g:Grid tableLabel="Cargo Details:"
						fieldNames="cargo_desc,cargo_tonnage,hs_code"
						columnNames="ITHS/Cargo description,Cargo Tonnage,HS Code"
						columnLengths="20,20,20"
						hyperLinkdField="cargo_desc"
						primaryKeys="car_dtl_number,berman_document_number,berman_ammendment_number,car_sum_number"
						actionName="BermanApplicationDODAction.action"
						task="onGridClickCargoDOD" tableHeightInPx="190"
						gridID="CARGO_DOD_GRID"
						deleteLinkAccessID="portOperation.application.bermanApplication.DOD.grid.delete"
						deleteLink="BermanApplicationDODAction.action"
						deleteLinkTask="onGridDeleteCargoDOD"
						deleteLinkToolTip="Click to delete this Record"
						deleteLinkConfirmationMsg="Are you sure to delete?" />
				</div>


			</div>
		</div>

		<table width=100%>
			<tr align="right">
				<td align=right><g:SubmitButton
						buttonId="portOperation.application.bermanApplication.DOD.done"
						buttonLabel="Done" /></td>
			</tr>
		</table>
		<table width="100%">
			<tr>
				<td align="right"><g:QuickLink
						text="Back to Berman Application Show Page"
						linkAccessId="portOperation.application.bermanApplication.show"
						task="show" /></td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
