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
			
				    <s:form action="CargoMovementAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="portOperation.transaction.cargoMovement.add" text="Click here to add new Cargo Movement" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Cargo Movement:"
				detailLinkAccessID="portOperation.transaction.cargoMovement.show.grid.hyperlink"
		        fieldNames="chit_no,entry_datetime,locationName,toLocationName,ia_ea_no,cargoCdDesc,qty,vehicle_no"
				columnNames="Chit No.,Movement Date,From Location,To Location,IA/EA No.,Cargo,Quantity,Vehicle No."
				columnLengths="10,10,20,20,15,10,6,15"
				hyperLinkdField="chit_no" primaryKeys="cargo_move_id"
				actionName="CargoMovementAction.action" task="edit" 
				tableHeightInPx="200" 		
				rootSearchActionName="CargoMovementAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="portOperation.transaction.cargoMovement.delete"
				deleteLink="CargoMovementAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?" />
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
