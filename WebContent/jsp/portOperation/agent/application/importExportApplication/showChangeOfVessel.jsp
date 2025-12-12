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
    
    <s:form action="ImportExportApplicationAction">
		<s:hidden name="task" value="add" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	</s:form>

	<g:Grid tableLabel="Change of Vessel:"
			detailLinkAccessID="portOperation.transaction.changeOfVessel.show.grid.hyperlink"
	        fieldNames="ia_ea_no,old_vessel_no,vessel_no,manifest_cargo_type_desc,party_name,application_date_s,vcn_change_date_s"
			columnNames="IA/EA No,Old Vessel No.,New Vessel No,Cargo Type,Party,Application Date,VCN No. Change Date"
			columnLengths="15,10,10,10,20,10,10"
			hyperLinkdField="ia_ea_no" 
			primaryKeys="ia_ea_no,ia_ea_amend_srl_no,status_flag"
			actionName="ImportExportApplicationAction.action" 
			task="editChangeOfVessel" 
			tableHeightInPx="300" 						
						
			rootSearchActionName="ImportExportApplicationAction.action"
			rootSearchActionTask="filteredShowForChangeOfVessel"
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>