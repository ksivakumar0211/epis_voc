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
		
			    <s:form action="VesselProfileApprovalAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<!--<g:QuickLink	linkAccessId="portOperation.application.importExportApplication.add" 
			    			  	text="Click here to add new Vessel Profile" 
				     			task="add" />-->
				     					 
		    </td>
	    </tr>
    </table>
    
			<g:Grid tableLabel="Vessel Profile Approval:"
					detailLinkAccessID="agent.master.vesselProfileApproval.show.grid.hyperlink"
			        fieldNames="vespro_document_number,imo_number,vessel_type_name,vessel_name,status_flag_desc"
					columnNames="Document Number,IMO Number,Vessel Type,Vessel Name,Status"
					columnLengths="20,20,20,24,10"
					hyperLinkdField="vespro_document_number" 
					primaryKeys="vespro_document_number,vespro_amendment_number,status_flag"
					actionName="VesselProfileApprovalAction.action" 
					task="edit" 
					tableHeightInPx="300" 		
									
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
					
					rootSearchActionName="VesselProfileApprovalAction.action"
					rootSearchActionTask="filteredShow"
					/>
					
					<!-- deleteLinkAccessID="portOperation.application.importExportApplication.show.grid.delete"
					deleteLink="VesselProfileApprovalAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?" -->
			

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>