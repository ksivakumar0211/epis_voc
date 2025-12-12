+++<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
	<s:form action="VesselMappingAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="bean.terminal_operator" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="300"><g:Fieldlabel text="Terminal Operator" isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.terminal_operator" /> 
						<s:select name="bean.terminal_operator" label="to"
								list="terminalOperatorDesc" listKey="key" listValue="value" disabled="true"
								
						/>
				</td>
				
				<td width="300"><g:Fieldlabel text="Terminal Operator Voyage No." isRequired="true" /></td>
				<td width="300">
					<s:fielderror fieldName="bean.to_voyage_no" /> 
					<s:textfield name="bean.to_voyage_no" size="5" maxlength="3" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="Terminal Operator Vessel Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.to_voyage_name" /> 
					<s:textfield name="bean.to_voyage_name" size="30" maxlength="100" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="POS Voyage No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.pos_voyage_no" /> 
					<s:textfield name="bean.pos_voyage_no" size="25" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/> 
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
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.vesselMapping.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Mapping Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>