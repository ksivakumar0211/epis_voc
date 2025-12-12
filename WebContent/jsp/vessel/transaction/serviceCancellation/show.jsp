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
		
			    <s:form action="ServiceCancellationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.cancellationService.add" text="Click here to add new Service Cancellation." 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
   
	<g:Grid tableLabel="Service Cancellation:"
					detailLinkAccessID="vessel.transaction.servicePlan.show.grid.hyperlink"
					fieldNames="vessel_no,vslName,calinv_vcn,vessel_type,imo_number,agentName" 
					columnNames="Vessel Number,Vessel  Name,VCN,Type Of Vessel,IMO Number,Agent"
					columnLengths="10,10,10,10,10,10"
					hyperLinkdField="vessel_no" primaryKeys="calinv_vcn,vessel_no"
					tableHeightInPx="200"
					actionName="ServiceCancellationAction.action" task="edit"
					 
					rootSearchActionName="ServiceCancellationAction.action"
					rootSearchActionTask="filteredShow"	/>
					
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
