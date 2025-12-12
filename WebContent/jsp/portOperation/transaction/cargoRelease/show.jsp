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
		
			    <s:form action="CargoReleaseAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.cargoRelease.add" text="Click here to add new Cargo Release" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Cargo Release"
		detailLinkAccessID="portOperation.transaction.cargoRelease.show.grid.hyperlink"
	    fieldNames="release_id,release_date,store_order_id,ia_ea_no,ia_ea_date,item_no,cargo,quantity,uom_desc"
		columnNames="Release Id,Release Date,Store Order Id,IA/EA No,IA/EA Date,Item No,Cargo,Quantity,UOM"
		columnLengths="10,15,10,10,10,10,10,10,10"
		hyperLinkdField="release_id" 
		primaryKeys="release_id"
		tableHeightInPx="300"
		actionName="CargoReleaseAction.action" task="edit"
		
		rootSearchActionName="CargoReleaseAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.cargoRelease.delete"
		deleteLink="CargoReleaseAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
