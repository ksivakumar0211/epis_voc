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
		
			    <s:form action="RentalChargesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.master.rent.add" text="Click here to add new Rental Charge" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <!-- Access key modified on 16.09.2013,according to the Access allocation (nirmalendu da)-->
    <g:Grid tableLabel="Container Rental Charges:"
	    
		detailLinkAccessID="containerOperations.master.rent.hyperlink"
	    
	    fieldNames="rent_id,ct_length_in_foot,vesselTypeList,movementTypeList,securityTypeList,daySlabList,rate_per_day,currency,delFlagDesc"
		columnNames="Rent ID,Container size,Origin FC,Movement IT,Security Wall,Day Slab,Rate per day,Currency,Active"
		columnLengths="10,10,10,10,10,10,10,10,6"
		hyperLinkdField="rent_id" primaryKeys="rent_id"
		actionName="RentalChargesAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		searchPageResultName="show"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
