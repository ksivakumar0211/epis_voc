<%@ page import="static controller.util.HtmlUtil.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<jsp:include page="/jsp/common/include.jsp" />
</head>

<body>
<jsp:include page="/jsp/common/header_min.jsp" />

<form id=frm >

<input type="hidden" name="chit_no" >
<input type="hidden" name="to_loc_id" >
<input type="hidden" name="from_loc_id" >

<input type="hidden" name="party_cd" >
<input type="hidden" name="dummy" >
<input type="hidden" name="trn_shp_port" >
<input type="hidden" name="cargo_code" >

<input type="hidden" name="container_size" >
<input type="hidden" name="loading_status" >




	 
<table style="margin:0px 10px;">
<tr>
	<%=textfieldHTML("Out Time", "gate_out_dt_time", null, "width:150px;", "width:300px") %>
	<td></td><td></td>
</tr>
<tr>
	<%=textfieldHTML("Vehicle No", "vehicle_no", null, null, null) %>
	<%=selectfieldHTML("Imp/Exp/Trans", "imp_exp_trns", "I,Import", null, null) %>
</tr>

<tr>
	<%=textfieldWithLovHTML("From Location", "fromLocationName", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getLocationLOV#toLocationName,to_loc_id", null, null)%>
	<%=textfieldHTML("To Location", "toLocationName", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("BE/SB No", "boe_no", null, null, null) %>
	<%=textfieldWithLovHTML("CH Agent Name", "party_name", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getCHAgentLOV#party_name,party_cd", null, null)%>
</tr>

<tr>
	<%=textfieldWithLovHTML("Vessel Name", "vessel_name", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getVesselLOV#vessel_name,vessel_no,voyage_number", null, null)%>
	<%=textfieldHTML("Vessel No", "vessel_no", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("Voyage Number", "voyage_number", null, null, null) %>
	<%=textfieldWithLovHTML("Consignee", "shipper", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getShipperLOV#shipper,dummy", null, null)%>
</tr>

<tr>
	<%=textfieldHTML("Local Origin", "local_origin",  null, null, null) %>
	<%=textfieldWithLovHTML("Port Of Destination", "port_nm", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getPortLOV#port_nm,trn_shp_port", null, null)%>
</tr>

<tr>
	<%=selectfieldHTML("Weighment", "weighment_flag", "N,No,Y,Yes", null, null) %>
	<%=selectfieldHTML("Security Wall", "security_wall", "I,Inside", null, null) %>
</tr>

<tr>
	<%=selectfieldHTML("Gate In Through", "gate_in_through", "Road,By Road,Rail,By Rail", null, null) %>
	<td></td><td></td>
</tr>

</table>



<table style="border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%;background-color: #F5FBFB;">
<tbody><tr background="/epis_voc/image/them_1/header_shed2.bmp" style="border-width: 1px; border-style: solid; border-color: #33CCFF;width:99% ;background-color: blue;">
<td width="150"><font color="blue" size="2" class="welcomeText"><b> Container :</b></font></td></tr><tr><td>

<table style="margin:0px 5px;">
<tr>
	<%=textfieldHTML("Container No", "container_no", null, "width:170px;", "width:300px;") %>
	<%=selectfieldHTML("Container Status", "lstat", "20#Load,20 Feet Load,20#Empty,20 Feet Empty,40#Load,40 Feet Load,40#Empty,40 Feet Empty,Above 40#Load,Above 40 Feet Load,Above 40#Empty,Above 40 Feet Empty", "width:150px;", "width:300px;") %>
</tr>


<tr>
	<%=textfieldWithLovHTML("Cargo", "cargoDesc", "250", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getCargoLOV#cargoDesc,cargo_code", null, null)%>
	<%=selectfieldHTML("Voyage", "foreign_coastal_flag", "F,Foreign,C,Coastal", null, null) %>
</tr>
<tr>
	<%=textfieldHTML("Packages", "bags", null, null, null) %>
	<%=textfieldHTML("Quantity (In MT)", "quantity", null, null, null) %>
</tr>
<tr>
	<%=textfieldWithLovHTML("Liner", "sical_line_name", "150", "controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO,getLinerLOV#sical_line_name,sical_line_code#<input name='sical_line_code' size='5'>", null, null)%>
	<%=textfieldHTML("EIR", "eir", null, null, null) %>
</tr>
<tr>
	<%=selectfieldHTML("ICD/CFS/FCS", "icd_cfs_fsc_none", "C,CFS,I,ICD,F,FCS,N,None", null, null) %>
	<%=selectfieldHTML("Hazardous", "hazardous", "N,No,Y,Yes", null, null) %>
</tr>
<tr>
	<%=selectfieldHTML("Customs Examination", "customs_examinations", "Y,Yes,N,No", null, null) %>
	<%=selectfieldHTML("Shut Out", "shut_out", "N,No,Y,Yes", null, null) %>
</tr>
</table>

</td></tr></tbody></table>
	

<table style="width:100%;text-align:center;"><tr><td>
<input name=save_btn type="button" value="Save" class="button_example" onclick="save()" >
</td></tr></table>

</form>

<table class="gridtable" width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td>
<table width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td class="tableTitle" align="left">Last Gate In Container :</td></tr>
</tbody></table>
</td></tr>
</tbody></table>

<table id=gate_tbl style="width:100%;padding:0px;font-size:12px;"><tr style=";background-color:#93AED2">
<th style="border:1px solid gray;padding:0px;font:10px;">Chit No</th>
<th style="border:1px solid gray;padding:0px;">Out Time (dd-mm-yyyy hh:mi)</th>
<th style="border:1px solid gray;padding:0px;">Container No</th>
<th style="border:1px solid gray;padding:0px;">Agent</th>
<th style="border:1px solid gray;padding:0px;">EIR</th>
<th style="border:1px solid gray;padding:0px;">Vessel No</th>
<th style="border:1px solid gray;padding:0px;">Container Status</th>
<th style="border:1px solid gray;padding:0px;">Container Size</th>
<th style="border:1px solid gray;padding:0px;">Voyage</th>
</tr></table>


<script>

var daoClass = 'controller.containerOperations.transaction.containerGateOut.ContainerGateOutDAO';
var elems = document.forms[0].elements;

setInterval(function(){setTimeInit();},1000);

elems['fromLocationName'].value='TCT(PSA CONTAINER BERTH VII)';
elems['from_loc_id'].value='LOC/37';
elems['toLocationName'].value='Gate Out';
elems['to_loc_id'].value='LOC/11';

function setTimeInit(){
	elems['gate_out_dt_time'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
}

function init(){
	
	makeMandatory('vehicle_no,party_name,container_no,quantity,sical_line_name,eir', true);
	makeReadonly('gate_out_dt_time,vessel_no,voyage_number,sical_line_code,toLocationName', true);
	elems = document.forms[0].elements;
	elems['gate_out_dt_time'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	
	elems['quantity'].value = 0;
	elems['eir'].value = 0;
	
	setTabIndex('vehicle_no,party_name,vessel_name,container_no,lstat',1);
	setTabIndex('cargoDesc,bags,quantity,sical_line_name,save_btn',10);
	
	loadChange(elems['lstat']);

	setTimeout(function(){elems['vehicle_no'].focus();},100);

}

function checkQty(elem){
	if(parseFloat(elem.value)>=100)return "Should be less than 100";
}

function loadChange(sel){
	
	if(sel.value.indexOf('Load')>=0){
		makeReadonly('cargoDesc,bags,quantity', false);
		setTabIndex('cargoDesc,bags,quantity,sical_line_name,save_btn',10);
		document.getElementById("lovbtn_cargoDesc").removeAttribute("disabled");
	}
	else{
		clear_form_elements('cargoDesc,bags,quantity');
		elems['bags'].value = 0;elems['quantity'].value = 0;
		makeReadonly('cargoDesc,bags,quantity', true);
		document.getElementById("lovbtn_cargoDesc").setAttribute("disabled", "disabled");
		setTabIndex('sical_line_name,save_btn,cargoDesc,bags,quantity',10);
	}

}

function save(){
	
	if(!validateFields('vehicle_no#R,party_name#R,container_no#R#M 11,quantity#R#D 9 2#F checkQty,sical_line_name#R,eir#R#P#I'))return;
	
	elems['loading_status'].value = elems['lstat'].value.split('#')[1];
	elems['container_size'].value = elems['lstat'].value.split('#')[0];
    
	$.ajax({
	      type: 'POST',
	      data: {ClassName: daoClass, MethodName:"save", Params:$('#frm').serialize() },
	      url: context_path+'/DataServiceAction',
	      success: function(data) {
	    	 if(data.indexOf('ERROR:')==0){
	    		 document.getElementById('msg').innerHTML = "<font color='red'>"+data+"</font>";
	    		 if(data.indexOf('Invalid Container No Format')==8)setTimeout(function(){elems['container_no'].focus();},100);
	    	 }
	    	 else{
		    	 var msg = "Record Added Successfully. &nbsp;&nbsp;&nbsp;&nbsp;Chit Number - <b><font color='navy'>"+data+"</font></b>";
		    	 document.getElementById('msg').innerHTML = msg;
		    	 document.forms[0].elements['chit_no'].value = data;
	    		 addRow('gate_tbl', $('#frm').serializeObject(), 'chit_no,gate_out_dt_time,container_no,party_name,eir,vessel_no,loading_status,container_size,voyage_number',1,1,'ContainerGateInAction.action,edit');
	    		 elems['container_no'].value = ''; 
	    		 setTimeout(function(){elems['vehicle_no'].focus();},100);
	    	 }
	      }
  });
}


$(document).ready(function(){
	
	init();
	
	setAutoComplete(daoClass+',getCHAgentLOV','party_name,party_cd',1);
	setAutoComplete(daoClass+',getPortLOV','port_nm,trn_shp_port',1);
	setAutoComplete(daoClass+',getShipperLOV','shipper,dummy',1);
	setAutoComplete(daoClass+',getCargoLOV','cargoDesc,cargo_code',1);
	setAutoComplete(daoClass+',getLocationLOV','toLocationName,to_loc_id',1);
	setAutoComplete(daoClass+',getLinerLOV','sical_line_name,sical_line_code',1);
	
	setAutoComplete(daoClass+',getVesselLOV','vessel_name,vessel_no,voyage_number',1, null, false);
	
	
	$('[name="vehicle_no"]', '#frm').blur(function() {	this.value=this.value.toUpperCase(); });
	
	$('[name="lstat"]', '#frm').change(function() { loadChange(this); });
	
	$('[name="container_no"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	$('[name="sical_line_name"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	
});

</script>

<jsp:include page="/jsp/common/footer_min.jsp"  />

</body>
</html>