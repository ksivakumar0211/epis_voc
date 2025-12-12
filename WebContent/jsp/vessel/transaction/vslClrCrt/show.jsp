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
		
			    <s:form action="VesselClearanceCertificateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />		
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.vslClrCrt.add" text="Click here to add new Vessel Clearance Certificate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    <!--  Priyanka Commented for implementing extrahyperlink to open report-->
	
<%-- 	<g:Grid tableLabel="Vessel Clearance Certificate:" --%>
<!-- 		detailLinkAccessID="vessel.transaction.vslClrCrt.show.grid.hyperlink" -->
<!-- 	    fieldNames="vessel_no,calinv_vcn,vessel_name,agentName,clr_certf_no,clr_certf_dt_s,delFlagDesc" -->
<!-- 		columnNames="Vessel No,VCN,Vessel Name,Agent,Certificate No,Certificate Issue Date,Active" -->
<!-- 		columnLengths="10,10,10,10,10,10,10" -->
<!-- 		hyperLinkdField="vessel_no" primaryKeys="clr_certf_no" -->
<!-- 		actionName="VesselClearanceCertificateAction.action" task="edit" -->
<!-- 		tableHeightInPx="300" 						 -->
			
<!-- 			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" -->
<!-- 			rootSearchActionName="VesselClearanceCertificateAction.action" -->
<!-- 					rootSearchActionTask="filteredShow"	 -->
<!-- 		 /> -->
	<!-- Priyanka Added for implementing extrahyperlink to open report -->
	
	<g:Grid tableLabel="Vessel Clearance Certificate:"
		detailLinkAccessID="vessel.transaction.vslClrCrt.show.grid.hyperlink"
 	    fieldNames="vessel_no,mvMtFlagDesc,vessel_name,agentName,clr_certf_no,clr_certf_dt_s"
		columnNames="Vessel No,MV/MT,Vessel Name,Agent,Certificate No,Certificate Issue Date"
		columnLengths="10,10,10,10,10,10"
		hyperLinkdField="vessel_no" 
		primaryKeys="clr_certf_no"
		actionName="VesselClearanceCertificateAction.action" 
		task="edit"
		tableHeightInPx="300" 						
			
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" 
		
		rootSearchActionName="VesselClearanceCertificateAction.action" 
 		rootSearchActionTask="filteredShow"	 

		extraHyperLinks="VesselClearanceCertificateAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.vslClrCrt.show.grid.report.hyperlink,Click to Generate Certificate"
		extraHyperLinksWidth="7"
		extraHyperLinksColumnConditions="dummy,no"
		/>
		
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	
	
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
