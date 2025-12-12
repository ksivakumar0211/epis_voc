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
		
			    <s:form action="DemurrageEndorsementAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.transaction.demurrageEndorsement.add" 
			    			  	text="Click here to Add new Transit Endorsement" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Transit Endorsement :"
					detailLinkAccessID="portOperation.transaction.demurrageEndorsement.show.grid.hyperlink"
			        fieldNames="ref_endorsement_no,appl_no,vessel_no,vessel_name,agent_customer_name"
					columnNames="Endorsement No,Application No,Vessel No,Vessel Name,Agent/Customer"
					columnLengths="15,15,15,20,20"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no"
					actionName="DemurrageEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="270" 						
					
					
					rootSearchActionName="DemurrageEndorsementAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="portOperation.transaction.demurrageEndorsement.show.delete"
					deleteLink="DemurrageEndorsementAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					
					extraHyperLinks="DemurrageEndorsementAction.action,billGenerate,Proforma Invoice,Do you want to Proforma Invoice?,portOperation.transaction.demurrageEndorsement.show.grid.hyperlink,Click to Proforma Invoice"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag,D"	
			/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>