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
		
			    <s:form action="AdvancedLevyAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.advanceLevy.add" 
			    			text="Click here to add new Advanced Levy"
				     		task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Advanced Levy:"
			detailLinkAccessID="chlp.master.advanceLevy.show.grid.hyperlink"
	        fieldNames="rate_cd,op_flag_desc,cargo_name,neture_of_cargo_desc,cargo_unit,activity_zone_desc,pension_rate_total,levy_rate_total,time_rate_total,eff_from_dt_s,eff_to_dt_s,del_flag_desc"
			columnNames="Rate Code,Operation,Cargo,Cargo Operation,Cargo Unit,Description,Pension Fund Wage,Levy Wage,Time Rate Wage,Effective From,Effective To,Active"
			columnLengths="8,12,12,12,5,15,10,10,10,8,8,5"
			hyperLinkdField="rate_cd" 
			primaryKeys="rate_cd"
			actionName="AdvancedLevyAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"	
			conditionalFormatting="del_flag_desc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
