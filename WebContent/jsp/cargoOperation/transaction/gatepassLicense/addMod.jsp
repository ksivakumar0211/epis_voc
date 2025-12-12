<%@ page import="static controller.util.HtmlUtil.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<jsp:include page="/jsp/common/include.jsp" />
</head>

<%-- <script>var gateLoc = '<%=request.getSession().getAttribute("locParam")==null?request.getParameter("param"):(String)request.getSession().getAttribute("locParam")%>';</script> --%>

<body>
<jsp:include page="/jsp/common/header_min.jsp" />

<%
java.util.HashMap<String,String> locMap = new java.util.HashMap<String,String>();
locMap.put("GG", "Green Gatepass Section");
locMap.put("CP", "Checkpost Pass Section");
locMap.put("CT", "Container Pass Section");
locMap.put("VP", "Visitor Pass Section");
locMap.put("ZB", "Zone B Pass Section");
//String locaction = request.getParameter("param");
String locaction = request.getSession().getAttribute("locParam")==null?request.getParameter("param"):(String)request.getSession().getAttribute("locParam");
String locationDesc = locMap.get(locaction); 
%>

<form id=frm >

<input type=hidden name=location value='<%=locaction%>'>
<input type="hidden" name="in_out" >
<input type="hidden" name="category" >
<input type="hidden" name="passrate_code" >
<input type="hidden" name="period" >
<input type="hidden" name="gatepass_no" >


	 
<table style="margin:0px 10px;">
<tr>
	<%=textfieldHTML("Location", "locationDesc", null, "width:170px;", "width:300px") %>
	<%=textfieldHTML("Shift", "shift_code", "80", "width:150px;", "width:300px") %>
</tr>
<tr>
	<%=textfieldHTML("Gatepass Date Time", "cfs_date", null, null, null) %>
	<td></td><td></td>
</tr>

<tr>
	<%=selectfieldHTML("Chargable", "chargable", "Y,Yes,N,No", null, null) %>
	<%=selectfieldHTML("Zone", "zone_id", "ZONE/1,A,ZONE/2,B", null, null) %>
</tr>


<tr>
	<%=textfieldHTML("In/Out", "rateVwBean.in_out_desc", null, null, null) %>
	<%=textfieldHTML("Category", "rateVwBean.category_desc", null, null, null) %>
</tr>

