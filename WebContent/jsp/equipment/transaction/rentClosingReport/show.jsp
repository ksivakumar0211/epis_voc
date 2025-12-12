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
		
			    <s:form action="RentClosingReportAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>	
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Rent Closing Application List:"
			detailLinkAccessID="equipment.application.equipRentClosingAppl.show.grid.hyperlink"
		    fieldNames="equip_rent_order_no,equipTypeDesc,equip_no,close_appl_date_s,applicant_name,payFlagDesc"
		    columnNames="Equipment Rent Order No.,Equipment Type,Equipment No.,Closing Application Date,Applicant Name,Payment Status"
		    columnLengths="15,20,20,20,10,10,5"
			hyperLinkdField="equip_rent_order_no" primaryKeys="rent_close_appl_id,status"
			actionName="RentClosingReportAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="RentClosingReportAction.action"
			rootSearchActionTask="filteredShow"	
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
