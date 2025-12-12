<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>cargo log sheet show</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="CargoLogSheetFinalizationVsWiseAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		    </td>
		</tr>
	</table>
<!--  	<g:QuickLink linkAccessId="portOperation.transaction.cargoLogSheetFinalizationVsWise.show.grid.hyperlink" text="Click here to Finalize" 
					     task="edit" />	-->
					     
	 <g:Grid tableLabel="Cargo Log Sheet For Finalization Vessel Wise:"
			detailLinkAccessID="portOperation.transaction.cargoLogSheetFinalizationVsWise.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,finalize_flag,sailed_date_s"
			columnNames="Vessel Number,Vessel Name,Finalized/Not Finalized,Sailed Date"
			columnLengths="15,25,15,15"
			hyperLinkdField="vessel_no" primaryKeys="vcn"
			actionName="CargoLogSheetFinalizationVsWiseAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			extraHyperLinks="CargoLogSheetFinalizationVsWiseAction.action,billGenerate,Print Report,Do you want to Print Report?,portOperation.transaction.cargoLogSheetFinalizationVsWise.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="finalize_flag,no"	
			
			conditionalFormatting="finalize_flag:SEE,Not Finalized,,Orange@SEE,Finalized,,Blue"
			
			rootSearchActionName="CargoLogSheetFinalizationVsWiseAction.action"
			rootSearchActionTask="filteredShow" 
		/>
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>