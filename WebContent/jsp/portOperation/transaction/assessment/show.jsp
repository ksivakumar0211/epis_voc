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
		
			    <s:form action="PortAssessmentAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.importExportApplication.add" 
			    			  	text="Click here to add new Assessment" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Assessment:"
					detailLinkAccessID="portOperation.application.importExportApplication.show.grid.hyperlink"
			        fieldNames="ref_assessment_no,ref_cfs_no,appl_no,cargo_cont_type_name,vessel_no,vessel_name,agent_customer_name,bill_to_party_name,payment_mode_desc,status_flag_desc"
					columnNames="Assesment No,CFS No,Application No,Cargo/Container,Vessel Number,Vessel Name,Agent/Customer,Bill To Party,Payment Mode,Status"
					columnLengths="10,10,10,7,7,12,15,15,7,7"
					hyperLinkdField="ref_assessment_no" 
					primaryKeys="ref_assessment_no,ref_cfs_no,status_flag"
					actionName="PortAssessmentAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue"
					
					rootSearchActionName="PortAssessmentAction.action"
					rootSearchActionTask="filteredShow"
					
					extraHyperLinks="PortAssessmentAction.action,billGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.assessment.show.grid.hyperlink,Click to Generate Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag_desc,Draft"	
			
					deleteLinkAccessID="portOperation.application.importExportApplication.show.grid.delete"
					deleteLink="PortAssessmentAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>