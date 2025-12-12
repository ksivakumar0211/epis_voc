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
	
	<s:form action="EquipmentRequiredAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
					
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Equipment Id" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.equipment_id" /> 
					<s:textfield name="bean.equipment_id" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Description" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.description" /> 
					<s:textfield name="bean.description" size="30" maxlength="30"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Type" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.type" label="Type"
								list="equipmentTypesList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.type','','','type')"
						/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>	
			<!-- R1 End -->			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.equipmentRequired.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Equipment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>