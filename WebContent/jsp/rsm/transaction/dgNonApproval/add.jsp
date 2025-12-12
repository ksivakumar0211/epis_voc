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
	
	<s:form action="DGNonApprovalAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
								
						
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.dgNonApproval.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Non Approval Notice List" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Non Approval Notice"
	    fieldNames="vcn,imdg_code_or_page_no,imdg_un_no,ca_code_pcs,ca_code_agent,approval_marine_dept"
		columnNames="VCN,IMDG Code or Page No,UN No,PCS-Consignment,Agent-Consignment,Approved"
		columnLengths="15,15,15,15,15,15"
		hyperLinkdField="vcn" primaryKeys="vcn"
		actionName="DGNonApprovalAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>