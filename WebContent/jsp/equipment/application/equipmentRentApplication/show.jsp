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
		
			    <s:form action="EquipmentRentApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>		
			    <g:QuickLink linkAccessId="equipment.application.equipmentRentApplication.add" text="Click here to add new Equipment Rent Application" task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Equipment Rent Application List:"
			detailLinkAccessID="equipment.application.equipmentRentApplication.show.grid.hyperlink"
		    fieldNames="equip_rent_appl_id,appl_date_s,applicant_name,stevedor_agent_name,equipTypeDesc,statusDesc"
		    columnNames="Application Id,Application Date,Applicant Name,Agent,Equipment Type,Status"
		    columnLengths="15,20,20,20,10,10"
			hyperLinkdField="equip_rent_appl_id" primaryKeys="equip_rent_appl_id,status"
			actionName="EquipmentRentApplicationAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="EquipmentRentApplicationAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="equipment.application.equipmentRentApplication.delete"
			deleteLink="EquipmentRentApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Equipment Rent Application"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
