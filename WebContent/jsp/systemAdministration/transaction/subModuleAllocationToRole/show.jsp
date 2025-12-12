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
		
			    <s:form action="SubModuleAllocationToRoleAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="systemAdministration.transaction.subModuleAllocation.add" text="Click here to allocate new Sub Module To Role" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Sub Module Allocation To Role:"
	        fieldNames="roleDesc,moduleDesc,subModuleDesc"
			columnNames="Role,Module,Sub Module"
			columnLengths="20,20,20"
			hyperLinkdField="" primaryKeys="role_id,module_id,parentpageid"
			actionName="SubModuleAllocationToRoleAction.action"	task="" 
			tableHeightInPx="310"
			
			deleteLinkAccessID="systemAdministration.transaction.subModuleAllocation.show.delete"
			deleteLink="SubModuleAllocationToRoleAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to De-allocate this Sub Module from this User"
			deleteLinkConfirmationMsg="Sure To De-allocate?"
			
			rootSearchActionName="SubModuleAllocationToRoleAction.action"
			rootSearchActionTask="filteredShow" 
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
