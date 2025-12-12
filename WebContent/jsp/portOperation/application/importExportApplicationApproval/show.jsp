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
		
			    <s:form action="ImportExportApplicationApprovalAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>

				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Import/Export Application Approval:"
					fieldNames="ia_ea_no,vessel_name,vessel_no,manifest_cargo_type_desc,application_date_s,party_name,status_flag_desc"
					columnNames="IA/EA No,Vessel Name,Vessel No,Cargo Type,Application Date,Party,Status"
					columnLengths="15,15,10,10,10,20,10"
					hyperLinkdField="ia_ea_no" 
					primaryKeys="ia_ea_no,ia_ea_amend_srl_no"
					actionName="ImportExportApplicationApprovalAction.action" 
					task="edit" 
					tableHeightInPx="300" 
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
					
					rootSearchActionName="ImportExportApplicationApprovalAction.action"
					rootSearchActionTask="filteredShow"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>