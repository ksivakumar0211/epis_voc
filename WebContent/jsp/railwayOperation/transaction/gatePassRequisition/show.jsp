<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	    <br>
	    
	    <table width="100%">
		    <tr>
			    <td align="right">
			
				    <s:form action="GatePassRequisitionAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.transaction.gatePassRequisition.add" text="Click here to add new Request For Rail Assessment Charges" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Request For Rail Assessment Charges:"
				detailLinkAccessID="railwayOperation.transaction.gatePassRequisition.show.grid.hyperlink"
		        fieldNames="gate_pass_no,agent,gate_pass_sub_date_s,gate_pass_accp_date_s"
				columnNames="Gate pass no,Agent,Submission date,Acceptance date"
				columnLengths="15,15,15,15"
				hyperLinkdField="gate_pass_no" primaryKeys="gate_pass_no"
				actionName="GatePassRequisitionAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				deleteLinkAccessID="railwayOperation.transaction.gatePassRequisition.delete"
				deleteLink="GatePassRequisitionAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Request For Rail Assessment Charges"
				deleteLinkConfirmationMsg="Sure To Delete?"
			
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
				rootSearchActionName="GatePassRequisitionAction.action"
				rootSearchActionTask="filteredShow" 
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"/>

</body>
</html>