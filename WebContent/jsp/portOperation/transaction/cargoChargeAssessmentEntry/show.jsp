<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%><html>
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
		
			    <s:form action="CargoChargeAssessmentEntryAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Charge Assessment Header:"
					detailLinkAccessID="portOperation.transaction.cargoChargeAssessmentEntry.show.grid.hyperlink"
			        fieldNames="party_name,ia_ea_no,igm_no,igm_date,line_no,sub_line_no,sb_number,sb_date,rotation_number,rotation_date,assessed_amount"
					columnNames="Party Name,IA/EA No.,IGM No.,IGM Date,Line No,Sub Line No,SB No,SB Date,Rotation no.,Rotation Date,Assessed Amt."
					columnLengths="10,10,6,8,8,8,10,8,10,8,10"
					hyperLinkdField="party_name" 
					primaryKeys="assess_document_number,reqcoc_document_number,reqcoc_amendment_number"
					actionName="CargoChargeAssessmentEntryAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					searchPageResultName="show"
					
					
					deleteLinkAccessID="portOperation.transaction.cargoChargeAssessmentEntry.show.grid.delete"
					deleteLink="CargoChargeAssessmentEntryAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>