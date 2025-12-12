<%@ page import="static controller.util.HtmlUtil.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<jsp:include page="/jsp/common/include.jsp" />
</head>
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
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
//String locationDesc = locMap.get(locaction); 
%>

<form id=frm >

<%-- <input type=hidden name=location value='<%=locaction%>'> --%>
<input type="hidden" name="in_out" >
<input type="hidden" name="category" >
<input type="hidden" name="passrate_code" >
<input type="hidden" name="period" >
<input type="hidden" name="gatepass_no" >
<!-- <input type="hidden" name="locationDesc" > -->
<input type="hidden" name="location" > <!-- added on 15.10.2014 -->

<!-- <input type="hidden" name="deposit_ac_no" > --><!-- auto LOV -->
<input type="hidden" name="agent_code" ><!-- auto LOV -->


	 
<table style="margin:0px 10px;">
<tr>
	<%-- <%=textfieldHTML("Location", "locationDesc", null, "width:170px;", "width:300px") %> --%>
	<%-- <%=selectfieldHTML("Location", "location", "GG,Green Gatepass Section,CP,Checkpost Pass Section,CT,Container Pass Section,ZB,Zone B Pass Section", null, "width:350px") %> --%>
	<%=textfieldHTML("Location", "locationDesc", null, "width:170px;", "width:300px") %>
	<%=textfieldHTML("Shift", "shift_code", "80", "width:150px;", "width:350px") %>
</tr>
<tr>
	<%=textfieldHTML("Gatepass&nbspDate&nbspTime", "cfs_date", null, null, null) %>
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
	<%=textfieldWithLovHTML("Pass&nbspRate&nbspCode", "rateVwBean.pass_description", "250", "controller.cargoOperation.transaction.gatepassLicense.AgentGatePassDAO,getRateLOV#rateVwBean.pass_description,rateVwBean.pass_period_desc,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,period,passrate_code,in_out,category", null, null) %>
	<%=textfieldHTML("Period", "rateVwBean.pass_period_desc", null, null, null) %>
</tr>


<tr>
	<%=textfieldHTML("Vehicle No.", "vehicle_pvt_equip", null, null, null) %>
	<%=textfieldHTML("No. of Person", "no_of_person", "80", "width:150px;", "width:300px") %>
</tr>

<tr>
	<%=textfieldHTML("Valid From", "valid_from", "140", null, "#(dd-mm-yyyy hh:mi)") %>
	<%=textfieldHTML("Number of Days", "no_days", "80", "width:150px;", "width:300px") %>
</tr>

<tr>
	<%=textfieldHTML("Valid Upto", "valid_to",  "140", null, "#(dd-mm-yyyy hh:mi)") %>
	<%=textfieldHTML("Purpose", "purpose", null, null, null) %>
</tr>

<tr>
	<%=textfieldHTML("Person Name", "person_name", null, null, null) %>
	<%=textfieldHTML("Rate", "rate", "100", null, null) %>
</tr>


<tr>
	<%-- <%=textfieldWithLovHTML("Agent", "agentNameDesc", "150", 
			"controller.cargoOperation.transaction.gatepassLicense.AgentGatePassDAO,getAgentLOV#"+
			"agentNameDesc,agent_cd,agentCategory#"+
			"<input name='agent_cd' size='8'><input name='agentCategory' size='2'>", null, null) %> --%>
	<%=textfieldHTML("Place&nbspof&nbspOperation", "place_of_operation", null, null, null) %>
	<%=textfieldHTML("Amount", "amount", "120", null, null) %>
</tr>

<tr>

	<%-- <%=textfieldHTML("Balance Amount", "bean.bal_deposit_amt", "120", null, null) %> --%>
	<td><g:Fieldlabel text="Balance Amount" isRequired="false" /></td>
	<td width="300">
	<s:textfield name="bean.bal_deposit_amt" size="20" maxlength="25" readonly="true" cssClass="readOnlyTextBox"/>
	</td>	
	<%=textfieldHTML("Service Tax Amount", "st_amount", "120", null, null) %>
	<%-- <%=textfieldHTML("Amount", "amount", "120", null, null) %> --%> 
	<%-- <%=selectfieldHTML("Mode of Payment", "mode_of_payment", "C,Cash,P,PCS", null, null) %>--%>
