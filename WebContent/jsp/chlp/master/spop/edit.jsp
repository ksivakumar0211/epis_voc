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
	<s:form action="CHLPSpecialOperationAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>
		    <!-- PK Filed (Hidden) - Start -->
		    <s:hidden name="bean.special_op_id" />
		    <!-- PK Filed (Hidden) - End -->
					
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Special Operation" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.special_op_desc" /> 
					<s:textfield name="bean.special_op_desc" size="30" maxlength="50"/> 
				</td>	
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Reliever Type" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.reliever" /> 
					<s:textfield name="bean.reliever" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox" /> 
					<g:Lookup 
							   lookupID="lookup_reliever"
							   fieldNames="value"
							   columnNames="Reliever"
							   textFieldNames="bean.reliever"
							   actionName="CHLPSpecialOperationAction.action" task="lookupReliever"
							   lookupTitle="Reliever Type"
							   height="200"
							   width="230"
					/>									
				</td>					
			</tr>
			<!-- R2 End -->			
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.act_deact_flag" label="Active"
						list="actDeactFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
		     <tr>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>
 		        <td>&nbsp;&nbsp;</td>		     
				<td>
					<g:SubmitButton buttonId="chlp.master.spop.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			<!-- R4 Start -->
			
			
		</table>
		<br>
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Special Operation Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>