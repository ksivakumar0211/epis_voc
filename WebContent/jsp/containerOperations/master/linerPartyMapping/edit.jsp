<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<s:form action="LinerPartyMappingAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>
		<tr>
		<s:fielderror name="bean.sical_line_code"></s:fielderror>
		<td><g:Fieldlabel text="Old Line Code" isRequired="true" /></td>
		<td><s:textfield name="bean.sical_line_code" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/></td>
		<td width="10"></td>
		<s:fielderror name="bean.party_cd"></s:fielderror>
		<td><g:Fieldlabel text="Old Paying Party Code"/></td>
		<td><s:textfield name="bean.party_cd" size="20" maxlength="20"/></td>
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="New Line Code" isRequired="true" /></td>
		<td><s:textfield name="bean.sap_line_cd" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			<g:Lookup lookupID="lookUpLine"
			fieldNames="party_cd,agent_nm" 
			columnNames="Line Code,Line Name"
			textFieldNames="bean.sap_line_cd,bean.sap_line_name"
			actionName="LinerPartyMappingAction.action"
			task="lookUpLine" 
			lookupTitle="Line" 
			height="300"
			width="500" 
			/>
		</td>
		<td width="10"></td>
		<td><g:Fieldlabel text="New Paying Party Code" isRequired="true" /></td>
		<td><s:textfield name="bean.sap_paying_party_cd" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			<g:Lookup lookupID="lookUpParty"
			fieldNames="party_cd,agent_nm" 
			columnNames="Paying Party Code,Paying Party Name"
			textFieldNames="bean.sap_paying_party_cd,bean.sap_paying_party_name"
			actionName="LinerPartyMappingAction.action"
			task="lookUpParty" 
			lookupTitle="Paying Party" 
			height="300"
			width="500" 
			/>
		
		</tr>
		
		<tr>
		<td><g:Fieldlabel text="New Line Name" isRequired="true" /></td>
		<td><s:textfield name="bean.sap_line_name" size="35" maxlength="20"/></td>
		<td width="10"></td>
		<td><g:Fieldlabel text="New Paying Party Name" isRequired="true" /></td>
		<td><s:textfield name="bean.sap_paying_party_name" size="35" maxlength="20"/></td>
		</tr>
		</table>
		</BR>
		<table width="100%">
		<tr>
			<td  width="100%" align="center">
			<%-- <g:SubmitButton classStyle="button_example"	buttonId="containerOperations.master.linerPartyMapping.add.save" buttonLabel="Save" tabindex="11"/> --%>
			<!-- Access key modified on 16.09.2013,according to the Access allocation (nirmalendu da)-->
			<g:SubmitButton classStyle="button_example"	buttonId="containerOperations.master.linerPartyMapping.edit.save" buttonLabel="Save" tabindex="11"/>
			</td>
		</tr>
		<tr>
			<td align="right"><g:QuickLink text="Back to Line Party Mapping Show"
					task="show" /></td>
		</tr>
		</table>
	
	
</s:form>
<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>