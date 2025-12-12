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
		
			    <s:form action="ChangeETAAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.changeETA.add" text="Click here to add new Change ETA" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Change ETA:"
		detailLinkAccessID="vessel.transaction.changeETA.show.grid.hyperlink"
	  	fieldNames="vessel_number,vessel_name,calinv_vcn,vessel_type_name,imo_number,agentName,conv_date_s" 
		columnNames="Vessel Number,Vessel  Name,VCN,Type of Vessel,IMO Number,Agent,Conversion Date"
		columnLengths="10,10,10,10,10,10,15"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="ChangeETAAction.action" task="edit" 
		tableHeightInPx="300" 	
		conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
			
			
			rootSearchActionName="ChangeETAAction.action"
					rootSearchActionTask="filteredShow"	
		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
