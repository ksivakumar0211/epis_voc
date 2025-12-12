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
	<s:form action="ShutOutCargoAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="bean.chpoe09_document_number" />
		<s:hidden name="bean.chpoe09_amendment_number" />
		<s:hidden name="bean.message_type" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber">
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Site ID" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.site_id" /> 
						<s:textfield name="bean.site_id" size="6" maxlength="6"/> 
					</td>
					
					<td><g:Fieldlabel text="SB No" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.sb_no" /> 
						<s:textfield name="bean.sb_no" size="7" maxlength="7" cssClass="rightToLeft" /> 
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="SB Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.sb_date_s" /> 
						<s:textfield name="bean.sb_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<input type=button class=calB 
								onclick="g_Calendar.show(event,'bean.sb_date_s',true,'dd-mm-yyyy')"> 
					</td>
					
					<td><g:Fieldlabel text="Nature of Cargo" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.nature_of_cargo" /> 
						<s:textfield name="bean.nature_of_cargo" size="2" maxlength="2"/> 
					</td>
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Quantity Shutout" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.qty_shut_out" /> 
						<s:textfield name="bean.qty_shut_out" size="13" maxlength="13" cssClass="rightToLeft" />
					</td>
					
					<!-- <td><g:Fieldlabel text="Unit of Quantity" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.unit_qty" /> 
						<s:textfield name="bean.unit_qty" size="3" maxlength="3"/> 
					</td> -->
					<!-- LOV field added on 22.08.2012,As instructed by Subhabrata da. -PROSENJIT -->
					<td width="150"><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td width = "190">
					<s:textfield name="bean.uomDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.unit_qty"/>			
					<g:Lookup 
							  lookupID="lookUpUom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM"
						      textFieldNames="bean.uomDesc,bean.unit_qty"
						      actionName="ShutOutCargoAction.action" task="lookUpUom" 
							  lookupTitle="UOM"
						      height="250"
						      width="300"
					/>
					</td>
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Whether cargo back to town" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.cargo_back_to_town" /> 
						<s:select name="bean.cargo_back_to_town" label="Back To Town"
							list="cargoBackToTownDesc" listKey="key" listValue="value" headerKey="Y" />
					</td>
					
					<td><g:Fieldlabel text="Status" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.status_flag" /> 
						<s:select name="bean.status_flag" label="Status Flag"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />
					</td>
				</tr>
			<!-- 4 -->
			</table>
			</div>
			<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
			<H2>Shut Out Cargo Details</H2>
			<s:hidden name="detailBean.chpoe09_document_number" />
			<s:hidden name="detailBean.chpoe09_amendment_number" />
			<s:hidden name="detailBean.chpoe09_cont_srl_no" />

			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Container No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="detailBean.container_no" /> 
						<s:textfield name="detailBean.container_no" size="11" maxlength="11"/> 
					</td>
					
					<td><g:Fieldlabel text="Package No." isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="detailBean.pkg_no" /> 
						<s:textfield name="detailBean.pkg_no" size="11" maxlength="11"/> 
					</td>
				</tr>
				<!-- 1 -->
			</table>
			<table width="100%">
				<tr>
					<td align="right">
		 				<g:MultiEntryButton task="okClickEditDetail" 
		 								    buttonId="portOperation.application.shutOutCargo.tab1.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Shut Out Cargo Details:"
					fieldNames="container_no,pkg_no"
					columnNames="Container No,Package No."
					columnLengths="20,20"
					hyperLinkdField="container_no" 
					primaryKeys="chpoe09_cont_srl_no,chpoe09_document_number,chpoe09_amendment_number"
					actionName="ShutOutCargoAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
					
        			deleteLinkAccessID="portOperation.application.shutOutCargo.tab1.grid.delete"
					deleteLink="ShutOutCargoAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.application.shutOutCargo.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Shut Out Cargo Application Show" 
							     linkAccessId="portOperation.application.shutOutCargo.show"
							     task="show" />	          
				</td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>