<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="RentalOccupancyAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.rentalOccupancy.add" 
			    text="Click here to Add new Rental Occupancy" 
				task="add" />		 
		    </td>
	    </tr>
    </table>
      
	<g:Grid tableLabel="Rental Occupancy :"
			detailLinkAccessID="cargoOperation.transaction.rentalOccupancy.show.grid.hyperlink"
	        fieldNames="allotment_no,total_area"
			columnNames="Allotment Number,Total Area"
			columnLengths="15,20,10"			
			hyperLinkdField="allotment_no" 
			primaryKeys="occupancy_id"			
			actionName="RentalOccupancyAction.action" task="edit" 
			tableHeightInPx="280"			
			
											
			rootSearchActionName="RentalOccupancyAction.action"
			rootSearchActionTask="filteredShow"	
						
			

		/>
			
<!-- 			deleteLinkAccessID="cargoOperation.transaction.rentalOccupancy.delete" -->
<!-- 			deleteLink="RentalOccupancyAction.action" -->
<!-- 			deleteLinkTask="delete" -->
<!-- 			deleteLinkToolTip="Click to Delete this Rental Occupancy" -->
<!-- 			deleteLinkConfirmationMsg="Sure To Delete this Rental Occupancy Parmanently?" -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>