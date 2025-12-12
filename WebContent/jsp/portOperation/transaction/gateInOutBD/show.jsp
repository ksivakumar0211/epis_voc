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
		
			    <s:form action="GateInOutBDAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.gateInOut.add" text="Click here to Add new Gate In/Out (Back Dated)" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Gate In/Out (Back Dated):"
			detailLinkAccessID="portOperation.transaction.gateInOut.show.grid.hyperlink"
	        fieldNames="gate_name,gate_inout_flag,gate_in_person,gate_in_contact_no,purpose_of_visit,gate_inout_time_s,status_flag"
			columnNames="Gate Name,Gate In/Out,Person Name,Person Contact No,Purpose Of Visit,Gate In/Out Time,Status"
			columnLengths="10,5,15,10,15,10,5"
			hyperLinkdField="gate_name" primaryKeys="gate_inout_document_no"
			actionName="GateInOutBDAction.action" task="edit" 
			tableHeightInPx="250"
			
			deleteLinkAccessID="portOperation.transaction.gateInOut.show.delete"
			deleteLink="GateInOutBDAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate"
			deleteLinkConfirmationMsg="Are you sure to Delete this Gate?"
			
			extraHyperLinks="GateInOutBDAction.action,openReport,Print Report,Do you want to Print Report?,portOperation.transaction.gateInOut.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,K"	
			
			rootSearchActionName="GateInOutBDAction.action"
			rootSearchActionTask="filteredShow"
			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			highlightedColumnName="gate_inout_flag"
			highlightedColumnValue="Out"
	/>
	
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
