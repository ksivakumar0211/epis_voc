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
		
			    <s:form action="CHLPAgentIndentAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>			     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Employee Leave Details:"
					detailLinkAccessID="chlp.application.employeeLeaveDetails.show.grid.hyperlink"
			        fieldNames="employee_roll,leave_from_date_s,leave_to_date_s,isApprovedDesc"
					columnNames="Employee Roll,From Date,To Date,Approved"
					columnLengths="10,10,10,10"
					hyperLinkdField="NA" 
					primaryKeys="indent_code"
					actionName="CHLPEmpLeaveDetailsAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="CHLPEmpLeaveDetailsAction.action"
					rootSearchActionTask="filteredShow"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>