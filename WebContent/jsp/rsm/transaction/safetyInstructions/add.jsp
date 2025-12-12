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
	
	<s:form action="SafetyInstructionsAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start http://localhost:8080/epis_voc/jsp/rsm/transaction/dgNotification/add.jsp-->
								
						
			<!-- R1 End -->
			
			
			<tr>
				<td colspan="4" align="right"></td>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.safetyInstructions.add.save" buttonLabel="Save" />
				</td>
				
			</tr>
			
			<tr>
			<td colspan="4" align="right"></td>
			<td align="right">	          
				<g:QuickLink text="Back to Safety Instructions Show" 
			                 task="show" />	          
			</td>
		</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	
	
	<g:Grid tableLabel="Safety Instructions"
	    fieldNames="vcn,imdg_code_or_page_no,imdg_un_no,ca_code_pcs,ca_code_agent,active_notification"
		columnNames="VCN,IMDG Code,UN No,PCS-Consignment,Agent-Consignment,Active,EMS,MFAG,Instruction"
		columnLengths="15,10,10,15,15,15,10,10,10"
		hyperLinkdField="vcn" primaryKeys="vcn,imdg_un_no,ca_code_pcs,ca_code_agent"
		actionName="SafetyInstructionsAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>