<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="CargoChargeAssesmentAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />	
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.cargoChargeAssesment.add" 
			    			  	text="Click here to Add new Cargo Charge Assesment" 
				     			task="add" />
				
			</td>
		</tr>
	</table>
	<!-- fieldNames of the Dates in the Grid has been modified by PROSENJIT on 27.08.2012 -->
	<g:Grid tableLabel="Cargo Charge Assesment:"
					detailLinkAccessID="portOperation.application.cargoChargeAssesment.show.grid.hyperlink"
			        fieldNames="vessel_name,igm_no,igm_date_s,line_no,sub_line_no,sb_number,sb_date_s,rotation_number,rotation_date_s,applTypeFlagDesc"
					columnNames="Vessel Name,IGM No,IGM Date,Line No,Sub Line No,SB No,SB Date,Rotation no.,Rotation Date,Import/Export"
					columnLengths="14,8,7,8,8,8,7,8,7,8"
					hyperLinkdField="vessel_name" 
					primaryKeys="reqcoc_document_number,reqcoc_amendment_number"
					actionName="CargoChargeAssesmentAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					searchPageResultName="show"
					
					deleteLinkAccessID="portOperation.application.cargoChargeAssesment.show.grid.delete"
					deleteLink="CargoChargeAssesmentAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					deleteLinkConditionColumnName="status_flag"
					deleteLinkConditionColumnValue="S"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>