<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp"></jsp:include>
<form action="RentalOccupancyAction" method="post" enctype="multipart/form-data">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.occupancy_id"></s:hidden>
	<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
	<table width="100%">
	
	
	<tr>
		<td width="150"><g:Fieldlabel text="Allotment Number" isRequired="true"/></td>
		<td width="200">
			<s:fielderror fieldName="bean.allotment_no" /> 
			<s:textfield name="bean.allotment_no" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
			
		</td>
		
		<td>
		<td width="150"><g:Fieldlabel text="Ware House Type" isRequired="true"/></td>
		<td width="250">
			<s:textfield name="bean.warehouse_type_desc" size="30" readonly="true" 
					cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/>
		</td>
		<s:hidden name="bean.wareHouseType"></s:hidden>
		<!--<s:hidden name="bean.allotment_order_date"></s:hidden>-->
		<s:hidden name="bean.cargo_desc"></s:hidden>
		
		<td width="150"><g:Fieldlabel text="Allotment Order Date" isRequired="true"/></td>
		<td width="200">
			<s:fielderror fieldName="bean.allotment_order_date" /> 
			<s:textfield name="bean.allotment_order_date" size="20" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
	
	</tr>
	</table>
	</div>
	
	<div align="center" >
	<div align="left" style="width:99%" id="tabberidx" class="tabber">
	<div class="tabbertab" style="height:300px;overflow:auto">
	<H2>Detail</H2>
	
	<table width="100%">
		<s:hidden name="detailBean.occupancy_id"></s:hidden>
		<s:hidden name="detailBean.srl_no"></s:hidden>
		<tr>
			<td width="150"><g:Fieldlabel text="Warehouse Location" isRequired="true"/></td>
			<td width="250">
				<s:fielderror fieldName="detailBean.warehouse_location"/> 
				<s:textfield name="detailBean.warehouse_location_desc" size="30" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"
				/> 
				<s:hidden name="detailBean.warehouse_location"></s:hidden>
				<s:hidden name="detailBean.unit_length"></s:hidden>
				<s:hidden name="detailBean.unit_breadth"></s:hidden>
			 	
			</td>
			
			<td width="150"><g:Fieldlabel text="Rental&nbsp;Occupancy Date" isRequired="true"/></td>
			<td width="200">
				<s:fielderror fieldName="detailBean.occupancy_date_s" />
				<s:textfield name="detailBean.occupancy_date_s" size="15" onblur='check_date(this,10)' id="occDate"/>					 
<!-- 				<input type=button class=calB onclick="g_Calendar.show(event,'detailBean.occupancy_date_s',false,'dd-mm-yyyy')"> -->
			</td>
			
			<td width="150"><g:Fieldlabel text="Bay From" isRequired="true"/></td>
			<td width="200">
				<s:fielderror fieldName="detailBean.bay_from"/> 
				<s:textfield name="detailBean.bay_from" size="10" maxlength="" cssClass="rightToLeft"/> 
			</td>
			
			
			<td width="150"><g:Fieldlabel text="Bay To" isRequired="true"/></td>
			<td width="250">
				<s:fielderror fieldName="detailBean.bay_to"/> 
				<s:textfield name="detailBean.bay_to" size="10" maxlength="" cssClass="rightToLeft"/> 
			</td>
		</tr>
	
	<tr>
			<td width="150"><g:Fieldlabel text="Side" isRequired="true"/></td>
			<td width="250">
				<s:fielderror fieldName="detailBean.side"/> 
				<s:select list="sideDesc" name="detailBean.side" listKey="key" listValue="value" headerKey="D" label="Active" onchange="onSideChange();" id="side"></s:select> 
			</td>
			
			<td width="150"><g:Fieldlabel text="Units" isRequired="true"/></td>
			<td width="250">
				<s:fielderror fieldName="detailBean.units"/> 
				<s:select list="unitsDesc" name="detailBean.units" listKey="key" listValue="value" headerKey="D" label="Active" id="unitId" disabled="true"></s:select> 
				<s:hidden name="detailBean.units" id="unitsVal"/>
			</td>
		</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
		 		<g:MultiEntryButton task="okClickEditDetail" 
		 		 buttonId="cargoOperation.transaction.rentalOccupancy.detail.tab1.ok" buttonLabel="OK" gridID="detailGrid"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Detail:"
					
	        		fieldNames="warehouse_location_desc,occupancy_date_s,bay_from,bay_to,sideDesc,unitsDesc,length,breadth,area"
					columnNames="WareHouse Location,Occupancy Date,Bay From,Bay To,Side, Units, Length, Breadth, Area"
					columnLengths="20,10,10,10,20,10,12,12,20"
					hyperLinkdField="warehouse_location_desc" 
					primaryKeys="occupancy_id,srl_no"
					actionName="RentalOccupancyAction.action" 
					task="onGridClickForDetail" 
					tableHeightInPx="175"
					gridID="detailGrid"
					
					deleteLinkAccessID="cargoOperation.transaction.rentalOccupancy.detail.delete"
					deleteLink="RentalOccupancyAction.action"
					deleteLinkTask="onGridDeleteDetail"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure you want to delete?" />
	</div>
	</div>
	</div>
	
	<table width=100% >
		<tr>
			<td align=right>
				<g:SubmitButton buttonId="cargoOperation.transaction.rentalOccupancy.edit.save" 
											buttonLabel="Save"
											tabindex="7"
				/>
			</td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Rental Occupancy Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</form>
<jsp:include page="/jsp/common/footer.jsp"></jsp:include>
</body>

<script>
//setOccDate();

function setOccDate(){
	var dateToday = new Date();
	var year= dateToday.getFullYear();
    var month= dateToday.getMonth() +1;
    var date = dateToday.getDate();
    if(date<10){date='0'+date};
    if(month<10){month='0'+month} ;
   	var occDt = date+"-"+month+"-"+year;
    document.getElementsByName("bean.occupancy_date_s")[0].value=occDt;
}

function compareBay(){
	
	var bay_to=document.getElementById('bay_to').value;
	var bay_from=document.getElementById('bay_from').value; 
	alert();
	if(parseInt(bay_to)< parseInt(bay_from)){
		alert('Bay From Value should be less than or equal to Bay To.');
		return false;
	}else{
		return true;
	}
}
onSideChange();
function onSideChange(){
	var side,unit;
	side = document.getElementById("side").value;
	unit=(side == "B")?"2":"1" ;
	document.getElementById("unitId").value=unit;
	document.getElementById("unitsVal").value=unit;
}

navigationAfter();
function navigationAfter()
{
	document.forms[0].elements['detailBean.occupancy_date_s'].focus();
	document.getElementsByName("detailBean.occupancy_date_s")[0].tabIndex=1;
	document.getElementsByName("detailBean.bay_from")[0].tabIndex=2;
	document.getElementsByName("detailBean.bay_to")[0].tabIndex=3;
	document.getElementsByName("detailBean.side")[0].tabIndex=4;
	document.getElementsByName("_submitButton")[0].tabIndex=5;
}


</script>
</html>