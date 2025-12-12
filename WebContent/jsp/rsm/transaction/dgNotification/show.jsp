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
		
			    <s:form action="DGNotificationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="DG Notification"
	    fieldNames="vcn,imdg_un_no,ca_code_pcs,ca_code_agent,import_or_export,active_notification,notify_status"
		columnNames="VCN,UN No,PCS-Consignment,Agent-Consignment,Type,Activated,Notified"
		columnLengths="20,15,20,20,10,10,10"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no,ca_code_pcs,ca_code_agent"
		actionName="DGNotificationAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="DGNotificationAction.action"
		rootSearchActionTask="filteredShow"	
		
		conditionalFormatting="active_notification:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
