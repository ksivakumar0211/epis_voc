<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="VesselAssesmentOfChargeAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="portOperation.application.vesselAssesmentOfCharge.add" text="Click here to Add New Vessel Assessment of Charge" 
				     task="add" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Vessel Assessment of Charge :"
			detailLinkAccessID="portOperation.application.vesselAssesmentOfCharge.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,pcs_ref_no_of_calinf,vcn,igm_no,igm_date_s,rotation_number,rotation_date_s,service_category,currency_code,statusDesc"
			columnNames="Vessel Number,Vessel Name,CALINF Ref No.,VCN,IGM No,IGM Date,Rotation No.,Rotation Date,Service Category,Currency Code,Status"						
			columnLengths="15,12,9,8,9,8,10,5"
			hyperLinkdField="vessel_no" primaryKeys="reqvac_document_number,reqvac_amendment_number,status_flag"
			actionName="VesselAssesmentOfChargeAction.action" task="edit" 
			tableHeightInPx="250" 						
			conditionalFormatting="statusDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
						
			rootSearchActionName="VesselAssesmentOfChargeAction.action"
			rootSearchActionTask="filteredShow"		
			searchFields="4"					
		/>
		<!--
			deleteLinkAccessID="portOperation.application.vesselAssesmentOfCharge.show.delete"
			deleteLink="VesselAssesmentOfChargeAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Vessel Assesment of Charge Application"
			deleteLinkConfirmationMsg="Sure To Delete this Vessel Assesment of Charge Application?"
		-->			

		<!-- searchPageResultName="show" -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
