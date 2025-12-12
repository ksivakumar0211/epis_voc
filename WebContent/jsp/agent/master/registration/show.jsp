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
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="AgentRegistrationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="agent.master.registration.add" text="Click here to Add new Agent" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Agent:"
			detailLinkAccessID="agent.master.registration.show.grid.hyperlink"
	        fieldNames="agent_nm,place,city,tel_no1,mail_id,statusFlagDesc"
			columnNames="Agent Name,Address,City,Phone,Email ID,Active"
			columnLengths="30,30,15,15,15,7"
			hyperLinkdField="agent_nm" primaryKeys="party_cd"
			actionName="AgentRegistrationAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="AgentRegistrationAction.action"
			rootSearchActionTask="filteredShow"		
			
			conditionalFormatting="del_flag:SEE,Yes,,Green@SEE,No,,Red"
			
			
			
			
			
	/>
	<%-- <g:Grid tableLabel="Agent:"
			detailLinkAccessID="agent.master.registration.show.grid.hyperlink"
	        fieldNames="agent_nm,place,city,tel_no1,mail_id,del_flag"
			columnNames="Agent Name,Address,City,Phone,Email ID,Deleted"
			columnLengths="30,30,15,15,15,7"
			hyperLinkdField="agent_nm" primaryKeys="party_cd"
			actionName="AgentRegistrationAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="del_flag:SEE,Yes,,Green@SEE,No,,Red"
			
			
			deleteLinkAccessID="portOperation.master.exemption.show.delete"
			deleteLink="AgentRegistrationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this DL Application"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
			
			
	/> --%>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
