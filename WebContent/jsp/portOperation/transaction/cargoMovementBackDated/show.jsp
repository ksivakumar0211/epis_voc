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
			
				    <s:form action="CargoMovementBackDatedAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.cargoMovementBackDated.add" text="Click here to add new Cargo Movement Back Dated" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Cargo Movement Back Dated:"
				detailLinkAccessID="cargoOperation.transaction.cargoMovementBackDated.show.grid.hyperlink"
		        fieldNames="chit_no,entry_datetime,locationName,toLocationName,ia_ea_no,cargoCdDesc,qty,vehicle_no"
				columnNames="Chit No.,Movement Date,From Location,To Location,IA/EA No.,Cargo,Quatity,Vehicle No."
				columnLengths="10,10,20,20,15,10,6,15"
				hyperLinkdField="chit_no" primaryKeys="cargo_move_id"
				actionName="CargoMovementBackDatedAction.action" task="edit" 
				tableHeightInPx="200" 		
				rootSearchActionName="CargoMovementBackDatedAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="cargoOperation.transaction.cargoMovementBackDated.delete"
				deleteLink="CargoMovementBackDatedAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?" />
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
