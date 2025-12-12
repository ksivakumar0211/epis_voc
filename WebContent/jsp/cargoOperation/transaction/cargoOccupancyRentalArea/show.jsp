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
		
			    <s:form action="CargoOccupancyRentalAreaAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="cargoOperation.transaction.cargoOccupancyRentalArea.add" 
			    			 text="Click here to add new Cargo Occupancy Rental Area" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Cargo Occupancy Rental Area:"
			
	        fieldNames="operation_type,occupancy_date,store_order_id,area,area_uom,occupancy_activity"
			columnNames="Operation Type,Occupancy Date,Allotment Order No,Area,UOM,Activity"
			columnLengths="15,15,15,15,15,5"
			hyperLinkdField="operation_type" 
			primaryKeys="occupancy_id"
			actionName="CargoOccupancyRentalAreaAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="CargoOccupancyRentalAreaAction.action"
			rootSearchActionTask="filteredShow"
			
			extraHyperLinks="CargoOccupancyRentalAreaAction.action,billGenerate,Print Report,Do you want to Generate Bill?,portOperation.transaction.cargoOccupancy.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="occupancy_activity,no"
		
			deleteLinkAccessID="portOperation.transaction.cargoOccupancy.show.delete"
			deleteLink="CargoOccupancyRentalAreaAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>