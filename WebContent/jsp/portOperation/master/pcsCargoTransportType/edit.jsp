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
	<s:form action="PCSCargoTransportTypeAction" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<table>
			<tr>
				<td width="250"><g:Fieldlabel text="PCS Cargo Transportation Type" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cargo_trans_type_id" /> 
					<s:textfield name="bean.cargo_trans_type_id" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
				
				<td width="250"><g:Fieldlabel text="PCS Cargo Transportation Type Description" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cargo_trans_type_desc" /> 
					<s:textfield name="bean.cargo_trans_type_desc" size="20" maxlength="50"/> 
				</td>
			</tr>
			
			<tr>
				<td width="250"><g:Fieldlabel text="Existing Code" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.man_code" /> 
					<s:textfield name="bean.man_code" size="20" maxlength="10"/> 
				</td>
				
				<td width="250"><g:Fieldlabel text="Priority Sequence" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.cmb_srl_no" /> 
					<s:textfield name="bean.cmb_srl_no" size="20" maxlength="50"/> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Active" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
				</td>
				<td>&nbsp;</td>
				<td>&nbsp;</td>
			</tr>
			
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="portOperation.master.PCScargoTransportType.edit.save" buttonLabel="Save"/>
				</td>
			</tr>
		</table>
		<table width="100%" >
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS Cargo Transportation Type Show"
							 linkAccessId="portOperation.master.PCScargoTransportType.show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

</body>
</html>