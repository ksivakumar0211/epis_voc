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
		
			    <s:form action="CoprarAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.coprar.add" text="Click here to Add new Advance Container List" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Advance Container List:"
			detailLinkAccessID="containerOperations.transaction.coprar.show.grid.hyperlink"
	        fieldNames="vcn,imo_no,vessel_code,voyge_number,terminal_op_dock_code,agent_code,tot_no_of_cont,statusFlagDesc"
			columnNames="Vessel CallSign No,IMO Number,Vessel Code,Voyage Number,Terminal Operator Code,Vessel Agent code,No of Container for Loading/Unloading,Active"
			columnLengths="17,10,11,13,22,37"
			hyperLinkdField="vcn" primaryKeys="coprar_document_number,coprar_amendment_number"
			
			actionName="CoprarAction.action" task="edit" 
			
			tableHeightInPx="300" 						
			rootSearchActionName="IFTDGNConsignmentAction.action"
			rootSearchActionTask="filteredShow"
			
			conditionalFormatting="statusFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
