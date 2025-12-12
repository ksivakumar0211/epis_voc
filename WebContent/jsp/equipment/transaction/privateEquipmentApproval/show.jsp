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
		
			    <s:form action="PrivateEquipmentApprovalAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>	
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Private Equipment Operation Application List:"
			detailLinkAccessID="equipment.transaction.privateEquipmentApproval.show.grid.hyperlink"
		    fieldNames="appl_id,application_date_s,applicant_name,agentName,equipTypeDesc,equip_id_no,statusDesc"
		    columnNames="Application Id,Application Date,Applicant Name,Agent Name,Equipment Type,Equipment Id No,Status"
		    columnLengths="10,15,20,20,20,10,15"
			hyperLinkdField="appl_id" primaryKeys="appl_id,status"
			actionName="PrivateEquipmentApprovalAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PrivateEquipmentApprovalAction.action"
			rootSearchActionTask="filteredShow"		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
