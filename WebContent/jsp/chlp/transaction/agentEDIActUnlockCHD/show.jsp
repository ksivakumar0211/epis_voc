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

<table width="100%">
	<tr>
		<td align="right">
			<s:form action="AgentEDIActUnlockCHDAction">
			<s:hidden name="task" value="addSave"></s:hidden>
			<s:hidden name="pk" value=""></s:hidden>
			<s:hidden name="lpk" value=""></s:hidden>
			</s:form>
		</td>
	</tr>
</table>

<g:Grid tableLabel="Agent EDI Account Unlock CHD:"

		fieldNames="party_cd,agent_nm,bank_name,branch_name,account_number,agent_category,account_lock" 
		primaryKeys="agent_bank_code,party_cd" 
		columnNames="Party Code, Agent Name, Bank Name, Branch Name, Account Num, Agent Category, Account Lock" 
		hyperLinkdField="party_cd" 
		columnLengths="10,10,10,10,10,10,10,10" 
		task="edit" 
		actionName="AgentEDIActUnlockCHDAction.action"
		
		tableHeightInPx="300" 	
		
		rootSearchActionName="AgentEDIActUnlockCHDAction.action"
		rootSearchActionTask="filteredShow"
/>
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"></jsp:include>
</body>
</html>