</tr> 

<tr>
	<%=textfieldHTML("Total Amount", "tot_amount", "120", null, null) %>
	<%-- <%=textfieldHTML("Service Tax Amount", "st_amount", "120", null, null) %> --%>
	<td></td><td></td>
</tr>
<%-- <tr>
	<%=textfieldHTML("Total Amount", "tot_amount", "120", null, null) %>
	 <%=textfieldWithLovHTML("Deposit Option", "trans_no", "170", "controller.cargoOperation.transaction.gatepassLicense.AgentGatePassDAO,getDepositAcLOV#"+
			"trans_no,deposit_ac_no,agent_code#"+
			"<input name='deposit_ac_no' size='15'>", null, null) %> 
</tr> --%>
<tr>
</table>

<table align="right"> <tr><td><br></td><td align="right">
<a title="Back to Agent Gatepass Collection Show" href="AgentGatepassCollectionAction.action?task=show">Back to Agent Gatepass Collection Show</a>
</td></tr></table>

<table style="width:100%;text-align:center;"><tr><td>
<input type="button" value="Save" class="button_example" onclick="save()" >
<input type="button" value="Clear" class="button_example" onclick="init()"  >
</td></tr></table>

</form>

<table class="gridtable" width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td>
<table width="100%" cellpadding="0" cellspacing="0">
<tbody><tr><td class="tableTitle" align="left">Last Agent Gatepass Collection :</td></tr>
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

var daoClass = 'controller.cargoOperation.transaction.gatepassLicense.AgentGatePassDAO';
var serviceCalData = null;

check_date_input('frm','valid_from,valid_to',16);

setInterval(function(){setTimeInit();},1000);

