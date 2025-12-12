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
		
			    <s:form action="ContainerGateInAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.gateIn.add" text="Click here to add new Container Gate In" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="EIR Container Gate Out:"
			detailLinkAccessID="containerOperations.transaction.gateIn.hyperlink"
	        fieldNames="chit_no,container_no,vehicle_no,gate_in_date_time,agent_nm,eir,vessel_no,loading_status,container_size,sical_voyage_no"
			columnNames="Chit&nbsp;No,In&nbsp;Container&nbsp;No,Vehicle&nbsp;No,Time&nbsp;(dd-mm-yyyy&nbsp;hh:mi),Agent,EIR,Vessel&nbsp;No,Loading&nbsp;Status,Container&nbsp;Size,Voyage"
			columnLengths="10,5,5,15,25,10,10,5,5,5"
			hyperLinkdField="chit_no" 
			primaryKeys="chit_no"
			actionName="DummyAction.action" 
			task="dummy" 
			tableHeightInPx="300" 						
			rootSearchActionName="DummyAction.action"
			rootSearchActionTask="filteredShow"	
	/>
	
	<table style="width:100%"><tr><td style="width:50%;text-align:left"><div id=page_bottom_left></div></td><td style="width:50%;text-align:right"><div id=page_bottom_right></div></td></tr></table>

			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	


<script>
var context_path = '<%=request.getContextPath()%>';
</script>
	
<script>


$(document).ready(function () {
    $("#gridRootSearchForm").submit(function (e) {
        e.preventDefault(); //prevent default form submit
    	updateShowGrid(0, 'controller.containerOperations.transaction.eirGateOut.EIRGateOutDAO', 'eirShow', 'EIRGateOutAction,edit');
    });
});

</script>
	
</body>

</html>
