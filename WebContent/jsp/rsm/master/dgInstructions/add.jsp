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
	
	<s:form action="DGInstructionsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />	
		<s:hidden name="bean.del_flag" value="N" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				
			
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				
				<td>
					<s:fielderror fieldName="bean.imdg_un_no" /> 
					<s:textfield name="bean.imdg_un_no" size="20" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />										
					<g:Lookup 
						  lookupID="imdg_un_no"
				          fieldNames="imdg_un_no"
						  columnNames="UN No"
					      textFieldNames="bean.imdg_un_no"
					      actionName="DGDescriptionAction.action" task="lookUpUnNo" 
						  lookupTitle="UN No"
					      height="250"
					      width="270"											     
					/>				
				</td>
				
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Instructions" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.instructions" /> 
					<s:textarea name="bean.instructions" rows="6" cols="50" onkeypress="return imposeTextAreaMaxLength(event, this, 256);" />
				</td>
			</tr>
			
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.master.dgInstructions.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to DG Instructions Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="DG Instructions added by this user after his/her last login:"
	    fieldNames="imdg_un_no,instructions"
		columnNames="UN No,Instructions"
		columnLengths="20,78"
		hyperLinkdField="imdg_un_no" primaryKeys="imdg_un_no"
		actionName="DGInstructionsAction.action" task="edit" 
		tableHeightInPx="200" 
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>