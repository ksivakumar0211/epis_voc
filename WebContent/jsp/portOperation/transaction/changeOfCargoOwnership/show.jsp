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
		
			    <s:form action="ChangeOfCargoOwnershipAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.changeOfCargoOwnership.add" text="Click here to add new Change Of Cargo Ownership" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Change Of Cargo Ownership:"
		detailLinkAccessID="portOperation.transaction.ChangeOfCargoOwnership.show.grid.hyperlink"
	    fieldNames="ia_ea_no,item_no,purpose_desc,change_date_s,fromAgent,toAgent"
		columnNames="IA/EA Number,Item Number,Purpose,Change Date,From Agent,To Agent"
		columnLengths="10,10,10,10,10,10,10"
		hyperLinkdField="ia_ea_no" 
		primaryKeys="ownership_change_id"
		tableHeightInPx="300"
		actionName="ChangeOfCargoOwnershipAction.action" task="edit"
		
		rootSearchActionName="ChangeOfCargoOwnershipAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.changeOfCargoOwnership.delete"
		deleteLink="ChangeOfCargoOwnershipAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
