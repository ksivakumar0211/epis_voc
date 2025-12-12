<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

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
		
			    <s:form action="AllotmentOfRotationNumberAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.allotmentOfRotationNumber.add" text="Click here to add new Allotment Of Rotation Number" 
				     task="add" />		 
		    </td>
	    </tr>
	</table>

	    
    <g:Grid tableLabel="Allotment Of Rotation Number:"
			detailLinkAccessID="portOperation.application.allotmentOfRotationNumber.show.grid.hyperlink"
	        fieldNames="site_id,imo_number,vessel_code,voyage_no,igm_no,igm_date_s,shipping_line_cd,shipping_agent_code,rotation_no,rotation_dt_s,ammendment_status,statusFlagDesc"
			columnNames="Site Id,IMO Code,Vessel Code,Voyage No,IGM No,IGM Date,Shipping Line Code,Shipping Agent Code,Rotation No,Rotation Date,Amendment status,Status"
			columnLengths="8,8,8,8,8,8,8,8,8,8,10"
			hyperLinkdField="site_id" primaryKeys="chsae02_document_number,chsae02_amendment_number,status_flag"
			actionName="AllotmentOfRotationNumberAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
						
			deleteLinkAccessID="portOperation.application.allotmentOfRotationNumber.delete"
			deleteLink="AllotmentOfRotationNumberAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Allotment Of Rotation Number"
			deleteLinkConfirmationMsg="Are You Sure To Delete?"
						
			rootSearchActionName="AllotmentOfRotationNumberAction.action"
			rootSearchActionTask="filteredShow"	
					
		/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>