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
		
			    <s:form action="SubModuleAllocationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="systemAdministration.transaction.subModuleAllocation.add" text="Click here to add new Sub Module Allocation" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="User Sub Module Allocation:"
	        fieldNames="loginId,userName,moduleDesc,subModuleDesc"
			columnNames="Login ID,User Name,Module,Sub Module"
			columnLengths="20,20,20,20"
			hyperLinkdField="" primaryKeys="user_id,module_id,parentpageid"
			actionName="SubModuleAllocationAction.action"	task="" 
			tableHeightInPx="310"
			
			deleteLinkAccessID="systemAdministration.transaction.subModuleAllocation.show.delete"
			deleteLink="SubModuleAllocationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to De-allocate this Sub Module from this User"
			deleteLinkConfirmationMsg="Sure To De-allocate?"
			
			rootSearchActionName="SubModuleAllocationAction.action"
			rootSearchActionTask="filteredShow" 
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
