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
		
			    <s:form action="SelectionOfCargoForBillingAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.selectionOfCargoForBilling.add" text="Click here to add new Selection Of Cargo For Billing" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Selection Of Cargo For Billing:"
			detailLinkAccessID="portOperation.transaction.selectionOfCargoForBilling.show.grid.hyperlink"
	        fieldNames="i_e_t_flag,logsheet_id,logsheet_srlno,dock_challanno,store_order_id,cargo_code,foreign_costal,fob_cif_value,weight_qty,uom,wharfage_demurrage_charge,from_date,to_date"
			columnNames="Import/ Export/ Transhipment,Log Sheet ID,Log Sheet Srl No,Dock Challan No,Store Order ID,Cargo,Foreign/ Coastal,FOB/ CIF Value,Weight Qty,UOM,Wharfage/ Demurrage Charge,From Date,To Date"
			columnLengths="9,7,7,7,7,7,7,7,7,7,7,7,7"
			hyperLinkdField="i_e_t_flag" primaryKeys="assess_doc_no"
			actionName="SelectionOfCargoForBillingAction.action" task="edit" 
			tableHeightInPx="200" 		
			
			deleteLinkAccessID="portOperation.transaction.selectionOfCargoForBilling.show.delete"
			deleteLink="SelectionOfCargoForBillingAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Gate In"
			deleteLinkConfirmationMsg="Are you sure to delete?"
						
			rootSearchActionName="SelectionOfCargoForBillingAction.action"
			rootSearchActionTask="filteredShow"
	/>
	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
