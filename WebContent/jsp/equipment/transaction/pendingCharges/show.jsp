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
		
			    <s:form action="PvtEquipmentGateOutAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>	
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Pvt. Equipment Gate In List:"
			detailLinkAccessID="equipment.transaction.pendingCharges.show.grid.hyperlink"
		    fieldNames="license_id,agentName,equipTypeDesc,equip_id_no,license_valid_to_s,in_date_s,out_date_s"
		    columnNames="License Id,Agent Name,Equipment Type,Equipment No,Valid Up To,Gate In,Gate Out "
		    columnLengths="10,20,20,15,10,10,10"
			hyperLinkdField="license_id" 
			primaryKeys="license_id"
			actionName="PvtEquipmentGateOutAction.action" task="extraAssCharge"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PvtEquipmentGateOutAction.action"
			rootSearchActionTask="filteredShowLicenseExpiry"				
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
