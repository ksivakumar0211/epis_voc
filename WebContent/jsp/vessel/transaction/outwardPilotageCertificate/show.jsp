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
		
			    <s:form action="OutwardPilotageCertAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.outwardPilotageCert.add" text="Click here to add new Outward Pilotage Certificate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Outward Pilotage Certificate"
			detailLinkAccessID="vessel.transaction.outwardPilotageCert.show.grid.hyperlink"
		    fieldNames="vessel_no,vessel_name,ow_pilotage_certf_no,ow_pilotage_certf_dt_s"
			columnNames="Vessel No,Vessel Name,Certificate No,Certificate Issue Date"
			columnLengths="10,10,15,15"
			hyperLinkdField="vessel_no" 
			primaryKeys="ow_pilotage_certf_no,vessel_no"
			actionName="OutwardPilotageCertAction.action" task="edit"
			tableHeightInPx="300" 						
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" 
			
			rootSearchActionName="OutwardPilotageCertAction.action"
			rootSearchActionTask="filteredShow"	 
			
			extraHyperLinks="OutwardPilotageCertAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.outwardPilotageCert.show.grid.report.hyperlink,Click to Generate Certificate"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no" />
			
			<!--  deleteLinkAccessID="vessel.transaction.outwardPilotageCert.delete"
			deleteLink="OutwardPilotageCertAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?-->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
