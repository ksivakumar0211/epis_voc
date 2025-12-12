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
		
			    <s:form action="TollChargeEntryScreenAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.tollChargeEntryScreen.add" text="Click here to add new Toll Charge Entry" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Toll Charge Entry:"
			detailLinkAccessID="portOperation.transaction.tollChargeEntryScreen.show.grid.hyperlink"
	        fieldNames="toll_received_from,toll_category,vehicle_no,vehicle_type,toll_date_s"
			columnNames="Toll Received From,Toll Category,Vehicle No,Vehicle Type,Toll Date"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="toll_received_from" primaryKeys="toll_document_number"
			actionName="TollChargeEntryScreenAction.action" task="edit" 
			tableHeightInPx="300" 	
			
								
			rootSearchActionName="TollChargeEntryScreenAction.action"
			rootSearchActionTask="filteredShow"	 
			
			extraHyperLinks="TollChargeEntryScreenAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.tollChargeEntryScreen.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="toll_document_number,K"
	/>
	
	
			
			<!-- deleteLinkAccessID="port Operation. transaction.tollChargeEntryScreen.show.delete"
			deleteLink="TollChargeEntryScreenAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Toll Charge Entry"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"
			deleteLinkConditionColumnName="status_flag"
        	deleteLinkConditionColumnValue="Submit" -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
