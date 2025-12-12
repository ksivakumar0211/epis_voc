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
		
			    <s:form action="InwardPilotageCertificateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.inPilotageCrt.add" text="Click here to add new Inward Pilotage Certificate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<!-- Priyanka Commented -->
	<!--g:Grid tableLabel="Inward Pilotage Certificate:"
		detailLinkAccessID="vessel.transaction.inPilotageCrt.show.grid.hyperlink"
	     fieldNames="vessel_no,calinv_vcn,vessel_name,agentName,iw_pilotage_certf_no,iw_pilotage_certf_dt_s,delFlagDesc"
		columnNames="Vessel No,VCN,Vessel Name,Agent Name,Certificate No,Certificate Issue Date,Active"
		columnLengths="15,15,15,15,15,15,15"
		hyperLinkdField="vessel_no" primaryKeys="iw_pilotage_certf_no"
		actionName="InwardPilotageCertificateAction.action" task="edit"
		tableHeightInPx="300" 	
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="InwardPilotageCertificateAction.action"
			rootSearchActionTask="filteredShow"	
		 /-->
		 
		<g:Grid tableLabel="Inward Pilotage Certificate:"
				detailLinkAccessID="vessel.transaction.inPilotageCrt.show.grid.hyperlink"
			    fieldNames="vessel_no,vessel_name,iw_pilotage_certf_no,iw_pilotage_certf_dt_s"
				columnNames="Vessel No,Vessel Name,Certificate No,Certificate Issue Date"
				columnLengths="15,15,15,15"
				hyperLinkdField="vessel_no" 
				primaryKeys="iw_pilotage_certf_no,vessel_no"
				actionName="InwardPilotageCertificateAction.action" 
				task="edit"
				tableHeightInPx="300" 	
					
				rootSearchActionName="InwardPilotageCertificateAction.action"
				rootSearchActionTask="filteredShow"	
			
			 	extraHyperLinks="InwardPilotageCertificateAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.inPilotageCrt.show.grid.report.hyperlink,Click to Generate Certificate"
				extraHyperLinksWidth="7"
				extraHyperLinksColumnConditions="dummy,no" />
		
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