<tr>
	<%=textfieldWithLovHTML("Pass Rate Code", "rateVwBean.pass_description", "225", "controller.cargoOperation.transaction.gatepassLicense.GatePassDAO,getRateLOV#"+
			"rateVwBean.pass_description,rateVwBean.pass_period_desc,rate,"+
			"rateVwBean.in_out_desc,rateVwBean.category_desc,period,passrate_code,in_out,category", null, null) %>
	<%=textfieldHTML("Period", "rateVwBean.pass_period_desc", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("Vehicle No.", "vehicle_pvt_equip", null, null, null) %>
	<%=textfieldHTML("No. of Person", "no_of_person", "120", null, null) %>
</tr>

<tr>
	<%=textfieldHTML("Valid From", "valid_from", "140", null, "color: red;#(dd-mm-yyyy hh:mi)") %>
	<%=textfieldHTML("Number of Days", "no_days", "120", null, null) %>
</tr>

<tr>
	<%=textfieldHTML("Valid Upto", "valid_to",  "140", null, "color: red;#(dd-mm-yyyy hh:mi)") %>
	<%=textfieldHTML("Purpose", "purpose", null, null, null) %>
</tr>

<tr>
	<%=textfieldHTML("Person Name", "person_name", null, null, null) %>
	<%=textfieldHTML("Rate", "rate", "150", null, null) %>
</tr>


<tr>
	<%=textfieldWithLovHTML("Agent", "agentNameDesc", "150", 
			"controller.cargoOperation.transaction.gatepassLicense.GatePassDAO,getAgentLOV#"+
			"agentNameDesc,agent_cd,agentCategory#"+
			"<input name='agent_cd' size='8'><input name='agentCategory' size='2'>", null, null) %>
	<%=textfieldHTML("Place of Operation", "place_of_operation", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("Amount", "amount", "150", null, null) %>
	<%=selectfieldHTML("Mode of Payment", "mode_of_payment", "C,Cash,P,PCS", null, null) %>
</tr>

<tr>
	<%-- <%=textfieldHTML("Service Tax Amount", "st_amount", "150", null, null) %> --%>
	<%=textfieldHTML("GST Amount", "st_amount", "150", null, null) %>
</tr>
<tr>
	<%=textfieldHTML("Total Amount", "tot_amount", "150", null, null) %>
</tr>


</table>


<table align="right"> <tr><td><br></td><td align="right">
<a title="Back to Gatepass Show" href="GatepassLicenseAction.action?task=show">Back to Gatepass Show</a>
</td></tr></table>


<table style="width:100%;text-align:center;"><tr><td>
<input type="button" value="Save" class="button_example" onclick="save()" >
<input type="button" value="Clear" class="button_example" onclick="init()"  >
</td></tr></table>

</form>

<table class="gridtable" width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td>
<table width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td class="tableTitle" align="left">Last Gatepass :</td></tr>
</tbody></table>
</td></tr>
</tbody></table>

<table id=gate_tbl style="width:100%;padding:0px;font-size:12px;"><tr style=";background-color:#93AED2">
<th style="border:1px solid gray;padding:0px;font:10px;">Gatepass No</th>
<th style="border:1px solid gray;padding:0px;">Gatepass Date Time</th>
<th style="border:1px solid gray;padding:0px;">Vehicle No</th>
<th style="border:1px solid gray;padding:0px;">Pass Rate Code</th>
<th style="border:1px solid gray;padding:0px;">Rate</th>
<th style="border:1px solid gray;padding:0px;">Valid From</th>
<th style="border:1px solid gray;padding:0px;">Valid To</th>
<th style="border:1px solid gray;padding:0px;">Tot.Amt.</th>
<th style="border:1px solid gray;padding:0px;">Location</th>
</tr></table>

<script>

var daoClass = 'controller.cargoOperation.transaction.gatepassLicense.GatePassDAO';
var serviceCalData = null;

check_date_input('frm','valid_from,valid_to',16);

setInterval(function(){setTimeInit();},1000);

function setTimeInit(){
	var elems = document.forms[0].elements;
	elems['cfs_date'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	elems['shift_code'].value=	getShift('cfs_date');
}

function init(){
	
	setTimeInit();
	
	makeMandatory('rateVwBean.pass_description,valid_from', true);
	makeReadonly('locationDesc,shift_code,cfs_date,amount,st_amount,tot_amount,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_period_desc,agent_cd,agentCategory', true);
	var elems = document.forms[0].elements;
	elems['locationDesc'].value='<%=locationDesc%>';
	elems['valid_from'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	
	//prosenjit added on 18.11.2013.
	elems["rate"].style.textAlign='right';
	elems["amount"].style.fontWeight='bold';elems["amount"].style.color='red';elems["amount"].style.textAlign='right';
	elems["st_amount"].style.fontWeight='bold';elems["st_amount"].style.color='red';elems["st_amount"].style.textAlign='right';
	elems["tot_amount"].style.fontWeight='bold';elems["tot_amount"].style.color='red';elems["tot_amount"].style.textAlign='right';

	clear_form_elements('gatepass_no,chargable,zone_id,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_description,rateVwBean.pass_period_desc,'+
			'vehicle_pvt_equip,no_of_person,valid_to,purpose,person_name,rate,agentNameDesc,agent_cd,agentCategory,place_of_operation,amount,mode_of_payment,st_amount,tot_amount,no_days');

	if(serviceCalData==null){
		$.ajax({ type: 'POST', data: {ClassName: daoClass, MethodName:"getServiceTaxDetails" }, url: context_path+'/DataServiceAction',
		    success: function(data) {
		    	var d = $.parseJSON(data);
		    	serviceCalData = d[0]; 
		    }
		});
	}
	
	setTimeout(function(){elems['rateVwBean.pass_description'].focus();},100);
	

}



function calServiceTax(f_base_amount){
    
	try{
		
		 var l_only_service_tax = serviceCalData[0];
		 var l_edu_cess_st = serviceCalData[1];
		 var l_higher_edu_cess_st = serviceCalData[2];
		 var l_tds_pct = serviceCalData[3];

		var v_wrate=Math.ceil(f_base_amount);
	    
		l_only_service_tax_amt = (v_wrate * (l_only_service_tax/100));
		if(l_only_service_tax_amt < 1)
	  		l_only_service_tax_amt=1;
		else
	  		l_only_service_tax_amt=Math.round(l_only_service_tax_amt);

		l_ref_assess_edu_cess   = (l_only_service_tax_amt * l_edu_cess_st)/100;
		if(l_ref_assess_edu_cess < 1)
	   		l_ref_assess_edu_cess=1;
		else
	  		l_ref_assess_edu_cess=Math.round(l_ref_assess_edu_cess);

		l_ref_assess_h_edu_cess = (l_only_service_tax_amt * l_higher_edu_cess_st)/100;
		if(l_ref_assess_h_edu_cess < 1)
	 		l_ref_assess_h_edu_cess =1;
		else
	 		l_ref_assess_h_edu_cess =Math.round(l_ref_assess_h_edu_cess);


		//added by suamn
		if(v_wrate>0){
			if(l_only_service_tax_amt < 1)
				l_only_service_tax_amt=1;
			if(l_ref_assess_edu_cess < 1)
				l_ref_assess_edu_cess=1;
			if(l_ref_assess_h_edu_cess < 1)
				l_ref_assess_h_edu_cess=1;
		} 

		v_service_tax_amt =Math.round(((l_only_service_tax_amt+l_ref_assess_edu_cess+l_ref_assess_h_edu_cess)));
		v_tds_amount      =Math.round((((v_wrate+v_service_tax_amt) * l_tds_pct)/100));

		//v_tot_amt:=(v_wrate+v_service_tax_amt)-v_tds_amount;
		v_tot_amt=(v_wrate+v_service_tax_amt);

		//--return  v_tot_amt;
		return v_service_tax_amt;
	}
	catch(e){
		return 0;		
	}
}


function chk_vec_len(elem){
	if(elem.value.length>10)return "Maximum Length is 10";
}



function afterDateTimePicker(fld){
	
	amountCalOnBlur(document.forms[0].elements[fld]);
}

function afterLookup(lookupID){
	
	var elems = document.forms[0].elements;
	
	var validFrom = elems["valid_from"];
	var validTo = elems["valid_to"];
	var day = elems["no_days"];
	
	//setTabIndex('vehicle_pvt_equip,no_of_person,no_days',5);
	
	makeReadonly('no_of_person,vehicle_pvt_equip', false);
	
	if(elems["category"].value=='I'){elems["vehicle_pvt_equip"].value='';makeMandatory('vehicle_pvt_equip', false);makeReadonly('vehicle_pvt_equip', true); makeMandatory('agentNameDesc', false);elems['no_of_person'].focus();}
	//added by prosenjit on 14th Nov,2013
	else if(elems["category"].value=='E'){makeMandatory('agentNameDesc', true);makeMandatory('vehicle_pvt_equip', true);elems['vehicle_pvt_equip'].focus();}
	else {makeMandatory('agentNameDesc', false);makeMandatory('vehicle_pvt_equip', true);elems['vehicle_pvt_equip'].focus();}
	
	//if(elems["mode_of_payment"].value=='P'){makeMandatory('agentNameDesc', true);}
	
	if(elems["passrate_code"].value=='1IVP'){elems["no_of_person"].value=1;makeReadonly('no_of_person', true);}
	if(elems["passrate_code"].value=='2IVP'){elems["no_of_person"].value=2;makeReadonly('no_of_person', true);}
	
	//added by prosenjit on 22Nov, 2013.
	if(elems["passrate_code"].value=='LVPO'||elems["passrate_code"].value=='TPPI'||elems["passrate_code"].value=='TPM'||elems["passrate_code"].value=='TPF')
	{elems["vehicle_pvt_equip"].value='';makeMandatory('vehicle_pvt_equip', false);makeReadonly('vehicle_pvt_equip', false);}
	//added by prosenjit on 25Nov, 2013.
	if(elems["mode_of_payment"].value=='P'){makeMandatory('agentNameDesc', true);}
		
	
	var period = elems["period"].value;
	if(period=='A')day.value = 365;
	if(period=='M')day.value = 30;
	if(period=='W')day.value = 7;
	validTo.value = stringToDate( validFrom.value ).add({ days: parseInt(day.value,10)-1, minutes: 59, hours: 23 }).toString("dd-MM-yyyy HH:mm");
	
	amountCalOnBlur();
}


function amountCalOnBlur(fld){
	
	var elems = document.forms[0].elements;

	var person =  elems["no_of_person"];
	if(isNaN(person.value) || person.value=='' || person.value.indexOf('.')>=0 || person.value.indexOf('-')>=0 || person.value==0)person.value=1;
	
	var day = elems["no_days"];
	if(isNaN(day.value) || day.value=='' || day.value.indexOf('.')>=0 || day.value.indexOf('-')>=0 || day.value==0)day.value=1;
	
	
	var validFrom = elems["valid_from"];
	var validTo = elems["valid_to"];
	
	var period = elems["period"].value;
	

	if(fld!=null && (fld.name==validFrom.name || fld.name==validTo.name)){
		if( validTo.value=='' || (stringToDate( validFrom.value ).getTime() > stringToDate( validTo.value ).getTime()) )validTo.value =  new Date(stringToDate( validFrom.value )).add({ minutes: 59, hours: 23 }).toString("dd-MM-yyyy HH:mm"); 
		day.value = Math.ceil( (stringToDate( validTo.value ).getTime() - stringToDate( validFrom.value ).getTime())/(1000*60*60*24) );
	}

	if(period=='A' && parseInt(day.value,10)>365){
		alert('Number of Days should not exceed 365 days.');
		day.value = 365;
	}
	if(period=='M' && parseInt(day.value,10)>30){
		alert('Number of Days should not exceed 30 days.');
		day.value = 30;
	}
	if(period=='W' && parseInt(day.value,10)>7){
		alert('Number of Days should not exceed 7 days.');
		day.value = 7;
	}
	validTo.value = stringToDate( validFrom.value ).add({ days: parseInt(day.value,10)-1, minutes: 59, hours: 23 }).toString("dd-MM-yyyy HH:mm");
	
	var calDays = 1;
	if(period=='D')calDays = parseInt(day.value,10);
	
	if(elems["category"].value=='I')	
		elems["amount"].value = Math.ceil( parseFloat(elems["rate"].value) * (parseInt(person.value,10)==0?1:parseInt(person.value,10)) * calDays );
	else
		elems["amount"].value = Math.ceil( parseFloat(elems["rate"].value) * calDays);
	
	if(isNaN(elems["amount"].value))elems["amount"].value=0;	
	 
	if('VBF,NSVP,FVP,BP,SVP'.indexOf(elems["passrate_code"].value)>=0)elems["st_amount"].value = 0;
	else elems["st_amount"].value = calServiceTax( parseInt(elems["amount"].value,10) );
	
	elems["tot_amount"].value = parseInt(elems["amount"].value,10) + parseInt(elems["st_amount"].value,10);
	
	var charge = elems["chargable"].value;
	if(charge=='N'){
		elems["amount"].value = '0';
		elems["st_amount"].value = '0';
		elems["tot_amount"].value = '0';
	}
}



function save(){
	
	amountCalOnBlur();
	
	var valid = validateFields('rateVwBean.pass_description#R');
	
	if(!valid)return;
	
	var elems = document.forms[0].elements;
	if(elems["category"].value=='I')valid = validateFields('no_of_person#R#P#I#Z,no_days#R#P#I#Z');
	else valid = validateFields('vehicle_pvt_equip#R#F chk_vec_len,no_days#R#P#I#Z');
	
	if(!valid)return;
	
	if(elems["mode_of_payment"].value=='P'||elems["category"].value=='E')
		valid = validateFields('agentNameDesc#R');		//Added by prosenjit on 14th Nov,2013.
	
	if(!valid)return;

	$.ajax({
	      type: 'POST',
	      data: {ClassName: daoClass, MethodName:"save", Params:$('#frm').serialize() },
	      url: context_path+'/DataServiceAction',
	      success: function(data) {
	    	 var msg = "Gatepass Added Successfully. &nbsp;&nbsp;&nbsp;&nbsp;Gatepass Number - <b><font color='navy'>"+data+"</font></b>";
	    	 document.getElementById('msg').innerHTML = msg;
	    	 document.forms[0].elements['gatepass_no'].value = data;
    		 addRow('gate_tbl', $('#frm').serializeObject(), 'gatepass_no,cfs_date,vehicle_pvt_equip,passrate_code,rate,valid_from,valid_to,tot_amount,locationDesc',1,3,'GatepassLicenseAction.action,edit');
    		 getPrint();
    		 init();
	      }
  });
}


function getPrint(){
	
	var elems = document.forms[0].elements;
	prn_script = 
		cA+bS+'\nVOC PORT TRUST'+bE+'\n'+
		//'Green Gatepass Section\n\n'+bS + dS + elems["rateVwBean.in_out_desc"].value + dE + bE + '\n' +lA+
		// location added by prosenjit.
		elems["locationDesc"].value+'\n\n'+bS + dS + elems["rateVwBean.in_out_desc"].value + dE + bE + '\n' +lA+
		'Pass No:         '+bS+ elems["gatepass_no"].value +bE + '\n' +
		'Date:            '+bS+ elems["cfs_date"].value +bE + '\n' +
		'Agent:           '+ elems["agentNameDesc"].value + '\n' +
		(elems["person_name"].value==''?'':'Name:            '+ elems["person_name"].value +'\n') +
		(elems["vehicle_pvt_equip"].value==''?'':'\nVehicle No:      '+BS+ elems["vehicle_pvt_equip"].value +BE+ '\n') +
		(elems["no_of_person"].value=='0'?'':'Persons:         '+  pad(elems["no_of_person"].value, 7, ' ') +'\n') +
		'Rate(Rs):        '+ pad(   parseFloat(elems["rate"].value).toFixed(2) , 10, ' ') + '\n' +
		'Amount(Rs):      '+ pad(elems["amount"].value+'.00', 10, ' ') + '\n' +
		//'Service Tax(Rs): '+ pad(elems["st_amount"].value+'.00', 10, ' ') + '\n' +
		'GST(Rs):         '+ pad(elems["st_amount"].value+'.00', 10, ' ') + '\n' +
		'Total Amount(Rs):'+ pad(elems["tot_amount"].value+'.00', 10, ' ') + '\n' +
		'Valid From:      '+bS+elems["valid_from"].value+bE + '\n' +'Valid Till:      '+bS+elems["valid_to"].value+bE + '\n' +
		'Print Time:      '+ current_datetime.toString("dd-MM-yyyy HH:mm:ss") + '\n\n\n\n' +
		'Org.                 Supervisor/ODC\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n';
	submitToLocalPrintService(prn_script);
	//console.log(prn_script);
}

$(document).ready(function(){
	
	init();
	
	setAutoComplete(daoClass+',getRateLOV','rateVwBean.pass_description,rateVwBean.pass_period_desc,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,period,passrate_code,in_out,category',1);
	setAutoComplete(daoClass+',getAgentLOV','agentNameDesc,agent_cd,agentCategory',1);
	
	$('[name="no_days"]', '#frm').blur(function() {	amountCalOnBlur(this); });
	$('[name="no_of_person"]', '#frm').blur(function() {	amountCalOnBlur(); });
	$('[name="chargable"]', '#frm').change(function() {	amountCalOnBlur(); });
	
	//added by prosenjit on 14th Nov, 2013.
	$('[name="mode_of_payment"]', '#frm').change(function() 
		{ 
			//alert(document.forms[0].elements["category"].value);
			makeMandatory('agentNameDesc', (this.value=='P'||document.forms[0].elements["category"].value=='E'?true:false) ); 
		});
	
	//$('[name="vehicle_pvt_equip"]', '#frm').keypress(function(event) {	if(event.which==13)save(); });
	//$('[name="vehicle_pvt_equip"]', '#frm').keyup(function() {	this.value=this.value.toUpperCase(); });
	
	$('[name="vehicle_pvt_equip"]', '#frm').keyup(function(event) 
		{	
			this.value = this.value.toUpperCase();
			if(event.which==13)save();
		});
	
	
	$('[name="no_of_person"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	$('[name="no_days"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	

	showToolTip('frm','locationDesc,rateVwBean.pass_description,agentNameDesc');
	
});

</script>

<jsp:include page="/jsp/common/footer_min.jsp"  />

</body>
</html>