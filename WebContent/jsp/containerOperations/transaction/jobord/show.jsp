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
		
			    <s:form action="JobordAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.jobord.add" text="Click here to add new Job order" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Job Order:"
			detailLinkAccessID="containerOperations.transaction.jobord.show.grid.hyperlink"
	        fieldNames="vcn,port_code,terminal_op_code,cfs_code,statusFlagDesc"
			columnNames="VCN Number,Port Code ,Terminal Operator Code,CFS Code  ,Status"
			columnLengths="10,10,22,10,10"
			hyperLinkdField="vcn" primaryKeys="jobord_document_number,jobord_amendment_number"
			actionName="JobordAction.action" task="edit" 
			tableHeightInPx="290" 		
			
			deleteLinkAccessID="containerOperations.transaction.jobord.show.delete"
			deleteLink="JobordAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Job Order"
			deleteLinkConfirmationMsg="Sure To Delete?"
			deleteLinkConditionColumnName="statusFlagDesc"
			deleteLinkConditionColumnValue="Submit"
			
			rootSearchActionName="JobordAction.action"
			rootSearchActionTask="filteredShow"				
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
