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
	<s:form action="SicalLineAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Terminal Line Code" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.sical_line_code" /> 
					<s:textfield name="bean.sical_line_code" size="5" maxlength="3"/> 
				</td>
				<td><g:Fieldlabel text="Terminal Line Name" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.sical_line_name" /> 
					<s:textfield name="bean.sical_line_name" size="30" maxlength="100"/> 
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
				<td width="300">
				<s:fielderror fieldName="bean.agentNm" />
					<s:textfield name="bean.agentNm" size="30" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" /> 
						<s:hidden name="bean.party_cd" /> 
						<g:Lookup
						lookupID="lookUpAgent"
						fieldNames="agent_nm,party_cd" 
						columnNames="Agent"
						textFieldNames="bean.agentNm,bean.party_cd"
						actionName="SicalLineAction.action"
						task="lookupAgent" 
						lookupTitle="Agent" 
						height="200"
						width="270" />
				</td>
			</tr>
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.master.sicalLine.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Sical Line Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
			<g:Grid tableLabel="Sical Line added by this user after his/her last login"
			fieldNames="sical_line_code,sical_line_name,agentNm"
			columnNames="Sical Line No,Sical Line Name,Agent"
			columnLengths="10,20,10"
			hyperLinkdField="sical_line_code"
			primaryKeys="sical_line_code"
			actionName="SicalLineAction.action" task="edit" 
			tableHeightInPx="300" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>