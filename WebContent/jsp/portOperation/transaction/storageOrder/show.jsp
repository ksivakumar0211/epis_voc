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
		
			    <s:form action="StorageOrderAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.storageOrder.add" text="Click here to add new Storage Order" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Storage Order"
		detailLinkAccessID="portOperation.transaction.storageOrder.show.grid.hyperlink"
	    fieldNames="store_order_id,vcn,store_order_date,party_cd,ia_ea_no,item_no,order_type,cargo_desc,quantity,uom"
		columnNames="Store Order Id,VCN,Store Order Date,Agent,IA/EA No,Item No,Order Type,Cargo Description,Quantity,UOM"
		columnLengths="10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="store_order_id" 
		primaryKeys="store_order_id"
		tableHeightInPx="300"
		actionName="StorageOrderAction.action" task="edit"
		
		extraHyperLinks="StorageOrderAction.action,openReport,Print Report,Do you want to Print Report?,portOperation.transaction.storageOrder.show.grid.hyperlink,Click to Print Report"
		extraHyperLinksWidth="7"
		extraHyperLinksColumnConditions="store_order_id,K"	
		
		rootSearchActionName="StorageOrderAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.storageOrder.delete"
		deleteLink="StorageOrderAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
