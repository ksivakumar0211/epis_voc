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
			
				    <s:form action="UnclaimedCargoAuctionDetailsAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.unclaimedCargoAuctionDetails.add" text="Click here to add new Unclaimed Cargo Auction Details" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Unclaimed Cargo Auction Details:"
				detailLinkAccessID="cargoOperation.transaction.unclaimedCargoAuctionDetails.show.grid.hyperlink"
		        fieldNames="unclaim_no,allotment_no,cargoDesc,auction_date_s"
				columnNames="Unclaim No,Allotment No,Cargo,Auction Date"
				columnLengths="20,20,40,20"
				hyperLinkdField="unclaim_no" primaryKeys="unclaim_no"
				actionName="UnclaimedCargoAuctionDetailsAction.action" task="edit" 
				tableHeightInPx="200" 		
				rootSearchActionName="UnclaimedCargoAuctionDetailsAction.action"
				rootSearchActionTask="filteredShow"	/>
				
				<!--  deleteLinkAccessID="portOperation.transaction.cargoMovement.delete"
				deleteLink="CargoMovementAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Record"
				deleteLinkConfirmationMsg="Are you sure to delete?" />-->
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
