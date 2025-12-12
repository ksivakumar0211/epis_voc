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
		
			    <s:form action="PrivateEquipmentApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>		
			    <g:QuickLink linkAccessId="equipment.application.privateEquipmentApplication.add" text="Click here to add new Private Equipment License" task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Private Equipment License Application List:"
			detailLinkAccessID="equipment.application.privateEquipmentApplication.show.grid.hyperlink"
		    fieldNames="appl_id,application_date_s,applicant_name,agentName,equipTypeDesc,equip_id_no,statusDesc"
		    columnNames="Application Id,Application Date,Applicant Name,Agent Name,Equipment Type,Equipment Id No,Status"
		    columnLengths="10,15,20,20,20,10,5"
			hyperLinkdField="appl_id" primaryKeys="appl_id,status"
			actionName="PrivateEquipmentApplicationAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PrivateEquipmentApplicationAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="equipment.application.privateEquipmentApplication.delete"
			deleteLink="PrivateEquipmentApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Private Equipment Operation Application"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
