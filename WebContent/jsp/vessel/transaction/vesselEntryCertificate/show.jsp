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
		
			    <s:form action="VesselEntryCertificateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.vslEntryCrt.add" text="Click here to add new Vessel Entry Certificate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Vessel Entry Certificate"
			detailLinkAccessID="vessel.transaction.vslEntryCrt.show.grid.hyperlink"
		    fieldNames="vessel_no,mvMtFlagDesc,vesselName,agent,entry_certf_no,entry_certf_dt_s"
			columnNames="Vessel No,MV/MT,Vessel Name,Agent,Certificate No,Certificate Issue Date"
			columnLengths="10,10,10,10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="entry_certf_no"
			actionName="VesselEntryCertificateAction.action" 
			task="edit"
			tableHeightInPx="300" 						
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" 
			
			rootSearchActionName="VesselEntryCertificateAction.action"
			rootSearchActionTask="filteredShow"
			
			extraHyperLinks="VesselEntryCertificateAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.vslEntryCrt.show.grid.report.hyperlink,Click to Generate Certificate"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no" />

		<!-- deleteLinkAccessID="vessel.transaction.vslEntryCrt.delete"
		deleteLink="VesselEntryCertificateAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?"
	/-->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
