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
		
			    <s:form action="VehicleTypeMasterAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink 
			    linkAccessId="portOperation.master.vehicleTypeMaster.add" 
			    text="Click here to Add new Vehicle Type Master" 
				task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Vehicle Type Master:"
			detailLinkAccessID="portOperation.master.vehicleTypeMaster.show.grid.hyperlink"
	        fieldNames="veh_type_id,veh_type,uom_cd,toll_amt,monthly_toll_amt,currencyCodeDesc,carrying_capacity,activeFlagDesc"
			columnNames="Vehicle Type Id,Vehicle Type,UOM CD,Toll Amount,Monthly Toll Amount,Currency CD,Carrying Capacity,Active"
			columnLengths="8,8,8,8,8,5,5,5"
			hyperLinkdField="veh_type_id" 
			primaryKeys="veh_type_id"
			actionName="VehicleTypeMasterAction.action" 
			task="edit" alternetText="No Vehicle Type Master Found"
			tableHeightInPx="300" 						
			searchPageResultName="show"			
			conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
