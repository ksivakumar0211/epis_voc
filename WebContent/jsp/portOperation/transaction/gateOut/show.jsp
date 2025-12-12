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
		
			    <s:form action="GateOutAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.gateOut.add" text="Click here to add new Gate Out" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Gate Out:"
			detailLinkAccessID="portOperation.transaction.gateOut.show.grid.hyperlink"
	        fieldNames="gate_id,gate_out_person,purpose_of_visit,gate_out_time_s,operation,status_flag"
			columnNames="Gate ID,Person Name,Purpose Of Visit,Gate Out Time,Operation Code,Status"
			columnLengths="20,20,15,25,17,3"
			hyperLinkdField="gate_id" primaryKeys="gate_out_document_no"
			actionName="GateOutAction.action" task="edit" 
			tableHeightInPx="290" 		
			
			deleteLinkAccessID="portOperation.transaction.gateOut.show.delete"
			deleteLink="GateOutAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate Out"
			deleteLinkConfirmationMsg="Sure To Delete?"
			deleteLinkConditionColumnName="status_flag"
			deleteLinkConditionColumnValue="Submit"
			
			rootSearchActionName="GateOutAction.action"
			rootSearchActionTask="filteredShow"				
			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
