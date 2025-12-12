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
		
			    <s:form action="PermitSurrenderAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Permit Surrender/Termination:"
			detailLinkAccessID="portOperation.transaction.permitSurrender.show.grid.hyperlink"
	        fieldNames="application_number,application_date_s,applicant_name,permit_category,permit_type,operation,permit_area_id,valid_from,valid_till,surrender_desc,termination_desc"
			columnNames="Application Number,Application Date,Applicant Name,Permit Category,Permit Type,Operation,Permit Area,Valid From,Valid Till,Surrender,Termination"
			columnLengths="10,10,8,9,10,10,11,11,11,7,7"
			hyperLinkdField="application_number" 
			primaryKeys="permit_document_number,permit_amendment_number"
			actionName="PermitSurrenderAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="PermitSurrenderAction.action"
			rootSearchActionTask="filteredShow"	 
			
			conditionalFormatting="surrender_desc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
