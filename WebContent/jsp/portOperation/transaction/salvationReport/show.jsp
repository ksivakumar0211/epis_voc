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
		
			    <s:form action="SalvationReportAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.salvationReport.add" text="Click here to add new Salvation Report" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Salvation Report:"
			detailLinkAccessID="portOperation.transaction.salvationReport.show.grid.hyperlink"
	        fieldNames="ia_ea_no,item_no,salvation_date_s,salvage_qty,salvageUOMDesc,iaEaFlagDesc"
			columnNames="Import/Export Application No,Item No,Salvation Date,Salvage Quantity,Salvage UOM,Import/Export Flag"
			columnLengths="12,6,14,12,12,10"
			hyperLinkdField="ia_ea_no" primaryKeys="salvation_document_no,salvation_amend_no"
			actionName="SalvationReportAction.action" task="edit" 
			tableHeightInPx="265"
			
			rootSearchActionName="SalvationReportAction.action"
			rootSearchActionTask="filteredShow"			
			
			deleteLinkAccessID="portOperation.transaction.salvationReport.show.delete"
			deleteLink="SalvationReportAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate In"
			deleteLinkConfirmationMsg="Are you sure to delete?"
					
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
