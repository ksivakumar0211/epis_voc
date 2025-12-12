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
		
			    <s:form action="PilotageCertificateForShiftingAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.pilotageCertificateForShifting.add" text="Click here to add new Pilotage Certificate For Shifting" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	
		<g:Grid tableLabel="Pilotage Certificate For Shifting"
			detailLinkAccessID="vessel.transaction.pilotageCertificateForShifting.show.grid.hyperlink"
	    	fieldNames="vessel_no,vessel_name,shift_pilotage_certf_no,shift_pilotage_certf_dt_s"
			columnNames="Vessel No,Vessel Name,Certificate No,Certificate Issue Date"
			columnLengths="10,10,15,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="shift_pilotage_certf_no,vessel_no"
			actionName="PilotageCertificateForShiftingAction.action" 
			task="edit"
			tableHeightInPx="300"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="PilotageCertificateForShiftingAction.action"
			rootSearchActionTask="filteredShow"	 
			
			extraHyperLinks="PilotageCertificateForShiftingAction.action,openReport,Open Certificate,Do you want to Open Certificate?,vessel.transaction.pilotageCertificateForShifting.show.grid.report.hyperlink,Click to Generate Certificate"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no" />
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
