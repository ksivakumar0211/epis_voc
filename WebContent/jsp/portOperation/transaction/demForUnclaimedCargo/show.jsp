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
				<s:form action="DemForUnclaimedCargoAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="portOperation.transaction.demForUnclaimedCargo.add" 
			    			  	text="Click here to Add new Demmurage For Unclaimed Cargo" 
				     			task="add" />
		  	</td>
	    </tr>
    </table>
			<g:Grid tableLabel="Demmurage For Unclaimed Cargo :"
					detailLinkAccessID="portOperation.transaction.demForUnclaimedCargo.show.grid.hyperlink"
			        fieldNames="applNameDesc,vcn,vessel_no,vessel_name,agent_customer_name,bill_to_party_name,statusDesc"
					columnNames="Application Name,VCN,Vessel No,Vessel Name,Agent/Customer,Bill To Party,Status"
					columnLengths="15,10,10,15,15,15,10"
					hyperLinkdField="applNameDesc" 
					primaryKeys="ref_endorsement_no,status_flag"
					actionName="DemForUnclaimedCargoAction.action" 
					task="edit" 
					tableHeightInPx="270" 						
					conditionalFormatting="statusDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
					
					rootSearchActionName="DemForUnclaimedCargoAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="portOperation.transaction.demForUnclaimedCargo.delete"
					deleteLink="DemForUnclaimedCargoAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
			/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>