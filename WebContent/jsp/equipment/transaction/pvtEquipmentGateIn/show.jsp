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
		
			    <s:form action="PvtEquipmentGateInAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>		
			    <g:QuickLink linkAccessId="equipment.transaction.pvtEquipmentGateIn.add" text="Click here to add new Pvt. Equipment Gate In" task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Pvt. Equipment Gate In List:"
			detailLinkAccessID="equipment.transaction.pvtEquipmentGateIn.show.grid.hyperlink"
		    fieldNames="priv_equip_in_out_id,license_id,agentName,equipTypeDesc,equip_id_no,in_date_s,out_date_s"
		    columnNames="Gate In-Out Id,License Id,Agent Name,Equipment Type,Equipment No,Gate In,Gate Out "
		    columnLengths="10,10,20,10,15,10,10,10"
			hyperLinkdField="priv_equip_in_out_id" primaryKeys="priv_equip_in_out_id,out_date"
			actionName="PvtEquipmentGateInAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PvtEquipmentGateInAction.action"
			rootSearchActionTask="filteredShow"				
			
		 />
		 
		 <!-- 
		    deleteLinkAccessID="equipment.transaction.pvtEquipmentGateIn.delete"
			deleteLink="PvtEquipmentGateInAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Pvt. Equipment Gate In"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		  -->
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
