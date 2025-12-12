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
			
				    <s:form action="GateInBackDatedAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.gateInBackDated.add" text="Click here to add new Gate In-Cargo Back-Dated" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Gate In-Cargo Back-Dated:"
				detailLinkAccessID="cargoOperation.transaction.gateInBackDated.show.grid.hyperlink"
		        fieldNames="chit_no,entry_datetime,ia_ea_no,vehicle_no,cargoCdIaDesc,qty,number_of_bags,gateName,toLocationName"
				columnNames="Admission Chit No.,Admission Date,IA/EA No.,Vehicle No.,Cargo,Quantity,No. of Packages,Admitted Through,To Location"
				columnLengths="5,10,10,10,10,5,5,10,10"
				hyperLinkdField="chit_no" primaryKeys="gate_move_id"
				actionName="GateInBackDatedAction.action" task="edit" 
				tableHeightInPx="200" 		
				rootSearchActionName="GateInBackDatedAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="cargoOperation.transaction.gateInBackDated.delete"
				deleteLink="GateInBackDatedAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?" />
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
