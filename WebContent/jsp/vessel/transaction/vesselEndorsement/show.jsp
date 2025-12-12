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
		
			    <s:form action="VesselEndorsementAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			<%-- 	<g:QuickLink text="Click here to add new Vessel Endorsement" 
				     		 task="add" /> --%>
	    					 
		    </td>
	    </tr>
	   
    </table>
    
    
     
     <g:Grid tableLabel="Vessel Endorsement:"
					detailLinkAccessID="vessel.transaction.Vesselassessment.show.grid.hyperlink"
			        fieldNames="vessel_no,bill_endr_no,bill_endr_dt_s,vessel_name,agent,billing_mode_flag_desc,total_bill_due_amt"
					columnNames="Vessel No,Endorsement No,Endorsement Date,Vessel Name,Agent,Billing Mode,Total Bill Amount"
					columnLengths="10"
					hyperLinkdField="vessel_no" 
					primaryKeys="bill_endr_no"
					actionName="VesselEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					rootSearchActionName="VesselEndorsementAction.action"
			        rootSearchActionTask="filteredShow"
	
			/>
     
    
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>