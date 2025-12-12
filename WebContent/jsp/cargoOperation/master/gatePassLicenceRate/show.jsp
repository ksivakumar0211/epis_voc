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
			
				    <s:form action="GatePassLicenceRateAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.master.gatePassLicenceRate.add" text="Click here to add new Gate Pass and Licence Rate" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Gate Pass and Licence Rate master:"
				detailLinkAccessID="cargoOperation.master.gatePassLicenceRate.show.grid.hyperlink"
		        fieldNames="rate_id,pass_description,pass_period,pass_head_count,pass_rate,gl_code"
			    columnNames="Rate ID,Pass description,Pass Period,Pass Head Count,Pass Rate,GL Code"
			    columnLengths="10,40,10,10,10,10"
				hyperLinkdField="rate_id" primaryKeys="rate_id"
				actionName="ConsigneeExporterMasterAction.action" task="edit" 
				tableHeightInPx="300" 		
				searchPageResultName="show" 
		/>
		<!--  conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
