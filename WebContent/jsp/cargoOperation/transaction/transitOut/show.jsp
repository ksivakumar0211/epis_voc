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
			
				    <s:form action="TransitOutAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.transitOut.add" text="Click here to add new Transit Out" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Transit Out:"
				detailLinkAccessID="cargoOperation.transaction.transitOut.show.grid.hyperlink"
		        fieldNames="transit_move_id,entry_datetime,locationName1,toLocationName1,ia_ea_no,cargoCdDesc,qty,vehicle_no"
				columnNames="Transit Movement ID,Entry/Exit Date,From Location,To Location,IA/EA No.,Cargo,Quantity,Vehicle No."
				columnLengths="10,10,15,15,10,15,10,10"
				hyperLinkdField="transit_move_id" primaryKeys="transit_move_id"
				actionName="TransitOutAction.action" task="edit" 
				tableHeightInPx="200" 		
				rootSearchActionName="TransitOutAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="cargoOperation.transaction.transitOut.delete"
				deleteLink="TransitOutAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?" />
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
