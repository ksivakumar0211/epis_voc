<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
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
			
				    <s:form action="SidingChargeAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.master.sidingCharge.add" text="Click here to add new Siding Charge" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
    <!--  		<g:Grid tableLabel="Railway Siding:"
				detailLinkAccessID="railwayOperation.master.sidingCharge.show.grid.hyperlink"
		        fieldNames="rate_cd,cargo,rate_amt,eff_from_dt_s,eff_to_dt_s"
				columnNames="Rate Code,Cargo,Rate Amount,Effective From Date,Effective To Date"
				columnLengths="15,15,15,15,15"
				hyperLinkdField="rate_cd" primaryKeys="rate_cd"
				actionName="SidingChargeAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
				rootSearchActionName="SidingChargeAction.action"
				rootSearchActionTask="filteredShow" 
				
		/>
		
      -->		

        <g:Grid tableLabel="Railway Siding:"
				detailLinkAccessID="railwayOperation.master.sidingCharge.show.grid.hyperlink"
		        fieldNames="rate_cd,cargo,rate_amt,cargoContFlagDesc,contSizeFlagDesc,loadEmptyFlagDesc,privateFlagDesc,locoFlagDesc,eff_from_dt_s,eff_to_dt_s"
				columnNames="Rate Code,Cargo,Rate Amount per Ton,Cargo/container,Container Size,Load/empty,Private Flag,Loco Flag,Effective From Date,Effective To Date"
				columnLengths="7,5,10,10,10,10,10,10,10,10"
				hyperLinkdField="rate_cd" primaryKeys="rate_cd"
				actionName="SidingChargeAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
				rootSearchActionName="SidingChargeAction.action"
				rootSearchActionTask="filteredShow" 
		/>		
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>