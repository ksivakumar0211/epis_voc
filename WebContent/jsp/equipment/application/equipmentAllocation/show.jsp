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
			    <s:form action="EquipmentAllocationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					
				</s:form>
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Equipment Approval List:"
			detailLinkAccessID="equipment.application.equipmentAllocation.show.grid.hyperlink"
	        fieldNames="resource_indent_id,equip_srl_no,no_of_equip_req,equipTypeDesc,vesselName,start_time_s,end_time_s"
			columnNames="Resource Indent Id,Equipment Srl. No.,No of Shift,Equipment Type,Vessel Name,Start Time,End Time"
			columnLengths="20,15,15,15,15,10"
			hyperLinkdField="resource_indent_id" primaryKeys="resource_indent_id,equip_srl_no"
			actionName="EquipmentAllocationAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="EquipmentAllocationAction.action"
			rootSearchActionTask="filteredShow"		
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
   
</html>
