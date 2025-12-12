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
	
	<s:form action="DGDescriptionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.del_flag" value="N" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="6" maxlength="6"/> 
				</td>
				
				<td><g:Fieldlabel text="IMDG Code or Page No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_code_or_page_no" /> 
					<s:textfield name="bean.imdg_code_or_page_no" size="6" maxlength="6"/> 
				</td>
			
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IMDG Substance" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_substance" /> 
					<s:textfield name="bean.imdg_substance" size="30" maxlength="200" /> 
				</td>
			
				<td><g:Fieldlabel text="Class" isRequired="false" /></td>
				<td>
					<s:textfield name="bean.class_value" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>										
					<g:Lookup 
						  lookupID="class_value"
				          fieldNames="class_value"
						  columnNames="Class"
					      textFieldNames="bean.class_value"
					      actionName="DGClassAction.action" task="lookupDGClasses" 
						  lookupTitle="Class"
					      height="250"
					      width="270"											     
					/>				
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Packing Group" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.packing_group" label="Packing Group"
								list="packingList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.packing_group','','','packing group')"
						/>
				</td>
			
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="EMS No" isRequired="false" /></td>
				<td>
							<s:fielderror fieldName="bean.ems_no" />										
							<s:textfield name="bean.ems_no" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>										
							<g:Lookup 
								  lookupID="ems_no"
						          fieldNames="ems_no"
								  columnNames="EMS No"
							      textFieldNames="bean.ems_no"
							      actionName="DGEmsAction.action" task="lookupEms" 
								  lookupTitle="EMS No"
							      height="250"
							      width="270"											     
							/>				
				</td>
					
				<td><g:Fieldlabel text="MFAG Table No" isRequired="false" /></td>
					<td>
							<s:fielderror fieldName="bean.mfag_table_no" />										
							<s:textfield name="bean.mfag_table_no" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>										
							<g:Lookup 
								  lookupID="mfag_table_no"
						          fieldNames="mfag_table_no_id"
								  columnNames="MFAG Table No"
							      textFieldNames="bean.mfag_table_no"
							      actionName="DGMfagAction.action" task="lookupMfag" 
								  lookupTitle="MFAG Table No"
							      height="250"
							      width="270"											     
							/>				
					</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Marine Pollutants" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.marine_pollutants" label="Marine Pollutants"
								list="pollutantFlagsList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.marine_pollutants','','','marine pollutants')"
						/>
				</td>
			
				<td><g:Fieldlabel text="Limited Quantities" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.limited_quantities" /> 
					<s:textfield name="bean.limited_quantities" size="30" maxlength="30"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Excepted Quantities" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.excepted_quantities" /> 
					<s:textfield name="bean.excepted_quantities" size="30" maxlength="30"/> 
				</td>
			
				<td><g:Fieldlabel text="Stowage and Segregation" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.stowage_and_segregation" /> 
					<s:textfield name="bean.stowage_and_segregation" size="30" maxlength="300"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Propertis and Observation" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.propertis_and_observation" /> 
					<s:textfield name="bean.propertis_and_observation" size="30" maxlength="400"/> 
				</td>
			
				<td><g:Fieldlabel text="IBC Packing Instructions" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ibc_packing_instructions" /> 
					<s:textfield name="bean.ibc_packing_instructions" size="30" maxlength="200"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IBC Special Provisions" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ibc_special_provisions" /> 
					<s:textfield name="bean.ibc_special_provisions" size="30" maxlength="200"/> 
				</td>
			
				<td><g:Fieldlabel text="UN Tank and bulk cont inst" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.un_tank_n_bulk_cont_inst" /> 
					<s:textfield name="bean.un_tank_n_bulk_cont_inst" size="30" maxlength="200"/> 
				</td>
			</tr>
			
			
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.dgDescription.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to DG Description Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="DG Description added by this user after his/her last login:"
	    fieldNames="imdg_un_no,imdg_substance,imdg_code_or_page_no,class_value,packing_group,ems_no,mfag_table_no"
		columnNames="UN No,IMDG Substance,IMDG Code or Page No,Class,Packing Group,EMS No,MFAG Table No"
		columnLengths="10,20,20,10,10,10,10"
		hyperLinkdField="imdg_un_no" primaryKeys="imdg_code_or_page_no,imdg_un_no"
		actionName="DGDescriptionAction.action" task="edit" 
		
		tableHeightInPx="200" 
		
		/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 	
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>