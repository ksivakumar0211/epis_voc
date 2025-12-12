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
		
			    <s:form action="SafetyEquipmentsAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
	  <g:QuickLink linkAccessId="rsm.master.dgInstructions.add" text="Click here to add new Safety Equipments Availability" 
				     task="add" />	
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Safety Equipments Availability"
	    fieldNames="vcn,imdg_un_no,equipment_name,equipments_required,from_date_s,to_date_s,available"
		columnNames="VCN,UN No,Equipment Type,No of Equipment,From Date,To Date,Available"
		columnLengths="13,13,13,13,13,13,13"
		hyperLinkdField="vcn" 
		primaryKeys="vcn,imdg_un_no,equipment_type_cd"
		actionName="SafetyEquipmentsAction.action" 
		task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="SafetyEquipmentsAction.action"
		rootSearchActionTask="filteredShow"
		
		deleteLinkAccessID="rsm.transaction.safetyEquipments.delete"
		deleteLink="SafetyEquipmentsAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this equiment"
		deleteLinkConfirmationMsg="Are you sure to delete?"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
