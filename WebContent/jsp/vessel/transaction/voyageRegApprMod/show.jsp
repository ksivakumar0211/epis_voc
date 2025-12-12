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
		
			    <s:form action="VoyageRegApprAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />		
				</s:form>
		
			<!--<g:QuickLink linkAccessId="vessel.transaction.voyagregappr.add" text="Click here to add new Voyage Registration Approval" 
				     task="add" />		--> 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Voyage Registration Approval:"
		detailLinkAccessID="vessel.transaction.voyagregappr.show.grid.hyperlink"
	  	fieldNames="vessel_number,allotedDt_s,vessel_name,vessel_type_name,imo_number,calinv_vcn,agentName,expected_arrival_date_s,expected_departure_date_s,approvalStatus" 
		columnNames="Vessel Number,Alloted Date,Vessel  Name,Type of Vessel,IMO Number,VCN,Agent Name,ETA,ETD,Status"
		columnLengths="10,10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="VoyageRegApprAction.action" task="modEdit" 
		tableHeightInPx="300" 			
		conditionalFormatting="approvalStatus:SEE,Approve,,Green@SEE,Submit,,Red"
			rootSearchActionName="VoyageRegApprAction.action"
					rootSearchActionTask="filteredShowMod"	
		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
