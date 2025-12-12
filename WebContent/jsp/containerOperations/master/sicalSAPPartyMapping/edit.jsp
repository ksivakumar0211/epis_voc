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
<s:form action="SicalSAPPartyMappingAction" enctype="multipart/form-data" method="POST">
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>
		<tr>
		<s:fielderror name="bean.sical_party_cd"></s:fielderror>
		<td><g:Fieldlabel text="Sical Party Code" isRequired="true" /></td>
		<td><s:textfield name="bean.sical_party_cd" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/></td>
		<td width="10"></td>
		
		<s:fielderror name="bean.sical_party_name"></s:fielderror>
		<td><g:Fieldlabel text="Sical Party Name"/></td>
		<td><s:textfield name="bean.sical_party_name" size="20" maxlength="100"/></td>
		</tr>

		<tr>
		<s:fielderror name="bean.sical_sap_party_cd"></s:fielderror>
		<td><g:Fieldlabel text="SAP Party Code"/></td>
		<td><s:textfield name="bean.sical_sap_party_cd" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			<g:Lookup lookupID="lookUpParty"
			fieldNames="party_cd,agent_nm" 
			columnNames="Sical SAP Party Code,Sical SAP Party Name"
			textFieldNames="bean.sical_sap_party_cd,bean.sical_sap_party_name"
			actionName="SicalSAPPartyMappingAction.action"
			task="lookUpParty" 
			lookupTitle="Sical SAP Party Code" 
			height="300"
			width="500" 
			/>
		</td>
		<td width="10"></td>
		
		<s:fielderror name="bean.sical_sap_party_name"></s:fielderror>
		<td><g:Fieldlabel text="SAP Party Name"/></td>
		<td><s:textfield name="bean.sical_sap_party_name" size="30" readonly="true" cssClass="readOnlyTextBox"/>
		</tr>
		
		<tr>
		<s:fielderror name="bean.remarks"></s:fielderror>
		<td><g:Fieldlabel text="Remarks"/></td>
		<td><s:textfield name="bean.remarks" size="20" maxlength="100"/></td>
		</tr>
		
		</table>
		
		</BR>
		<table width="100%">
		<tr>
				<td  width="100%" align="center"><g:SubmitButton
					classStyle="button_example"	buttonId="containerOperations.master.SicalSAPPartyMapping.edit.save" buttonLabel="Save" tabindex="11"/>
				</td>
		</tr>
		<tr>
			<td align="right"><g:QuickLink text="Back to Sical SAP Party Mapping Show"
					task="show" /></td>
		</tr>
		</table>
	
	
</s:form>
<jsp:include page="/jsp/common/footer.jsp" />

</body>
</html>