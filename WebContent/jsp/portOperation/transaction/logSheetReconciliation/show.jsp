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
		
			    <s:form action="LogSheetReconciliationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.logSheetReconciliation.add" text="Click here to add new Log Sheet Reconciliation" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Log Sheet Reconciliation:"
	        fieldNames="reconcile_number,reconcile_date_s,ia_ea_no,ia_ea_date_s,item_no,iaea_cargo_cd_desc,iaea_quantity,iaea_uom_desc,log_sheet_no,logsheet_date_s,cargo_srl_no,cargo_description,quantity,uom_desc"
			columnNames="Reconcile No,Reconcile Date,Import/Export Application No,Import/Export Application Date,Item No,Cargo,Import/Export Application Quantity,Import/Export Application UOM,Log Sheet No,Log Sheet Date,Cargo Srl No,Cargo Description,Quantity,UOM"
			columnLengths="7,8,8,8,5,6,9,8,7,7,4,6,5,5"
			hyperLinkdField="" primaryKeys="reconcile_number"
			actionName="LogSheetReconciliationAction.action" task="edit" 
			tableHeightInPx="200"
			
			rootSearchActionName="LogSheetReconciliationAction.action"
			rootSearchActionTask="filteredShow"		
			
			deleteLinkAccessID="portOperation.transaction.logSheetReconciliation.show.delete"
			deleteLink="LogSheetReconciliationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Log Sheet Reconciliation"
			deleteLinkConfirmationMsg="Are you sure to delete?"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
