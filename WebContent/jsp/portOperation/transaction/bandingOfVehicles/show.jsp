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
		
			    <s:form action="BandingOfVehiclesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.bandingOfVehicles.add" text="Click here to Add New Banding of Vehicles" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Banding of Vehicles :"
			detailLinkAccessID="portOperation.transaction.bandingOfVehicles.show.grid.hyperlink"
	        fieldNames="bandingTypeDesc,banned_person_nm,bannded_person_id_type,bannded_person_id,banned_vech_no,banned_vech_engine_no,banned_vech_chassis_no,banned_from_dt_s,banned_to_dt_s,banded_by,banned_revoked_by,banding_remarks"
			columnNames="Ban Type,Banned Person Name,Id Type,Id No.,Vehicle Number,Vehicle Engine Number,Vehicle Chassis Number,Banned From Date,Banned To Date,Banned By,Ban Revoked By,Reason"
			columnLengths="8,8,8,8,8,8,8,9,9,8,8,8"
			hyperLinkdField="bandingTypeDesc" primaryKeys="banding_id"
			actionName="BandingOfVehiclesAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			
			
			rootSearchActionName="BandingOfVehiclesAction.action"
			rootSearchActionTask="filteredShow"				
	/>
	
	<!-- searchPageResultName="show"	
	conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	 -->
	 <!-- deleteLinkAccessID="portOperation.transaction.ipaTarget.show.delete"
			deleteLink="IPATargetAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this IPA Target"
			deleteLinkConfirmationMsg="Sure To Delete this IPA Target?" -->
	
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
