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
			
				    <s:form action="ConsigneeExporterMasterAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.master.consigneeExporterMaster.add" text="Click here to add new Consignee/Exporter" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Consignee/Exporter:"
				detailLinkAccessID="cargoOperation.master.consigneeExporterMaster.show.grid.hyperlink"
		        fieldNames="consignee_code,consign_name,consignExportFlagDesc,activeFlagDesc"
				columnNames="Consignee/Exporter Code,Consignee/Exporter Name,Consignee/Exporter,Active"
				columnLengths="20,30,20,20"
				hyperLinkdField="consignee_code" primaryKeys="consignee_code"
				actionName="ConsigneeExporterMasterAction.action" task="edit" 
				tableHeightInPx="300" 		
				searchPageResultName="show" 
				conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
