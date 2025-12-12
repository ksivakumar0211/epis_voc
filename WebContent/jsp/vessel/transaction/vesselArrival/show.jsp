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
		
			    <s:form action="VesselArrivalAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="vessel.transaction.vesselArrival.add" 
			    			 text="Click here to add new Vessel Arrival" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Vessel Arrival:"
					detailLinkAccessID="vessel.transaction.vesselArrival.show.grid.hyperlink"
			        fieldNames="vessel_no,vessel_name,anchorage_dt_s,lattitude,longitude,bearing_from_lthouse,vessel_speed"
					columnNames="Vessel No,Vessel Name,Anchorage Date,Latitude,Longitude,Distance From Lighthouse,Vessel Speed"
					columnLengths="15,15,15,10,10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="vessel_no"
					actionName="VesselArrivalAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
				
					
					rootSearchActionName="VesselArrivalAction.action"
					rootSearchActionTask="filteredShow"
					
					/>
					
<%-- 					deleteLinkAccessID="vessel.transaction.vesselArrival.delete" --%>
<%-- 					deleteLink="VesselArrivalAction.action" --%>
<%-- 					deleteLinkTask="delete" --%>
<%-- 					deleteLinkToolTip="Click to delete this Record" --%>
<%-- 					deleteLinkConfirmationMsg="Are you sure to delete?" --%>
					
					
			

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>