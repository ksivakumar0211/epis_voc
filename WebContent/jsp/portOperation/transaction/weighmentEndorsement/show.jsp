<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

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
		
			    <s:form action="WeighmentEndorsementAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.transaction.weighmentEndorsement.add" 
			    			  	text="Click here to add new Weighment Endorsement" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
    	<%-- The following block is commented by Rittwika on 04-12-2012, as instructed by Subhabratada
         Reason: To add Extra column "GenerateBill" at Show Page Grid.
			<g:Grid tableLabel="Weighment Endorsement:"
					detailLinkAccessID="portOperation.transaction.weighmentEndorsement.show.grid.hyperlink"
			        fieldNames="ref_endorsement_no,appl_name_desc,vcn,vessel_no,vessel_name"
					columnNames="Refrence Endorsement No.,Application Name,VCN,Vessel No,Vessel Name"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no,status_flag"
					actionName="WeighmentEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="WeighmentEndorsementAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="portOperation.transaction.weighmentEndorsement.delete"
					deleteLink="WeighmentEndorsementAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>
			--%>
			<g:Grid tableLabel="Weighment Endorsement:"
			        fieldNames="ref_endorsement_no,appl_name_desc,vessel_no,vessel_name"
					columnNames="Refrence Endorsement No.,Application Name,Vessel No,Vessel Name"
					columnLengths="10,10,10,10"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no,status_flag"
					actionName="WeighmentEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="300" 
						
					
					rootSearchActionName="WeighmentEndorsementAction.action"
					rootSearchActionTask="filteredShow"
					
					extraHyperLinks="WeighmentEndorsementAction.action,billGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.weighmentEndorsement.show.grid.hyperlink,Click to Generate Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag,D"
					
					deleteLinkAccessID="portOperation.transaction.weighmentEndorsement.delete"
					deleteLink="WeighmentEndorsementAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"		
					deleteLinkConditionColumnName="statusDesc"
					deleteLinkConditionColumnValue="Submit"			
			/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>