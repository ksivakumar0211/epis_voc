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
		
			    <s:form action="AgentDGDeclarationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="rsm.transaction.agentDGDeclaration.add" text="Click here to add new Agent DG Document" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    
    <g:Grid tableLabel="Agent DG Document"
	    fieldNames="vcn,imdg_code_or_page_no,imdg_un_no,class_value,packing_group,ems_no,mfag_table_no"
		columnNames="VCN,IMDG Code or Page No,UN No,Class,Packing Group,EMS No,MFAG Table No"
		columnLengths="15,18,10,10,10,10,10,10, 4"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no"
		actionName="AgentDGDeclarationAction.action" task="edit" 
		tableHeightInPx="300" 	
			
		rootSearchActionName="AgentDGDeclarationAction.action"
		rootSearchActionTask="filteredShow"
	
		deleteLinkAccessID="rsm.transaction.agentDGDeclaration.delete"
		deleteLink="AgentDGDeclarationAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this DG Declaration Doc from Agent"
		deleteLinkConfirmationMsg="Are you sure to delete?"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
