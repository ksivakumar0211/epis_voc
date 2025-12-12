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
			
				    <s:form action="PlacementForLoadEmptyLoadingAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.placementForLoadEmptyLoading.add" text="Click here to add new Placement for Load-Empty-Load and Release" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    <!-- Commented by Priyanka Starts: -->
		<!--g:Grid tableLabel="Placement For Load Empty Loading:"
				detailLinkAccessID="railwayOperation.transaction.placementForLoadEmptyLoading.show.grid.hyperlink"
		        fieldNames="rake_no,side_cd,line_cd,total_cargo_qty,uom_cd"
				columnNames="Rake No,Side,Line Code,Total Cargo Quantity,UOM"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="rake_no" primaryKeys="rake_no"
				actionName="PlacementForLoadEmptyLoadingAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="PlacementForLoadEmptyLoadingAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="railwayOperation.transaction.placementForLoadEmptyLoading.delete"
			deleteLink="PlacementForLoadEmptyLoadingAction"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
		/-->
		<!-- Commented by Priyanka Ends: -->
		<!-- Priyanka Starts:Modifications -->
		<g:Grid tableLabel="Placement For Load-Empty-Load and Release:"
				detailLinkAccessID="railwayOperation.transaction.placementForLoadEmptyLoading.show.grid.hyperlink"
		        fieldNames="rake_no,sideDesc,lineDesc,uomDesc,total_cargo_qty"
				columnNames="Rake No,Side,Line,UOM,Total Cargo Quantity"
				columnLengths="10,10,10,10,10"
				hyperLinkdField="rake_no" primaryKeys="rake_no"
				actionName="PlacementForLoadEmptyLoadingAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				rootSearchActionName="PlacementForLoadEmptyLoadingAction.action"
				rootSearchActionTask="filteredShow"	
				
				deleteLinkAccessID="railwayOperation.transaction.placementForLoadEmptyLoading.delete"
			deleteLink="PlacementForLoadEmptyLoadingAction"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
		/>
		<!-- Priyanka Ends:Modifications -->
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
