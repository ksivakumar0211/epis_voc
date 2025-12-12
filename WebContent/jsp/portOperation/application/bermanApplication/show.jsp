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
		
			    <s:form action="BermanApplicationAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
					
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.bermanApplication.add" 
			    			  	text="Click here to add new Berman Application" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
	    <%--
	    
	    deleteLinkAccessID="portOperation.application.bermanApplication.show.grid.delete"
					deleteLink="BermanApplicationAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete this Berman Application?"
	     --%>
    </table>
			<g:Grid tableLabel="Berman Application :"
					detailLinkAccessID="portOperation.application.bermanApplication.show.grid.hyperlink"
			        fieldNames="berman_vcn,vesselName,expected_date_of_arrival_s,expected_date_of_departure_s,descriptPurpose,statusFlagDesc"
					columnNames="VCN,Vessel Name,Expected Time of Arrival(ETA),Expected Time of Departure(ETD),Purpose of Visit/Docking,Status"
					columnLengths="10,15,10,10,20,10"
					hyperLinkdField="berman_vcn" 
					primaryKeys="berman_document_number,berman_ammendment_number,status_flag"
					actionName="BermanApplicationAction.action" 
					task="edit" 
					tableHeightInPx="260" 						
					
					conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
					
					
					
					rootSearchActionName="BermanApplicationAction.action"
					rootSearchActionTask="filteredShow"	
					
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>