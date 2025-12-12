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
	<s:form action="SalvationReportAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<!-- Hidden Field - Start -->
		<!-- PK Field - Start -->
		<s:hidden name="bean.salvation_document_no" />
		<s:hidden name="bean.salvation_amend_no" />
		<!-- PK Field - End -->
		<s:hidden name="bean.salvation_closer" />
		<s:hidden name="bean.salvation_activity" />
		<s:hidden name="bean.zone_id" />
		<s:hidden name="bean.ia_ea_flag" />
		<!-- Hidden Field - End -->
		
		<table>			
			<!-- R1 Start -->
			<tr>				
				<!-- <td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="300px">
				    <s:fielderror fieldName="bean.vcn_no" /> 
				    <s:textfield name="bean.vcn_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.vesselName" />
				    
				    <g:Lookup 
							lookupID="lookup_vcn"
							fieldNames="calinv_vcn,vessel_name"
							columnNames="VCN,Vessel Name"
							textFieldNames="bean.vcn_no,bean.vesselName"
							actionName="SalvationReportAction.action" task="lookupVCN" 
							lookupTitle="VCN"
							height="200"
							width="270"											     
					/>	
				</td>	 -->
				<td width="290"><g:Fieldlabel text="Import/Export Application Number" isRequired="true" /></td>
				<td width = "190">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.appType"/>	
					<!--<s:hidden name="bean.licenseCategoryActive"/>	-->	
					<g:Lookup 
							  lookupID="lookUpIaEaNo"
					          fieldNames="ia_ea_no,vcn,item_no,description_of_goods,agent_name,application_type"
							  columnNames="Import/Export Application Number,VCN,Item No,Cargo,Agent"
						      textFieldNames="bean.ia_ea_no,bean.vcn_no,bean.item_no,bean.cargoDesc,bean.agentName,bean.appType"
						      actionName="SalvationReportAction.action" task="lookUpIaEaNo" 
							  lookupTitle="Import/Export Application Number"
						      height="250"
						      width="600"
					/>
				</td>
				
				<td width="190"><g:Fieldlabel text="VCN"/></td>
					<td width="190">				
						<s:textfield name="bean.vcn_no" size="25" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>		
			</tr>
			<!-- R2 Start -->
			<tr>				
				<td width="190"><g:Fieldlabel text="Item No."/></td>
					<td width="190">				
						<s:textfield name="bean.item_no" size="15" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
					
				<td width="190"><g:Fieldlabel text="Cargo"/></td>
					<td width="190">				
						<s:textfield name="bean.cargoDesc" size="25" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>				
			</tr>
			<!-- R3 Start -->
			<tr>	
				<td width="190"><g:Fieldlabel text="Agent"/></td>
					<td width="190">				
						<s:textfield name="bean.agentName" size="25" readonly="true"
						         	cssClass="readOnlyTextBox"/> 
					</td>
				
				<td><g:Fieldlabel text="Salvation Date" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.salvation_date_s" /> 
				    <s:textfield name="bean.salvation_date_s" size="15" readonly="true"
					         cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.salvation_date_s',false,'dd-mm-yyyy')">
				</td>
				
			</tr>
			<!-- R4 End -->
			<tr>							
				<td><g:Fieldlabel text="Salvage Quantity" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.salvage_qty" /> 
				    <s:textfield name="bean.salvage_qty" size="18" maxlength="15" cssClass="rightToLeft" />
				</td>
				
				<td><g:Fieldlabel text="Salvage UOM" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.salvage_uom" /> 
				    <s:textfield name="bean.salvageUOMDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
				    
				    <s:hidden name="bean.salvage_uom" />
				    
				    <g:Lookup 
							lookupID="lookup_salvageUOM"
							fieldNames="uom_desc,uom_cd"
							columnNames="UOM"
							textFieldNames="bean.salvageUOMDesc,bean.salvage_uom"
							actionName="SalvationReportAction.action" task="lookupSalvageUOM" 
							lookupTitle="UOM"
							height="250"
							width="300"											     
					/>
				</td>			
			</tr>
			<!-- R5 End -->
			<!--<tr>
				<td><g:Fieldlabel text="Import/Export Flag" /></td>
				<td>
					<s:select name="bean.ia_ea_flag" label="Import/Export Flag"
						list="importExportFlagDesc" listKey="key" listValue="value" headerKey="I"
					/>
				</td>			
			</tr>-->
			<!-- R3 End -->
			
			<tr>
				<td colspan="6" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.salvationReport.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Salvation Report Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
			
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>