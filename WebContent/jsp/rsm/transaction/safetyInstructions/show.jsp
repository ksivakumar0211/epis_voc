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
		
			    <s:form action="SafetyInstructionsAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
	 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Safety Instructions "
	    fieldNames="vcn,imdg_un_no,ca_code_pcs,ca_code_agent,active_notification,safety_instruction_status,ems_availability_status,mfag_availability_status"
		columnNames="VCN,UN No,PCS-Consignment,Agent-Consignment,Activated,Instruction,EMS,MFAG"
		columnLengths="15,10,20,20,5,10,10,10"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no,ca_code_pcs,ca_code_agent"
		actionName="SafetyInstructionsAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="SafetyInstructionsAction.action"
		rootSearchActionTask="filteredShow"
		
		conditionalFormatting="active_notification:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
