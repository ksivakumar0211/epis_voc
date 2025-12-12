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
	<s:form action="UOMAction"  method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>
		   
		   
		    			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="UOM Class Description" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.uom_class_desc" /> 
					<s:textfield name="bean.uom_class_desc" size="40" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:hidden name="bean.uom_class_cd" />
					<g:Lookup 	fieldNames="uom_class_desc,uom_class_cd"
													columnNames="UOM Class Description"
													textFieldNames="bean.uom_class_desc,bean.uom_class_cd"
													actionName="UOMAction.action" task="lookupUOMClass"
													lookupTitle="UOM Class Description" height="200" width="300" 
													lookupID="lookupUOMClass" /> 
				</td>
	
				
													
			<td><g:Fieldlabel text="UOM Code" isRequired="true" /></td>
				<td >
					<s:fielderror fieldName="bean.uom_cd" /> 
					<s:textfield name="bean.uom_cd" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>										
			</tr>
		    <tr>
		    <td width="160" ><g:Fieldlabel text="UOM Description" /></td>
				<td>
					   <s:fielderror fieldName="bean.uom_desc" /> 
					   <s:textfield name="bean.uom_desc" size="40" maxlength="50"/> 
				</td>
				<td width="130"><g:Fieldlabel text="PCS UOM Code" /></td>
				<td>
					   <s:fielderror fieldName="bean.pcs_uom_cd" /> 
					   <s:textfield name="bean.pcs_uom_cd" size="20" maxlength="20"/> 
				</td>
		    </tr>
		   
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
			
			   <td width="160"><g:Fieldlabel text="PCS UOM Description" /></td>
						<td>
							   <s:fielderror fieldName="bean.pcs_uom_desc" /> 
							   <s:textfield name="bean.pcs_uom_desc" size="40" maxlength="50"/> 
						</td>
						
				<td width="130"><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R2 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton  buttonId="vessel.master.uom.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to UOM Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>