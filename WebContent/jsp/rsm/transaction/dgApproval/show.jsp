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
		
			    <s:form action="DGApprovalAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Approval DG"
	    fieldNames="vcn,imdg_un_no,ca_code_pcs,ca_code_agent,import_or_export,approval_marine_dept"
		columnNames="VCN,UN No,PCS-Consignment,Agent-Consignment,Type,Approve"
		columnLengths="15,15,20,20,10,15"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no,ca_code_pcs,ca_code_agent"
		actionName="DGApprovalAction.action" task="edit" 
		
		tableHeightInPx="300" 
		
		rootSearchActionName="DGApprovalAction.action"
		rootSearchActionTask="filteredShow"	
		
		conditionalFormatting="approval_marine_dept:SEE,Yes,,Green@SEE,No,,Red"					
		
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
