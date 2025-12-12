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
		
			    <s:form action="IFTDGNConsignmentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="PCS IFTDGN Consignments"
	    
 		fieldNames="vcn,ca_code,igm_number,un_imdg_number,ems,mfag"
		columnNames="VCN,CA Code,IGM Number,UN IMDG Number,EMS,MFAG"
		columnLengths="15,15,15,15,15,15"
		hyperLinkdField="vcn" primaryKeys="vcn,ca_code"
		actionName="IFTDGNConsignmentAction.action" task="edit" 
		
		tableHeightInPx="300" 						
		rootSearchActionName="IFTDGNConsignmentAction.action"
		rootSearchActionTask="filteredShow"
	
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
   	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
