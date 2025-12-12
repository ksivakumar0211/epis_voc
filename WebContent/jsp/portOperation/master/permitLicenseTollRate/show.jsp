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
		
			    <s:form action="PermitLicenseTollRateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.permitLicenseTollRate.add" text="Click here to Add new Permit License Toll Rate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Permit License Toll Rate:"
			detailLinkAccessID="portOperation.master.permitLicenseTollRate.show.grid.hyperlink"
	        fieldNames="passTypeDesc,descript,operationType,frequencyType,permitArea,rate,effective_from_s,effective_to_s,sor_slab_id"
			columnNames="Pass Type,Document Category,Operation Type,Frequency Type,Area,Rate,Effective From,Effective To,Sor Slab Id"
			columnLengths="15,17,12,12,10,10,10,10,10"
			hyperLinkdField="passTypeDesc" primaryKeys="sor_slab_id"
			actionName="PermitLicenseTollRateAction.action" task="edit" 
			tableHeightInPx="300" 									
			
			
			rootSearchActionName="PermitLicenseTollRateAction.action"
			rootSearchActionTask="filteredShow"		
			/>
			
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