function setTimeInit(){
	var elems = document.forms[0].elements;
	elems['cfs_date'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	elems['shift_code'].value=	getShift('cfs_date');
	elems['locationDesc'].value= "Agent Pass Collection";
	elems['location'].value= "AP";
	
}

function init(){
	
	setTimeInit();
	
	//Commented by Soumita on 26-11-2014
	//makeMandatory('rateVwBean.pass_description,valid_from,trans_no', true);
	//Added by Soumita on 26-11-2014
	makeMandatory('rateVwBean.pass_description,valid_from', true);
	
	//makeReadonly('locationDesc,shift_code,cfs_date,amount,st_amount,tot_amount,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_period_desc,agent_cd,agentCategory', true);
	//makeReadonly('locationDesc,shift_code,cfs_date,valid_to,no_days,amount,st_amount,tot_amount,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_period_desc,agent_cd,agentCategory,deposit_ac_no', true);//Commented by Soumita on 26-11-2014
	makeReadonly('locationDesc,shift_code,cfs_date,valid_to,no_days,amount,st_amount,tot_amount,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_period_desc', true);//Added By Soumita on 26-11-2014
	var elems = document.forms[0].elements;
	
	elems['valid_from'].value=current_datetime.toString("dd-MM-yyyy HH:mm");
	
	/* clear_form_elements('gatepass_no,chargable,zone_id,rateVwBean.in_out_desc,rateVwBean.category_desc,rateVwBean.pass_description,rateVwBean.pass_period_desc,'+
			'vehicle_pvt_equip,no_of_person,valid_to,purpose,person_name,rate,agentNameDesc,agent_cd,agentCategory,place_of_operation,amount,mode_of_payment,st_amount,tot_amount,no_days,trans_no,deposit_ac_no'); */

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
	
	if(elems["category"].value=='I'){
		makeMandatory('vehicle_pvt_equip', false);
		makeReadonly('vehicle_pvt_equip', true); 
		elems['no_of_person'].focus();
		}
	else {
		makeMandatory('vehicle_pvt_equip', true);
		elems['vehicle_pvt_equip'].focus();
		}
	
	if(elems["passrate_code"].value=='1IVP'){
		elems["no_of_person"].value=1;
		makeReadonly('no_of_person', true);
		}
	if(elems["passrate_code"].value=='2IVP'){
		elems["no_of_person"].value=2;
		makeReadonly('no_of_person', true);}
	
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
	var valid=true;
	var elems = document.forms[0].elements;
	//Commented by Soumita on 26-11-2014
	/* if(document.forms[0].elements["mode_of_payment"].value=='C'){
			valid = validateFields('rateVwBean.pass_description#R,trans_no#R');
			valid = validateFields('rateVwBean.pass_description#R');
		}else if(document.forms[0].elements["mode_of_payment"].value=='P'){
			valid = validateFields('rateVwBean.pass_description#R,trans_no#R,agentNameDesc#R');
			valid = validateFields('rateVwBean.pass_description#R');			
		}*/
	  //if(!valid)return; 
		valid = validateFields('rateVwBean.pass_description#R');
			if(!valid)return; 		
	/*Commenting Ends : Soumita */
	else if(valid){
	if(elems["category"].value=='I')valid = validateFields('no_of_person#R#P#I#Z,no_days#R#P#I#Z');
	else valid = validateFields('vehicle_pvt_equip#R#F chk_vec_len,no_days#R#P#I#Z');
	
	if(!valid)return;
	
	} 
	//added by Prosen, 23-08-2013.
	/* if(elems["location"].value=='GG')elems["locationDesc"].value="Green Gatepass Section";
	else if(elems["location"].value=='CP')elems["locationDesc"].value="Checkpost Pass Section";
	else if(elems["location"].value=='CT')elems["locationDesc"].value="Container Pass Section";
	else if(elems["location"].value=='VP')elems["locationDesc"].value="Visitor Pass Section";
	else if(elems["location"].value=='ZB')elems["locationDesc"].value="Zone B Pass Section"; */
	
	/* Added By Soumita on 04-12-2014 */
	    	 var bal=document.forms[0].elements['bean.bal_deposit_amt'].value;
	    	 var tot_amt=document.forms[0].elements['tot_amount'].value;
	    	 if(parseFloat(tot_amt)>parseFloat(bal)){
	    	 	//var s = (parseInt(bal)-parseInt(tot_amt));
   		 	//elems['bean.bal_deposit_amt'].value=s; 
	    		 alert("Insufficient Balance");
	    		 return;
	    	 }
	    	 else {
	    		 var s = (parseFloat(bal)-parseFloat(tot_amt));
	    		 elems['bean.bal_deposit_amt'].value=s; 
	    		 //alert("Insufficient Balance");
	    	 
   /* Adding Ends : Soumita */
   
	$.ajax({
	      type: 'POST',
	      data: {ClassName: daoClass, MethodName:"save", Params:$('#frm').serialize() },
	      url: context_path+'/DataServiceAction',
	      success: function(data) {
		    	 if(data.indexOf('ERROR:')==0){
		    		 document.getElementById('msg').innerHTML = "<font color='red'>"+data+"</font>";
		    		 //if(data.indexOf('Invalid Container No Format')==8)setTimeout(function(){elems['container_no'].focus();},100);
		    	 }
		    	 else{
			    	 var msg = "Agent Gatepass Collection Added Successfully. &nbsp;&nbsp;&nbsp;&nbsp;Gatepass Number - <b><font color='navy'>"+data+"</font></b>";
			    	 document.getElementById('msg').innerHTML = msg;
			    	 document.forms[0].elements['gatepass_no'].value = data;
			    	
			    	 addRow('gate_tbl', $('#frm').serializeObject(), 'gatepass_no,cfs_date,vehicle_pvt_equip,passrate_code,rate,valid_from,valid_to,tot_amount,locationDesc',1,3,'AgentGatepassCollectionAction.action,edit');
		    		 getPrint();
		    		 
		    		 init();
		    	 }	    	  
	      }
  });
	    	 }
}


function getPrint(){
	
	var elems = document.forms[0].elements;
	prn_script = 
		cA+bS+'\nVOC PORT TRUST'+bE+'\n'+
		'Green Gatepass Section\n\n'+bS + dS + elems["rateVwBean.in_out_desc"].value + dE + bE + '\n' +lA+
		'Pass No:         '+bS+ elems["gatepass_no"].value +bE + '\n' +
		'Date:            '+bS+ elems["cfs_date"].value +bE + '\n' +
		'Agent:           '+ elems["agentNameDesc"].value + '\n' +
		(elems["person_name"].value==''?'':'Name:            '+ elems["person_name"].value +'\n') +
		(elems["vehicle_pvt_equip"].value==''?'':'\nVehicle No:      '+BS+ elems["vehicle_pvt_equip"].value +BE+ '\n') +
		(elems["no_of_person"].value=='0'?'':'Persons:         '+  pad(elems["no_of_person"].value, 7, ' ') +'\n') +
		'Rate(Rs):        '+ pad(   parseFloat(elems["rate"].value).toFixed(2) , 10, ' ') + '\n' +
		'Amount(Rs):      '+ pad(elems["amount"].value+'.00', 10, ' ') + '\n' +
		'Service Tax(Rs): '+ pad(elems["st_amount"].value+'.00', 10, ' ') + '\n' +
		'Total Amount(Rs):'+ pad(elems["tot_amount"].value+'.00', 10, ' ') + '\n' +
		'Valid From:      '+bS+elems["valid_from"].value+bE + '\n' +'Valid Till:      '+bS+elems["valid_to"].value+bE + '\n' +
		'Print Time:      '+ current_datetime.toString("dd-MM-yyyy HH:mm:ss") + '\n\n\n\n' +
		'Org.                 Traffic Manager\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n';
	submitToLocalPrintService(prn_script);
	//console.log(prn_script);
}

$(document).ready(function(){
	
	init();
	
	setAutoComplete(daoClass+',getRateLOV','rateVwBean.pass_description,rateVwBean.pass_period_desc,rate,rateVwBean.in_out_desc,rateVwBean.category_desc,period,passrate_code,in_out,category',1);
	
	/*Commented By Soumita on 04-12-2014
	setAutoComplete(daoClass+',getAgentLOV','agentNameDesc,agent_cd,agentCategory',1);
	setAutoComplete(daoClass+',getDepositAcLOV','trans_no,deposit_ac_no,agent_code',1);
	/*Commenting Ends : Soumita */
	
	$('[name="no_days"]', '#frm').blur(function() {	amountCalOnBlur(this); });
	$('[name="no_of_person"]', '#frm').blur(function() {	amountCalOnBlur(); });
	$('[name="chargable"]', '#frm').change(function() {	amountCalOnBlur(); });
	
	/*Commented By Soumita on 04-12-2014
	/* $('[name="mode_of_payment"]', '#frm').change(function() 
		{ 
			makeMandatory('agentNameDesc', (this.value=='P'?true:false) ); 
		}); */
	/*Commenting Ends : Soumita */
	
	$('[name="vehicle_pvt_equip"]', '#frm').keyup(function(event) 
		{	
			//added Fields 28-08-2013.
			this.value = this.value.toUpperCase();
			if(event.which==13)save();
		});
	$('[name="no_of_person"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	$('[name="no_days"]', '#frm').keyup(function(event) {	if(event.which==13)save(); });
	
	//added.
	$('[name="vehicle_pvt_equip"]', '#frm').attr('maxlength','12');
	
	//Commented By Soumita on 26-11-2014
	//showToolTip('frm','rateVwBean.pass_description,agentNameDesc,trans_no');
	
	//Added by Soumita on 26-11-2014
	showToolTip('frm','rateVwBean.pass_description');
	
});

</script>

<jsp:include page="/jsp/common/footer_min.jsp"  />

</body>
</html>