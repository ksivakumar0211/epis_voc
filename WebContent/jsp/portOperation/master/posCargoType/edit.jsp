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
	<s:form action="POSCargoTypeAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<table>
		
		<!-- 1 -->
			<tr>
				<td><g:Fieldlabel text="Group Code" isRequired="false" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cargo_category" /> 
					<s:hidden name="bean.cargo_category" />
					<s:textfield name="bean.group_desc" size="30" maxlength="20" readonly="true"
								 cssClass="readOnlyTextBox"/> 
					<g:Lookup 
							  lookupID="lookUpConfig"
					          fieldNames="descript,short_name"
							  columnNames="Description,Short Name"
						      textFieldNames="bean.group_desc,bean.cargo_category"
						      actionName="POSCargoTypeAction.action" 
						      task="lookUpConfig" 
							  lookupTitle="Cargo Category"
						      height="200"
						      width="270"
						/>
				</td>
				
				<td><g:Fieldlabel text="PCS Cargo Type Code" isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="bean.pcs_cargo_type_cd" /> 
				<s:textfield name="bean.pcs_cargo_type_cd" size="30" maxlength="20" />
			</td>	
			</tr>
		<!-- 1 -->
		
		<!-- 2 -->
			<tr>
				<td><g:Fieldlabel text="Sub Group Code" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cargo_type_cd" /> 
					<s:textfield name="bean.cargo_type_cd" size="30" maxlength="10" readonly="true"
								 cssClass="readOnlyTextBox"/> 
				</td>
				<td><g:Fieldlabel text="Sub Group Description" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.cargo_type_desc" /> 
					<s:textfield name="bean.cargo_type_desc" size="30" maxlength="50"/> 
				</td>
			</tr>
			
			<!-- 2 -->
			
			<!-- 3 -->
			
			<tr>
				<td><g:Fieldlabel text="Active" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
			</tr>
			
			<!-- 3 -->
			
<!--  			<tr>
				<td><g:Fieldlabel text="Existing code" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.man_code" /> 
				    <s:textfield name="bean.man_code" size="10" maxlength="10" />
				</td>	
				
				<td><g:Fieldlabel text="Priority Sequence" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.cmb_srl_no" /> 
				    <s:textfield name="bean.cmb_srl_no" size="5" maxlength="2" />
				</td>	
			</tr>-->
			<!-- 2 -->
			<!-- 3 -->
<!--  			<tr>
				<td><g:Fieldlabel text="PCS Cargo Type Code" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.cargo_category" /> 
					<s:hidden name="bean.field_code" />
					<s:textfield name="bean.cargo_category" size="20" maxlength="20" readonly="true"
								 cssClass="readOnlyTextBox"/> 
					<g:Lookup 
							  lookupID="lookUpConfig"
					          fieldNames="field_code,descript"
							  columnNames="Field Code,Description"
						      textFieldNames="bean.field_code,bean.cargo_category"
						      actionName="POSCargoTypeAction.action" 
						      task="lookUpConfig" 
							  lookupTitle="Cargo Category"
						      height="200"
						      width="270"
						/>
				</td>
				
			</tr>-->
			<!-- 3 -->
			
	
	</table>
	<table width="100%">
		<tr>
			<td align="right" colspan="4">
				<g:SubmitButton buttonId="portOperation.master.POScargoType.edit.save" buttonLabel="Save" />
			</td>
		</tr>
	</table>
	</s:form>
	
	<table width="100%" >
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS Cargo Type Code Show Page" 
						     task="show" />	             
			</td>
		</tr>
	</table>
		<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>