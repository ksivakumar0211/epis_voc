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

<input type="hidden" name="party_cd" >
<input type="hidden" name="dummy" ><input type="hidden" name="eir_dummy" >
<input type="hidden" name="trn_shp_port" >
<input type="hidden" name="cargo_codex" >

<input type="hidden" name="container_size" >
<input type="hidden" name="loading_status" >




	 
<table style="margin:0px 10px;">
<tr>
	<%=textfieldHTML("EIR", "eir", null, "width:170px;", "width:300px") %>
	<%=textfieldHTML("In Time", "gate_in_date_time", null, "width:150px;", "width:300px") %>
</tr>
<tr>
	<%=textfieldHTML("Vehicle No", "vehicle_no", null, null, null) %>
	<%=selectfieldHTML("Imp/Exp/Trans", "imp_exp_trns", "E,Export", null, null) %>
</tr>

<tr>
	<%=selectfieldHTML("From Location", "from_loc_id", "LOC/61,Blue Gate In (Admission),LOC/10,Green Gate In (Admission),LOC/99,Yellow Gate In (Admission)", null, null) %>
	<%=textfieldWithLovHTML("To Location", "toLocationName", "250", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getLocationLOV#toLocationName,to_loc_id", null, null)%>
</tr>


<tr>
	<%=textfieldHTML("BE/SB No", "boe_no", null, null, null) %>
	<%=textfieldWithLovHTML("CH Agent Name", "party_name", "250", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getCHAgentLOV#party_name,party_cd", null, null)%>
</tr>

<tr>
	<%=textfieldWithLovHTML("Vessel Name", "sical_vessel_name", "250","controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getVesselLOV#sical_vessel_name,vessel_no,sical_voyage_no", null, null) %>
	<%=textfieldHTML("Vessel No", "vessel_no", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("Voyage Number", "sical_voyage_no", null, null, null) %>
	<%=textfieldWithLovHTML("Shipper", "shipper", "250", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getShipperLOV#shipper,shipper_cd#<input type=hidden name='shipper_cd'>", null, null)%>
	
</tr>

<tr>
	<%=textfieldHTML("Local Origin", "local_origin",  null, null, null) %>
	<%=textfieldWithLovHTML("Port Of Destination", "port_nm", "250", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getPortLOV#port_nm,trn_shp_port", null, null)%>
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
	<%=textfieldWithLovHTML("Cargo", "cargo_code", "250", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getCargoLOV#cargo_code,cargo_code_cd#<input type=hidden name='cargo_code_cd'>", null, null)%>
	<%=selectfieldHTML("Voyage", "foreign_coastal_flag", "F,Foreign,C,Coastal", null, null) %>
</tr>
<tr>
	<%=textfieldHTML("Packages", "bags", null, null, null) %>
	<%=textfieldHTML("Quantity (In MT)", "quantity", null, null, null) %>
</tr>
<tr>
	<%=textfieldWithLovHTML("Liner", "sical_line_name", "150", "controller.containerOperations.transaction.containerGateIn.ContainerGateInDAO,getLinerLOV#sical_line_name,sap_line_cd#<input name='sap_line_cd' size='15'>", null, null)%>
	<td></td><td></td>
	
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
<th style="border:1px solid gray;padding:0px;">In Time (dd-mm-yyyy hh:mi)</th>
<th style="border:1px solid gray;padding:0px;">Container No</th>
<th style="border:1px solid gray;padding:0px;">Agent</th>
<th style="border:1px solid gray;padding:0px;">EIR</th>
<th style="border:1px solid gray;padding:0px;">Vessel No</th>
<th style="border:1px solid gray;padding:0px;">Container Status</th>
<th style="border:1px solid gray;padding:0px;">Container Size</th>
<th style="border:1px solid gray;padding:0px;">Voyage</th>
</tr></table>


<script>

var daoClass = 'controller.containerOperations.transaction.eirGateIn.EIRGateInDAO';
var elems = null;

setInterval(function(){setTimeInit();},1000);

document.forms[0].elements['toLocationName'].value='TCT(PSA CONTAINER BERTH VII)';
document.forms[0].elements['to_loc_id'].value='LOC/37';

function setTimeInit(){
	var elems = document.forms[0].elements;
	if(elems['chit_no'].value!='')return;
	elems['gate_in_date_time'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
}

function init(){
	
	makeMandatory('vehicle_no,party_name,container_no,cargo_code,quantity,sical_line_name,eir', true);
	makeReadonly('gate_in_date_time,vessel_no,sical_voyage_no,sap_line_cd', true);
	elems = document.forms[0].elements;
	elems['gate_in_date_time'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	
	elems['quantity'].value = 0;
	//elems['eir'].value = 0;
	
	setTabIndex('vehicle_no,party_name,sical_vessel_name,container_no,lstat',1);
	//setTabIndex('vehicle_no,party_name,container_no,lstat',1);
	setTabIndex('cargo_code,bags,quantity,sical_line_name,save_btn',10);

	setTimeout(function(){elems['eir'].focus();},100);

}

function checkQty(elem){
	//alert(elem);
	var msg = "Should be less than 100";
	if(!validateFields('quantity#N'))return;
	if(parseFloat(elem)>100){
	alert("Should be less than equal to 100");
	setTimeout(function(){elems['quantity'].focus();},100);
	}else{
		return true;
	}
	
}

function loadChange(sel){
	//alert(""+sel.value.indexOf('Load'));
	if(sel.value.indexOf('Load')>=0){
		makeReadonly('cargo_code,bags,quantity', false);
		setTabIndex('cargo_code,bags,quantity,sical_line_name,save_btn',10);
		makeMandatory('cargo_code', true);
		//if(!validateFields('cargo_code#R'))return;
		document.getElementById("lovbtn_cargo_code").removeAttribute("disabled");
	}
	else{
		//alert("Empty");
		setTabIndex('sical_line_name,save_btn,cargo_code,bags,quantity',10);
		clear_form_elements('cargo_code,bags,quantity');
		elems['bags'].value = 0;elems['quantity'].value = 0;
		makeReadonly('cargo_code,bags,quantity', true);
		makeMandatory('cargo_code,quantity', false);
		document.getElementById("lovbtn_cargo_code").setAttribute("disabled", "disabled");
		//setTabIndex('sical_line_name,save_btn,cargo_code,bags,quantity',10);
	}

}


function save(){
	
	if(!validateFields('eir#R,vehicle_no#R,party_name#R,container_no#R,quantity#R,sical_line_name#R'))return;
	
	elems['loading_status'].value = elems['lstat'].value.split('#')[1];
	elems['container_size'].value = elems['lstat'].value.split('#')[0];
	//alert("**"+elems['loading_status'].value);
	if(elems['loading_status'].value == "Load"){
		if(!validateFields('cargo_code#R'))return;
	}
	
	
	$.ajax({
	      type: 'POST',
	      data: {ClassName: daoClass, MethodName:"eirUpdate", Params:$('#frm').serialize() },
	      url: context_path+'/DataServiceAction',
	      success: function(data) {
	    	 if(data.indexOf('ERROR:')==0){
	    		 document.getElementById('msg').innerHTML = "<font color='red'>"+data+"</font>";
	    		 if(data.indexOf('Invalid Container No Format')==8)setTimeout(function(){elems['container_no'].focus();},100);
	    	 }
	    	 else{
	    		 var msg  = "";
	    		 if(data == 'null')
	    		 {msg = "This Container already entered through VOC Gate Today. " ; 
	    		 document.getElementById('msg').innerHTML = msg;
	    		 }else 
	    		 {msg = "Record Saved Successfully. &nbsp;&nbsp;&nbsp;&nbsp;Chit Number - <b><font color='navy'>"+data+"</font></b>";
	    		 
		    	 document.getElementById('msg').innerHTML = msg;
		    	 document.forms[0].elements['chit_no'].value = data;
	    		 addRow('gate_tbl', $('#frm').serializeObject(), 'chit_no,gate_in_date_time,container_no,party_name,eir,vessel_no,loading_status,container_size,sical_voyage_no',1,1,'EIRGateInAction,edit');
	    		 }
	    		 var attrib = 
	    				"eir,chit_no,vehicle_no,imp_exp_trns,from_loc_id,to_loc_id,toLocationName,party_cd,party_name,sical_vessel_name,vessel_no,sical_voyage_no,"+
	    				"shipper,trn_shp_port,port_nm,security_wall,gate_in_through,container_no,loading_status,container_size,cargo_code,"+
	    				"bags,quantity,sap_line_cd,sical_line_name,icd_cfs_fsc_none,hazardous,customs_examinations,shut_out";
	    		 
	    		 clear_form_elements(attrib);
	    		 document.forms[0].elements['lstat'].value='20#Load';
	    		 elems['eir'].focus();
	    	 }
	      }
  });
}

function edit(chit_no){
	elems['eir'].value='';
	elems['chit_no'].value = chit_no;
	populateDetail();
}

function populateDetail(){
	
	// eirDetail and attrib modified to make cargo null onblur eir //Nivedita 31rst Oct 2013
	var attrib = 
		"eir,chit_no,vehicle_no,imp_exp_trns,from_loc_id,to_loc_id,toLocationName,party_cd,party_name,sical_vessel_name,vessel_no,sical_voyage_no,"+
		"shipper,trn_shp_port,port_nm,security_wall,gate_in_through,container_no,loading_status,container_size,cargo_code,"+
		"bags,quantity,sap_line_cd,sical_line_name,icd_cfs_fsc_none,hazardous,customs_examinations,shut_out,gate_in_date_time";

	/*var attrib = 
			"eir,chit_no,vehicle_no,imp_exp_trns,from_loc_id,to_loc_id,toLocationName,party_cd,party_name,sical_vessel_name,vessel_no,sical_voyage_no,"+
			"shipper,trn_shp_port,port_nm,security_wall,gate_in_through,container_no,loading_status,container_size,"+
			"bags,quantity,sap_line_cd,sical_line_name,icd_cfs_fsc_none,hazardous,customs_examinations,shut_out,gate_in_date_time";*/
	
	var params =  elems['eir'].value!=''?elems['eir'].value:elems['chit_no'].value;
	
	clear_form_elements(attrib);
	
	document.forms[0].elements['toLocationName'].value='TCT(PSA CONTAINER BERTH VII)';
	document.forms[0].elements['to_loc_id'].value='LOC/37';
		
	elems['eir'].value=acPrevData;
	
	$.ajax({
	      type: 'POST',
	      data: {ClassName: daoClass, MethodName:"eirDetail", Params:params },
	      url: context_path+'/DataServiceAction',
	      success: function(data) {
	    	 if(data.indexOf('ERROR:')==0){
	    		 elems['cargo_code'].value = ''; // ADDED BY Nivedita
	    		 document.getElementById('msg').innerHTML = "<font color='red'>"+data+"</font>";
	    		 if(data.indexOf('Invalid Container No Format')==8)setTimeout(function(){elems['container_no'].focus();},100);
	    	 }
	    	 else{
	    		var d = $.parseJSON(data)[0];
	    		//alert("d : "+d);
	    		if(d==null){elems['vehicle_no'].focus();return;}
	    		else{//added By Nivedita to reset the tab index on condition 4.11.13 (starts)
	    			//alert("to be updated");
	    			//alert("d18 : "+d[18]);
	    			if(d[18] == 'Load'){
	    				//alert("chck 1 Load");
	    			//setTabIndex('vehicle_no,cargo_code,bags,quantity,sical_line_name,save_btn',10);
	    			
	    			makeReadonly('cargo_code,bags,quantity', false);
	    			makeMandatory('cargo_code', true);
	    			document.getElementById("lovbtn_cargo_code").removeAttribute("disabled");
	    			//elems['quantity'].value = '0';
	    			if(d[22] == null)
	    			d[22] = 0;  //d[22] for quantity
	    			setTabIndex('vehicle_no,cargo_code,save_btn,bags,quantity,sical_line_name',10);
					}else{
	    				//alert("chck 2 Empty");
	    				//setTabIndex('vehicle_no,sical_line_name,save_btn,cargo_code,bags,quantity',10);
		    			setTabIndex('vehicle_no,save_btn,cargo_code,bags,quantity',10);
		    			elems['bags'].value = 0;elems['quantity'].value = 0;
		    			makeReadonly('cargo_code,bags,quantity', true);
		    			makeMandatory('cargo_code,quantity', false);
		    			document.getElementById("lovbtn_cargo_code").setAttribute("disabled", "disabled");
	    			}
	    		}//added By Nivedita to reset the tab index on condition 4.11.13 (starts)
	    		var attribs = attrib.split(",");
	    		for(var i=0;i<attribs.length;i++){try{elems[attribs[i]].value=d[i];}catch(e){alert(e + ": " + attribs[i]);}}
	    		
	    		elems['lstat'].value = elems['container_size'].value+"#" + elems['loading_status'].value;
	    		elems['cargo_code'].value = ''; // ADDED BY Nivedita
	    		elems['vehicle_no'].focus();
	    	 }
	      }
	});
		
}


$(document).ready(function(){
	
	init();
	
	setAutoComplete(daoClass+',getPortLOV','port_nm,trn_shp_port',1);
	setAutoComplete(daoClass+',getShipperLOV','shipper,shipper_cd',1);
	setAutoComplete(daoClass+',getCargoLOV','cargo_code,cargo_code_cd',1);
	setAutoComplete(daoClass+',getLocationLOV','toLocationName,to_loc_id',1);
	setAutoComplete(daoClass+',getLinerLOV','sical_line_name,sap_line_cd',1);
	setAutoComplete(daoClass+',getEirLOV','eir,eir_dummy',1, null, false);
	setAutoComplete(daoClass+',getCHAgentLOV','party_name,party_cd',1);
	setAutoComplete(daoClass+',getVesselLOV','sical_vessel_name,vessel_no,sical_voyage_no',1);
	
	
	//setAutoComplete(daoClass+',getVesselLOV','vessel_name,vessel_no,voyage_number',1, null, false);
	
	
	$('[name="vehicle_no"]', '#frm').blur(function() {	this.value=this.value.toUpperCase(); });
	
	$('[name="lstat"]', '#frm').change(function() { loadChange(this); });
	$('[name="lstat"]', '#frm').keyup(function() { loadChange(this); });
	
	
	$('[name="container_no"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	$('[name="sical_line_name"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	
	$('[name="vehicle_no"]', '#frm').keyup(function(event) { 	if(event.which==13){this.value=this.value.toUpperCase();save();} });

	$('[name="eir"]', '#frm').blur(function() {	if(elems['eir'].value=='')elems['eir'].value=acPrevData; populateDetail(); });
	
	<%	if(request.getParameter("pk")!=null)out.print("elems['chit_no'].value = '"+request.getParameter("pk")+"';populateDetail();"); %>
	
	$('[name="shipper"]', '#frm').blur(function() { elems['shipper'].value=acPrevData; });
	
	$('[name="cargo_code"]', '#frm').blur(function() { elems['cargo_code'].value=acPrevData; });
	$('[name="cargo_code"]', '#frm').keyup(function(event) {if(event.which==13)save(); });
	
	$('[name="quantity"]', '#frm').blur(function() { checkQty(elems['quantity'].value); });
});

</script>

<jsp:include page="/jsp/common/footer_min.jsp"  />

</body>
</html>