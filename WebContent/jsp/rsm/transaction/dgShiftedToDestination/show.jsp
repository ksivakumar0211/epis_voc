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
		
			    <s:form action="DGShiftedToDestinationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="DG Shifted To Destination "
	    fieldNames="vcn,imdg_un_no,ca_code_pcs,ca_code_agent,is_unloaded,is_shifted_to_storage,is_shifted_to_destination"
		columnNames="VCN,UN No,PCS-Consignment,Agent-Consignment,Unloaded,Stored,Shifted To Destination"
		columnLengths="15,10,20,20,10,10,10"

		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no,ca_code_pcs,ca_code_agent"
		actionName="DGShiftedToDestinationAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="DGShiftedToDestinationAction.action"
		rootSearchActionTask="filteredShow"	
		
		conditionalFormatting="is_shifted_to_destination:SEE,Yes,,Green@SEE,No,,Red"
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
