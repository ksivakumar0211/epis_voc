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
<jsp:include page="/jsp/common/header.jsp"></jsp:include>

<s:form action="AgentEDIActUnlockCHDAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />	
	
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;">
	 <table width="100%">
	 <s:hidden name="bean.agent_bank_code"></s:hidden>
	    <tr>
	        <td ><g:Fieldlabel text="Party Code"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.party_cd" /> 
	            <s:textfield name="bean.party_cd" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
		    
		    <td ><g:Fieldlabel text="Agent Name"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.agent_nm" /> 
	            <s:textfield name="bean.agent_nm" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
	    </tr>
	    
	    <tr>
	    
	        <td ><g:Fieldlabel text="Bank Name"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.bank_name" /> 
	            <s:textfield name="bean.bank_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
		    
		    <td ><g:Fieldlabel text="Branch Name"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.branch_name" /> 
	            <s:textfield name="bean.branch_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
	    </tr>
	    
	     <tr>
	    
	        <td ><g:Fieldlabel text="Account Num"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.account_number" /> 
	            <s:textfield name="bean.account_number" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
		    
		    <td ><g:Fieldlabel text="Agent Category"/></td>
	       	<td>
	            <s:fielderror fieldName="bean.agent_category" /> 
	            <s:textfield name="bean.agent_category" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		    </td>
	    </tr>
	    
	   <tr>
			<td><g:Fieldlabel text="Account Lock" /></td>
			<td>
				<s:fielderror fieldName="bean.account_lock" /> 
				<s:select name="bean.account_lock" label="Active"
				list="accountLockDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
		</tr>
	  </table>
	  
<table>
<tr>
	<td colspan="4" align="right">
	<g:SubmitButton buttonId="chlp.transaction.agentEDIActUnlockCHD.edit.save" buttonLabel="Save"/>
	</td>
</tr>
</table>
	</div>
</s:form>

<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Agent EDI Account Unlock CHD Show" 
			                 task="show" />	          
			</td>
		</tr>
</table>

<jsp:include page="/jsp/common/footer.jsp"></jsp:include>

</body>
</html>