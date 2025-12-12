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
	
	<s:form action="HandlingChargesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		<s:hidden name="bean.handling_id" />
		<s:hidden name="bean.gl_value" />	
		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Container size (in foot)" isRequired="true" /></td>
				<td width="350">
						
						<s:textfield name="bean.ct_length_in_foot" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Loaded" isRequired="true" /></td>
				<td width="350">
						
						<s:textfield name="bean.loading_status" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
						
				</td>
				
			</tr>
			
			
			<tr>
				<td><g:Fieldlabel text="Rate" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate" /> 
					<s:textfield name="bean.rate" size="10" maxlength="10"/> 
				</td>
				<td><g:Fieldlabel text="Currency" isRequired="true" /></td>
				<td width="350">
						
						<s:textfield name="bean.currency" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Origin (Vessel Type)" isRequired="true" /></td>
				<td width="350">
						
						<s:textfield name="bean.origin" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Operations" isRequired="true" /></td>
				<td width="350">
					
						<s:textfield name="bean.operations" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
				
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.handlingCharges.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Handling Charges With Equipment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>