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
		
			    <s:form action="GateInAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.gateIn.add" text="Click here to add new Gate In" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Gate In:"
			detailLinkAccessID="portOperation.transaction.gateIn.show.grid.hyperlink"
	        fieldNames="gate_id,gate_in_person,purpose_of_visit,gate_in_time_s,status_flag"
			columnNames="Gate ID,Person Name,Purpose Of Visit,Gate In Time,Status"
			columnLengths="20,20,20,20,10"
			hyperLinkdField="gate_id" primaryKeys="gate_in_document_no"
			actionName="GateInAction.action" task="edit" 
			tableHeightInPx="290" 		
			
			deleteLinkAccessID="portOperation.transaction.gateIn.show.delete"
			deleteLink="GateInAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate In"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			deleteLinkConditionColumnName="status_flag"
			deleteLinkConditionColumnValue="Submit"
			
			rootSearchActionName="GateInAction.action"
			rootSearchActionTask="filteredShow"				
			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
