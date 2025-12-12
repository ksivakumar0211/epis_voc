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
			    <s:form action="EquipmentUsageAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					
				</s:form>
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Equipment Usage List:"
			detailLinkAccessID="equipment.transaction.equipmentUsage.show.grid.hyperlink"
	        fieldNames="cfs_no,cfs_date_s,agentName,vesselNo,paymentRealizeFlag"
			columnNames="CFS No.,CFS Date,Agent Name,Vessel No,Payment Status"
			columnLengths="15,15,25,15,30"
			hyperLinkdField="cfs_no" primaryKeys="eq_hire_assm_id,hire_assm_srl_no,vesselNo,agentName,vesselName,status,paymentRealizeFlag"
			actionName="EquipmentUsageAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="EquipmentUsageAction.action"
			rootSearchActionTask="filteredShow"		
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
   
</html>
