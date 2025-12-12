<%@taglib uri="/struts-tags" prefix="s"%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="utf-8">
	<title>Cargo Allocation Plan</title>
	<link rel="stylesheet" href="css/demos.css">
	<link rel="stylesheet" href="css/ui-lightness/jquery-ui-1.8.21.custom.css">
	<script src="js/jquery-1.7.2.js"></script>
	<script src="js/jquery-ui-1.8.21.custom.js"></script>
	<script src="js/grid-plan.js"></script>
	
	<style>
	.ui-widget-header p, .ui-widget-content p { margin: 0; }
	.selected {	background-color: red; border-color: #B98;}
	</style>

</head>
<body>

<div class="demo" align='center'>

<h3>Cargo Plan</h3>
<hr/>
<div id=port_area style='width:700px;height:200px;border:1px solid;padding:5px;overflow:auto'>
</div>

<br clear="both" />
<div>
<s:form action="CargoAllocationAction" enctype="multipart/form-data" method="POST">
<table>
<tr>
<td>Cargo Name:</td><td><s:textfield name="bean.cargo" />
<s:hidden name="bean.cargo_cd" /><s:hidden name="bean.ia_ea_no" /><s:hidden name="bean.item_no" />
<input type=hidden name='FromDate' value='<%=request.getParameter("FromDate")%>'>
<input type=hidden name='ToDate' value='<%=request.getParameter("ToDate")%>'>
</td>
<td>Cargo Area:</td><td>
<s:textfield name="bean.area" size="10" /> Sq.Mt.</td>
<td>Allocated Area:</td><td><input id=allocated value='0' size='10'> Sq.Mt.</td>
<td><input type=button value='Submit' onclick="saveData()"></td>
</tr>
</table>
</s:form>

</div>

<div id=result style='width:700px;height:200px;border:1px solid;padding:10px;overflow:auto'></div>

</div><!-- End demo -->

<script>
var grid_data = <%=request.getAttribute("StoreDetails")%>;

data = convertGridDataToData(grid_data);
document.getElementById('result').innerHTML = allocate(data, document.getElementById('CargoAllocationAction_bean_area').value);
drawArea(grid_data);

function saveData(){
	var qty = parseInt(document.forms[0].elements['bean.area'].value);
	var pdata = new Array();
	for(var i=0;i<grid_data.length;i++){
		for(var j=0;j<grid_data[i][3].length;j++){
			if(grid_data[i][3][j][2]==2){
				var aqty = grid_data[i][3][j][0]*grid_data[i][3][j][1];
				if(aqty>=qty)aqty=qty;
				qty = qty - aqty;
				pdata[pdata.length] = [grid_data[i][3][j][3],aqty];
				if(qty==0)break;
			}
		}
		if(qty==0)break;
	}
	if(pdata.length==0)return;
	var sendData = "";
	for(var i=0;i<pdata.length;i++){
		sendData += "#" + pdata[i][0]+":"+pdata[i][1];
	}
	sendData = sendData.substring(1);
	
	//alert(sendData);
	//return;
	/*:p_cargo_cd
	:p_IA_EA_NO
	:p_item_no
	:p_warehouse_id
	POSITION_ID,QTY
	*/

	$.post("CargoAllocationAction.action", {task: "updatePlanned", data: sendData, 
		cargo_cd: document.forms[0].elements['bean.cargo_cd'].value,
		ia_ea_no: document.forms[0].elements['bean.ia_ea_no'].value,
		item_no: document.forms[0].elements['bean.item_no'].value,
		fromDate: document.forms[0].elements['FromDate'].value,
		toDate: document.forms[0].elements['ToDate'].value
		},
		function(data) {
			     alert(data);
			     return;						     
		}
	);
	
	
	
}

</script>


</body>
</html>