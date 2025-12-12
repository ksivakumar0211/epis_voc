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
		
			    <s:form action="ShiftWiseGateOperationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.selectionOfCargoForBilling.add" text="Click here to Add new Shift Wise Gate Operation" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Shift Wise Gate Operation:"
			detailLinkAccessID="portOperation.transaction.shiftWiseGateOperation.show.grid.hyperlink"
	        fieldNames="gate_operation_date_s,gate_id_name,gate_supervisor,gate_sentry,shift_name,closureFlagDesc"
			columnNames="Gate Operation Date,Gate Name,Gate Supervisor,Gate Sentry,Shift,Closure"
			columnLengths="15,15,15,15,15,15"
			hyperLinkdField="gate_operation_date_s" primaryKeys="gate_operation_id"
			actionName="ShiftWiseGateOperationAction.action" task="edit" 
			tableHeightInPx="200" 		
			
			deleteLinkAccessID="portOperation.transaction.shiftWiseGateOperation.show.delete"
			deleteLink="ShiftWiseGateOperationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Shift Wise Gate Operation"
			deleteLinkConfirmationMsg="Are you sure to delete?"
						
			rootSearchActionName="ShiftWiseGateOperationAction.action"
			rootSearchActionTask="filteredShow"
	/>
	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
