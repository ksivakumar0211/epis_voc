function submitQuickLink(params,task){ 
	if(params!="null"){
	
			var ret=""; var param = params.split(","); 
			for(var i = 0;i<param.length;i++){ 	
				var txt=document.getElementsByName(param[i]); 
				if (txt[0]==undefined){ 	   
					ret=ret+","+param[i];     
				}
				else
				{ 	   ret=ret+","+txt[0].value;     
				}
			} 
			ret=ret.substring(1); 
			var dv=document.getElementsByName('pk');  
			dv[0].value=ret; 
	}
	var dv2=document.getElementsByName('task');  
	dv2[0].value=task; 
	
	 document.forms[0].submit();
} 
function submitQuickLinkWitoutParam(val){ 
	var dv=document.getElementsByName('task');  
	dv[0].value=val; 
	document.forms[0].submit(); 
}


function submitGridSearch(params,task){ 
	if(params!="null"){
	
			var ret=""; var param = params.split(","); 
			for(var i = 0;i<param.length;i++){ 	
				var txt=document.getElementsByName(param[i]); 
				//alert(txt[0]);
				if (txt[0]==undefined){ 	   
					ret=ret+","+param[i];     
				}
				else
				{ 	   ret=ret+","+txt[0].value;     
				}
			} 
			ret=ret.substring(1); 
			var dv=document.getElementsByName('_sys_grid_search_cond_val');  
			dv[0].value=ret; 
	}
	var dv2=document.getElementsByName('_sys_grid_search_task');  
	dv2[0].value=task; 
	
	//document.forms[0].submit();
	var greadSearchForm=document.getElementsByName('gridSearchForm');
	if (greadSearchForm[0]!=undefined){ 
		greadSearchForm[0].submit();
	}
} 

function confirmChieldLink(val){ 

	if(val==null || val.toString()=='null' )
	    return true;
	else
		return confirm (val);
}
function confirmDeleteLink(val){
	if(val==null || val.toString()=='null' )
		return true;
	else
		return confirm (val); 
}

// controlName= name of the html element ;setblank=true/false -> to cleare the hidden content ; 
//defaultOpenDivValue->value of the default open div
function magicDiv(controlName, setblank,defaultOpenDivValue,magicDivId) {

	if(magicDivId==null ||magicDivId==undefined||magicDivId==""||magicDivId==" ")
    	throw new Error("magicDivId is required"); 
		
	if(setblank==null ||setblank==undefined||setblank==""||setblank==" " ||setblank==true)
		setblank=true;
	else
		setblank=false;
	
	if(defaultOpenDivValue==null || defaultOpenDivValue=="" || defaultOpenDivValue==" "|| defaultOpenDivValue==undefined)
		defaultOpenDivValue=null;

	var match_div='';
	
	// AB START
	var sel = document.getElementsByName(controlName)[0];
    var fType= sel.type;
	
	if(fType=='text' || fType=='hidden'){
		    var op = sel.value;
			if(op=="" || op==" "){ 
				// vanish all magicDiv other than magicDiv_magicDivId_defaultOpenDivValue:START
				if(defaultOpenDivValue!=null){
					var dvsx = document.getElementsByTagName('div');
					for(var dc=0; dc<dvsx.length; dc++) {
						if(dvsx[dc].id.indexOf('magicDiv_'+magicDivId+"_"+defaultOpenDivValue)>=0) {
							var dvx = dvsx[dc];
							dvx.style.display='block';
						}
						else if(dvsx[dc].id.indexOf('magicDiv_'+magicDivId+"_")>=0) {
							var dvx = dvsx[dc];
							dvx.style.display='none';
						}
					}
				}
				// vanish all magicDiv other than magicDiv_defaultOpenDivValue:END
				
			  return;
			}
			var dvs = document.getElementsByTagName('div');
			var dv;
			for(var dc=0; dc<dvs.length; dc++) {
				if(dvs[dc].id.indexOf('magicDiv_'+magicDivId+"_"+op)>=0) {
					dv = dvs[dc];
					dv.style.display='block';
					
				}else if(dvs[dc].id.indexOf('magicDiv_'+magicDivId+"_")>=0){
					dv = dvs[dc];
					if(setblank==true) {
						//alert(dv);
						var inp = dv.getElementsByTagName('input');
						for(var j=0; j<inp.length; j++) {
							inp[j].value='';
						}
						var inp = dv.getElementsByTagName('select');
						for(var j=0; j<inp.length; j++) {
							inp[j].value='';
						}
						var inp = dv.getElementsByTagName('textarea');
						for(var j=0; j<inp.length; j++) {
							inp[j].value='';
						}
					}
					dv.style.display='none';	
				}
				
			}
	}else{
		
		var matchingDivFound=false;
		
   // AB END
		// KB:S
//		for(var i=0;i<sel.options.length;i++) {
//			var op = sel.options[i].value;
//			alert("options "+op+" selected value "+sel.value);
//			var dvs = document.getElementsByTagName('div');
//			for(var dc=0; dc<dvs.length; dc++) {
//				if(dvs[dc].id.indexOf('magicDiv_'+magicDivId+"_"+op)>=0) {
//					var dv = dvs[dc];
//					
//					if(op==sel.value) {
//						matchingDivFound=true;// AB ADDED for vanishing all magicDiv other than magicDiv_defaultOpenDivValue
//						dv.style.display='block';
//						match_div = match_div + '|'+dv.id+'|';
//					}
//					
//					if(match_div.indexOf('|'+dv.id+'|')==-1) {
//						dv.style.display='none';
//					}
//					if(setblank==true) {
//						var inp = dv.getElementsByTagName('input');
//						for(var j=0; j<inp.length; j++) {
//							inp[j].value='';
//						}
//						var inp = dv.getElementsByTagName('select');
//						for(var j=0; j<inp.length; j++) {
//							inp[j].value='';
//						}
//						var inp = dv.getElementsByTagName('textarea');
//						for(var j=0; j<inp.length; j++) {
//							inp[j].value='';
//						}
//					}
//				}
//			}
//		}
		
	// KB:E
		

		var selectedValue=sel.value;
		var dvs = document.getElementsByTagName('div');
		for(var dc=0; dc<dvs.length; dc++) {
			if(dvs[dc].id.indexOf('magicDiv_'+magicDivId+"_"+selectedValue)>=0) {
				var dv = dvs[dc];
				matchingDivFound=true;// AB ADDED for vanishing all magicDiv other than magicDiv_defaultOpenDivValue
				dv.style.display='block';
				//match_div = match_div + '|'+dv.id+'|';
			}
			else if(dvs[dc].id.indexOf('magicDiv_'+magicDivId+"_")>=0){				
				
				if(setblank==true) {
					var dv = dvs[dc];
					var inp = dv.getElementsByTagName('input');
					for(var j=0; j<inp.length; j++) {
						inp[j].value='';
					}
					var inp = dv.getElementsByTagName('select');
					for(var j=0; j<inp.length; j++) {
						inp[j].value='';
					}
					var inp = dv.getElementsByTagName('textarea');
					for(var j=0; j<inp.length; j++) {
						inp[j].value='';
					}
				}
				
				dv.style.display='none';
			}


		}
	//}
		
	// vanish all magicDiv othe than magicDiv_defaultOpenDivValue:START
	if(matchingDivFound==false && defaultOpenDivValue!=null){
		var dvsx = document.getElementsByTagName('div');
		for(var dc=0; dc<dvsx.length; dc++) {
			if(dvsx[dc].id.indexOf('magicDiv_'+magicDivId+"_"+defaultOpenDivValue)>=0) {
				var dvx = dvsx[dc];
				dvx.style.display='block';
			}
			else if(dvsx[dc].id.indexOf('magicDiv_'+magicDivId+"_")>=0) {
				var dvx = dvsx[dc];
				dvx.style.display='none';
			}
		}
	}
	// vanish all magicDiv othe than magicDiv_defaultOpenDivValue:END
		
		
	
	}//AB
}

function setTab(tabid,pos)
{
  var tabob = document.getElementById(tabid);
  if(tabob==null || tabob.tabber==null)
  {
    setTimeout("setTab('"+tabid+"',"+pos+")",20);
  }
  else
  {
    tabob.tabber.tabShow(pos);
  }
}

try{
  //  tabberAutomatic();
//    document.getElementById('tabberidx').style.display='block';
}catch(e){
	
}
var methodcall = null;
function commonAjaxCall(actionName,task,paramNames,parmValues,returnMethodName){
	//alert("---3---");
	  methodcall=returnMethodName;  
	  
	  //alert("---4---");
	  if(paramNames.length!=parmValues.length){
		  throw new Error("paramNames and parmValues array Size is Missmatching in commonAjaxCall()"); 
	  }
	  var poststr = "task=" + encodeURI(task);
	  //alert("---5---");
	  for (i in paramNames) { 
		  poststr = poststr+ "&"+paramNames[i]+"=" + encodeURI( parmValues[i]);
	  }  
	  //alert("---6---");
	  //alert("--poststr----"+poststr);
	  //alert("--actionName----"+actionName);
	makePOSTRequest(actionName,poststr);
}

var http_request = false;
var http_request = false;

function makePOSTRequest(url, parameters) {
	 //alert("---7---");
   http_request = false;
   if (window.XMLHttpRequest) { // Mozilla, Safari,...
      http_request = new XMLHttpRequest();
      if (http_request.overrideMimeType) {
      	// set type accordingly to anticipated content type
         //http_request.overrideMimeType('text/xml');
         http_request.overrideMimeType('text/html');
        // alert("---8--");
      }
   } else if (window.ActiveXObject) { // IE
	  // alert("---9--");
      try {
         http_request = new ActiveXObject("Msxml2.XMLHTTP");
      } catch (e) {
         try {
            http_request = new ActiveXObject("Microsoft.XMLHTTP");
         } catch (e) {alert("---10--");}
      }
   }
   if (!http_request) {
      alert('Cannot create XMLHTTP instance');
      return false;
   }
   //alert("---methodcall--"+methodcall);
   //alert("---url--"+url);
   //alert("---parameters--"+parameters);
   http_request.onreadystatechange = alertContents;
   http_request.open('POST', url, true);
   http_request.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
   http_request.setRequestHeader("Content-length", parameters.length);
   http_request.setRequestHeader("Connection", "close");
   http_request.send(parameters);
}

function alertContents() {
	
	  if (http_request.readyState == 4) {
	       if (http_request.status == 200) {
	        	  setTimeout(methodcall+'("'+http_request.responseText+'")',10);
	       } else {
	          alert('There was a problem with the request.');
	       }
	     }
  }


function changeInputsR()
{
	var els = document.getElementsByTagName('select');
	for(var i=0;i<els.length;i++ )
	{
			els[i].disabled=true;
	}
  	els = document.getElementsByTagName('textarea');
	for(var i=0;i<els.length;i++ )
	{
	    //els[i].className='labeltext_readonly';
		els[i].className='readOnlyTextBox';
	    els[i].readOnly=true;
	}

    els = document.getElementsByTagName('input');
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='text' || els[i].type=='password')
	    {
	      //els[i].className='labeltext_readonly';
	    	
	    	
	    	/* Older Code Commented by Achintya and re-write the code to fixed the bugs occured in the case of Numeric field. 
	    	 * els[i].className='readOnlyTextBox';
	    	els[i].readOnly=true;
	    	*/
	    	
	    	/* Newer Code by Achintya - Start - 08-NOV- 2012 to fixed the bugs. */
	    	if(els[i].className == 'rightToLeftReadOnlyTextBox' || els[i].className ==  'rightToLeft')
	    	{
	    		/* This block executes for Right To Left Alignment.*/
	    		els[i].className='rightToLeftReadOnlyTextBox';
		    	els[i].readOnly=true;
	    	}
	    	else
	    	{
	    		els[i].className='readOnlyTextBox';
		    	els[i].readOnly=true;
	    	}
	    	/* Newer Code by Achintya - End - 08-NOV- 2012 */
	    }
	    if(els[i].type=='button'|| els[i].type=='submit' || els[i].type=='file')
	    {
	    	els[i].disabled=true;
	    }
	}
// ******************************************	
// Handling hyperlink is done in Gridtag	
// ******************************************
	
//	els = document.getElementsByTagName('a');
//	for(var i=1;i<els.length;i++ )
//	{
//        if(els[i].href.indexOf('#')<=0 && els[i].src==)
//	     els[i].href ="javascript:alert('This Operation is not allowed here...')";
//	}
	
}

/* Achintya Start - 28032012 */

/* This function allows to enter characters upto the maximum length for textarea. */
function imposeTextAreaMaxLength(Event, Object, MaxLen)
{		
	/* Return true iff the length of the textarea is lessthan or equal to Maxlength OR if BACKSPACE, DELETE, HOME, END, UP ARROW, DW ARROW, LT ARROW, RT ARROW Button Pressed 
	 * otherwise Return false*/ 
    return (Object.value.length < MaxLen)||(Event.keyCode == 8 || Event.keyCode == 46 || (Event.keyCode >= 35 && Event.keyCode <= 40))
}// End of the function

/* Achintya End - 28032012 */

function fillupFormWithData(data){
	if(data==null || data=='null')return;
	var dataAry = data.split('###');
	for(var i=0;i<dataAry.length;i++){
		var kv = dataAry[i].split('::');
		var elem = document.forms[0].elements[kv[0]];
		if(elem!=null)elem.value=kv[1];
	}
	disensdiv();
}



function submitDynamicForm(action,form,param){
	 var params = new Array();
	 if(param!=null)params =  param.split(",");
	 if(form!=null){
		 var elems = form.elements;
		 for(var i=0;i<elems.length;i++){
			 if(elems[i].name!=null && elems[i].name.length>0 && elems[i].value!=null && elems[i].value.length>0){
				 params[params.length] = elems[i].name;
				 params[params.length] = elems[i].value;
			 } 
		 }
	 }
	 var f = document.createElement("form");
	 f.setAttribute('method',"post");
	 f.setAttribute('action',action);
	 for(var i=0;i<params.length;i+=2){
		 inp = document.createElement("input");
		 inp.setAttribute('type',"hidden");
		 inp.setAttribute('name',params[i]);
		 inp.setAttribute('value',params[i+1]);
		 f.appendChild(inp);
	 }
	 document.getElementsByTagName('body')[0].appendChild(f);
	 f.submit();
	 document.getElementsByTagName('body')[0].removeChild(f);
}

var report_action_path = "/birtweb/frameset";

function submitDynamicReport(){
	submitDynamicFormReport(document.forms[0],"pdf");
}

function submitDynamicFormReport(form,format){
	 action = report_action_path;
	 param = "__format,"+format+",__asattachment,true";
	 var params = new Array();
	 if(param!=null)params =  param.split(",");
	 if(form!=null){
		 var elems = form.elements;
		 for(var i=0;i<elems.length;i++){
			 if(elems[i].name!=null && elems[i].name.length>0 && elems[i].value!=null && elems[i].value.length>0){
				params[params.length] = elems[i].name;
				params[params.length] = elems[i].value;
				if(elems[i].name=='__report')params[params.length-1]="epis_voc/"+params[params.length-1];
				if(elems[i].value.length==10){
			        try{
			            params[params.length] = elems[i].name + "_date";
			            var da = elems[i].value.split("-");
			            var mthNames = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];
			            params[params.length] = mthNames[da[1]-1]+" " + da[0] + ", " + da[2];
			        }
			        catch(e){}
			    }
				 
			 } 
		 }
	 }
	 var f = document.createElement("form");
	 f.setAttribute('method',"get");
	 f.setAttribute('action',action);
	 for(var i=0;i<params.length;i+=2){
		 inp = document.createElement("input");
		 inp.setAttribute('type',"hidden");
		 inp.setAttribute('name',params[i]);
		 inp.setAttribute('value',params[i+1]);
		 f.appendChild(inp);
	 }
	 document.getElementsByTagName('body')[0].appendChild(f);
	 f.submit();
	 document.getElementsByTagName('body')[0].removeChild(f);
}


function check_date(dt,len){
	  
	  if(dt.value.length==0){ try{afterDateTimePicker(dt.name);}catch(e){};return; }

	  if(dt.value.indexOf('-')<0){
			var da = dt.value.match(/.{1,2}/g);
			var dtxt = da[0];
			if(da.length==2){
				dt.value=da[0] + ':' + da[1];
			}
			if(da.length>3){
				for(var i=1;i<3;i++){
					dtxt += '-' + da[i];
				}
				dtxt += da[3];
				if(da.length==6)dtxt+=' ' + da[4] + ':' + da[5];
				dt.value=dtxt;
			}
	  }

	  var errMsg = 'Please Enter Valid Date/Time';
	  if(len!=null){
	     if(len==10) errMsg = 'Please Enter Valid Date';
	     if(len==5) errMsg = 'Please Enter Valid Time';
	  }

	  if(len==null)len=dt.value.length;
	  var dtFlag = 0;
	  var dtAry = dt.value.split(" ");
	  if(dtAry.length==1 && dtAry[0].length==10 && dtAry[0].match(/^(0[1-9]|[12][0-9]|3[01])\-(0[1-9]|1[012])\-([0-9]{4})/) ){
	    dtFlag=1;
	  }
	  if(dtAry.length==2 && dtAry[0].length==10 && dtAry[0].match(/^(0[1-9]|[12][0-9]|3[01])\-(0[1-9]|1[012])\-([0-9]{4})/)  
	  && dtAry[1].length==5 && dtAry[1].match(/^(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])/) ){
	    dtFlag=2;
	  }
	  if(dtAry.length==1 && dtAry[0].length==5 && dtAry[0].match(/^(0[0-9]|1[0-9]|2[0-3]):([0-5][0-9])/) ){
	    dtFlag=3;
	  }
	  
	  
	  //Check Date
	  if(dtFlag==1 || dtFlag==2){ 
		var ary = dtAry[0].split('-');
	        try{
			var d = new Date(ary[2]*1,(ary[1]*1)-1,ary[0]*1);
			if(d.getMonth()!=((ary[1]*1)-1))dtFlag=0;;
	        }
		catch(e){dtFlag=0;}
	  }

	  if(dtFlag==0 || dt.value.length!=len){alert(errMsg);
	  setTimeout(function() {
		    dt.focus();
	  }, 10);return;}
	  
	  try{afterDateTimePicker(dt.name);}catch(e){}
	  
}


function getShift(dnm){
	try{
		var shifts = [6,14,22];
		var ary = document.forms[0][dnm].value.split(" ");
		var da = ary[0].split('-');
		var ta = ary[1].split(':');
		var d = new Date(parseInt(da[2]),parseInt(da[1])-1,parseInt(da[0]),parseInt(ta[0]),parseInt(ta[1]));
		var h = d.getHours()+(d.getMinutes()/60.0); 
	    var s = 3;
		for(var i=0;i<shifts.length;i++){
			if(h>shifts[i])s = i+1;
		}
		return s;
		
	}
	catch(e){
		return "";
	}
}


function log_popUp(msg){
	var popup = document.createElement('div');
	popup.className = 'log_popup';
	popup.id = 'log_popup';
	var cancel = document.createElement('div');
	cancel.className = 'log_cancel';
	cancel.innerHTML = 'Close';
	cancel.onclick = function (e) { popup.parentNode.removeChild(popup); };

	var cancel2 = document.createElement('div');
	cancel2.className = 'log_cancel';
	cancel2.innerHTML = 'Close';
	cancel2.onclick = function (e) { popup.parentNode.removeChild(popup); };
	
	var message = document.createElement('span');
	msg = msg.replace(/\n/g, "<br>");
	message.innerHTML = msg+"<hr>";
	popup.appendChild(cancel);                                    
	popup.appendChild(message);                                    
	popup.appendChild(cancel2);
	document.body.appendChild(popup);
}




// AUTO COMPLETE CODES...........

var acData = {}; var acDisableFlds = {};

var ac_keyCount = 0;
function setAutoComplete(url, task, ids, minlen, hdata, params, disableFlds){

	var frmId = '#' + document.forms[0].id;
	var ids_ary = ids.split(',');

	for(var i=0;i<ids_ary.length;i++){
		try{$('[name="'+ids_ary[i]+'"]', frmId).val().length;}
		catch(e){alert(ids_ary[i]+' Not Present.');return;}
	}
	
	acData[ids_ary[0]] = {};
	acData[ids_ary[0]]['IDS'] = ids;
	
	$('[name="'+ids_ary[0]+'"]', frmId)
	
	
	.keydown(function(event) {
		if(event.which==9 || event.which==16 || event.which==13)return;
		if(ac_keyCount==1)return;
		ac_keyCount++;
		var id = $(this).attr("name");
		var ids = acData[id]['IDS'].split(',');
		for(var i=1;i<ids.length;i++){
			$('[name="'+ids[i]+'"]', frmId).val('');
		}
		if($(this).val().length>=minlen)$(this).data("ui-autocomplete").search($(this).val());
	})
	.focus(function() {
		ac_keyCount = 0;
	})
	.blur(function() {
		var flag = false;
		var id = $(this).attr("name");
		var ids = acData[id]['IDS'].split(',');
		for(var i=1;i<ids.length;i++){
			if($('[name="'+ids[i]+'"]', frmId).val().length>0)flag=true; 	
		}
		if(!flag){$(this).val('');try{afterLookupCancel('lookup_'+id);}catch(e){}}
		else{
			//try{afterLookup('lookup_'+id);}catch(e){}
		}
		
	});

	$('[name="'+ids_ary[0]+'"]', frmId).autocomplete({
	source: function( request, response ) {
		var data = {'task':task,'term':request.term};
		var pkey = ids_ary[0];
		//data[pkey.substring(pkey.lastIndexOf('.')+1)]=request.term+'%';
		data[pkey]=request.term+'%';
		if(params!=null){
			var pary = params.split(',');
			for(var pi=0;pi<pary.length;pi++){
				pkey = pary[pi];
				//data[pkey.substring(pkey.lastIndexOf('.')+1)] = document.forms[0].elements[pary[pi]].value;
				data[pkey] = document.forms[0].elements[pary[pi]].value;
			}
		}
	
		$.post(url,data,
		function(data) {
			//if(data=='')data = "[{\"label\": \"head\", \"values\": \""+hdata+"\"}]";
			if(data=='')data = "[]";
			else data = "[{\"label\": \"head\", \"values\": \""+hdata+"\"}," + data + "]";
			data = data.replace(/null/g,'');
			data = $.parseJSON(data);
			response($.map(data, function(item) {
				return {
					label: item.label,
					values: item.values
				};
			}));
  		});

	}
	,search: function () {
        $(this).data("ui-autocomplete").menu.element.scrollTop(0);
		var id = $(this).attr("name");
		var ids = acData[id]['IDS'].split(',');
		for(var i=1;i<ids.length;i++){
			$('[name="'+ids[i]+'"]', frmId).val('');
		}
    }
	,focus: function( event, ui ) { try{$(this).val(ui.item.values.split('###')[0]);return false;}catch(e){} }
	,select: function( event, ui ) {
		
		//alert(ui.item.values.split('###')[2]);
		if(disableFlds!=null){
			var disableFldsAry = disableFlds.split('###');  //1###100570###100572
			var dval = ui.item.values.split('###')[parseInt(disableFldsAry[0],10)];
			for(var dcnt=1;dcnt<disableFldsAry.length;dcnt++){
				if(dval==disableFldsAry[dcnt]){
					alert('Cannot select "'+dval+'"');
					 $(this).val('');
					return false;
				}
			}
		}
		
		
		var id = $(this).attr("name");
		var ids = acData[id]['IDS'].split(',');
		for(var i=0;i<ids.length;i++){
			$('[name="'+ids[i]+'"]', frmId).val(ui.item.values.split('###')[i]); 	
		}
		setTimeout("try{afterLookup('lookup_"+id+"'"+");}catch(e){}",150);
		
		return false;
	}
	,minLength:minlen
	})
	.data( "ui-autocomplete" )._renderItem = function( ul, item ) {

		if(item.label=='head'){
			var headings = item.values.split(',');
			acData[ids_ary[0]]['HEADINGS'] = headings;
			var html = ''; width = headings.length*5+20;
			for(var i=0;i<headings.length;i+=2){
				width+=parseInt(headings[i+1]);
				html+= "<span class=acSpanHdr style='width:"+headings[i+1]+"px'>"+headings[i]+"</span>";
			}
			return $( "<li class='ui-category' style='width:"+width+"px;margin:5px;margin-bottom:-1px;'>" )
			.append( html )
			.appendTo( ul );
		}
		else{
			var headings = acData[ids_ary[0]]['HEADINGS'];
			var rec = item.values.split('###');
			var html = '<a>';
			for(var i=0;i<(headings.length/2);i++){
				html+= "<span class=acSpanDtl style='width:"+headings[i*2+1]+"px'>"+rec[i]+"</span>";
			}
			html+='</a>';
			return $( "<li style='margin-bottom:-3px'>" )
			.append( html )
			.appendTo( ul );
		}

	
	};
	
}



function focusRequiredField(){
	var found = false;
	try{
	for(var i=0;i<document.forms[0].elements.length;i++){
		var elem = document.forms[0].elements[i];
		if(elem.name.indexOf('bean')==0 && elem.type=='text' && elem.parentNode.innerHTML.indexOf('_" class="errorMessage">')>0){
			elem.focus();found=true;break;
		}
	}
	}catch(e){}
	return found;
}


// PADDING Function
var STR_PAD_LEFT = 1;
var STR_PAD_RIGHT = 2;
var STR_PAD_BOTH = 3;
function pad(str, len, pad, dir) {
	if (typeof(len) == "undefined") { var len = 0; }
	if (typeof(pad) == "undefined") { var pad = ' '; }
	if (typeof(dir) == "undefined") { var dir = STR_PAD_LEFT; }
	if (len + 1 >= str.length) {
		switch (dir){
 
			case STR_PAD_LEFT:
				str = Array(len + 1 - str.length).join(pad) + str;
			break;
 
			case STR_PAD_BOTH:
				var right = Math.ceil((padlen = len - str.length) / 2);
				var left = padlen - right;
				str = Array(left+1).join(pad) + str + Array(right+1).join(pad);
			break;
 
			default:
				str = str + Array(len + 1 - str.length).join(pad);
			break;
 
		} // switch
 
	}
	return str;
}

/////////////////////////////////////////////////////////




function addRow(table_id, data, cols, pos, maxrows, link){
	var table = document.getElementById(table_id);
	var colAry = cols.split(',');
	var row=table.insertRow(pos);
	for(var i=0;i<colAry.length;i++){
		var cell=row.insertCell(i);cell.style.border="1px solid gray";cell.innerHTML=data[colAry[i]];
		if(i==0 && link!=null){
			var linkAry = link.split(",");
			if(linkAry.length==2)cell.innerHTML="<a href=\"javascript:submitDynamicForm('"+linkAry[0]+"',null,'task,"+linkAry[1]+",pk,"+data[colAry[i]]+"')\">"+data[colAry[i]]+"</a>";
			else cell.innerHTML="<a href=\"javascript:"+linkAry[0]+"('"+data[colAry[i]]+"')\">"+data[colAry[i]]+"</a>";
		}
	}
	if(table.rows.length>maxrows+1)table.deleteRow(table.rows.length-1);
}


function addRows(table, data, link){
	
	for(var i = table.rows.length - 1; i > 0; i--) table.deleteRow(i);
	
	for(var rcnt=0;rcnt<data.length;rcnt++){
		var row=table.insertRow(table.rows.length);
		for(var ccnt=0;ccnt<data[rcnt].length;ccnt++){
			var cell=row.insertCell(ccnt);
			cell.style.fontWeight='normal';
			if(rcnt%2==0)cell.style.backgroundColor = '#F1F5FA';
			else cell.style.backgroundColor = '#D9E2F0';
			cell.innerHTML = data[rcnt][ccnt];
			if(ccnt==0 && link!=null){
				var linkAry = link.split(",");
				cell.innerHTML="<a href=\"javascript:submitDynamicForm('"+linkAry[0]+"',null,'task,"+linkAry[1]+",pk,"+cell.innerHTML+"')\">"+cell.innerHTML+"</a>";
			}
		}
	}
	
	/*
	var colAry = cols.split(',');
	var row=table.insertRow(pos);
	for(var i=0;i<colAry.length;i++){
		var cell=row.insertCell(i);
		//cell.style.border="1px solid gray";cell.innerHTML=data[colAry[i]];
		//cell.className='tabledataTD';
		//D9E2F0
		cell.style.backgroundColor = '#F1F5FA';
		
		if(i==0 && link!=null){
			var linkAry = link.split(",");
			cell.innerHTML="<a href=\"javascript:submitDynamicForm('"+linkAry[0]+"',null,'task,"+linkAry[1]+",pk,"+data[colAry[i]]+"')\">"+data[colAry[i]]+"</a>";
		}
	}
	if(table.rows.length>maxrows+1)table.deleteRow(table.rows.length-1);
	*/
}


function clear_form_elements(fields){
	var elems = fields.split(',');
	for(var i=0;i<elems.length;i++){
		var elem = document.forms[0].elements[elems[i]];
		if(elem!=null){
		   	var type = elem.type;
	    	if(type==null)type='text';
	        switch(type) {
	        	case 'hidden':
	        	case 'password':
	            case 'text':
	            case 'textarea':
	                elem.value='';
	                break;
	            case 'select-multiple':
	            case 'select-one':
	            	elem.selectedIndex=0;
	            	break;
	            case 'checkbox':
	            case 'radio':
	                this.checked = false;
	        }			
		}
	}
}

function stringToDate(str){
	if(str==null || str.length<10)return null;
	try{
		if(str.length==10){
			var da = str.split('-');
			return new Date(parseInt(da[2],10),parseInt(da[1],10)-1,parseInt(da[0],10));
		}
		if(str.length==16){
			var ary = str.split(" ");
			var da = ary[0].split('-');
			var ta = ary[1].split(':');
			return new Date(parseInt(da[2],10),parseInt(da[1],10)-1,parseInt(da[0],10),parseInt(ta[0],10),parseInt(ta[1],10));
		}
	}
	catch(e){
		return null;
	}
}

function setTabIndex(fields,start){
	var elems = fields.split(',');
	for(var i=0;i<elems.length;i++){
		var elem = document.forms[0].elements[elems[i]];
		if(elem!=null){
			elem.setAttribute("tabindex",start++);
		}
	}	
}


// Printing Function
var cA = String.fromCharCode(27)+'a'+String.fromCharCode(1);
var lA = String.fromCharCode(27) + 'a' + String.fromCharCode(0);
var bS = String.fromCharCode(27)+'E';
var bE = String.fromCharCode(27)+'F';
var BS = String.fromCharCode(27)+'E'+String.fromCharCode(27)+'w1';
var BE = String.fromCharCode(27)+'w0'+String.fromCharCode(27)+'F';
var dS = String.fromCharCode(27)+'w1';
var dE = String.fromCharCode(27)+'w0';
function submitToLocalPrintService(prn_data){
	var init_data = 
	String.fromCharCode(27)+'@'+String.fromCharCode(27)+ // Init Printer
	String.fromCharCode(27)+'l'+String.fromCharCode(0)+  // Left Col
	String.fromCharCode(27)+'Q'+String.fromCharCode(40); // Right Col
	$.post("http://localhost:4567/print/", {DATA:init_data+prn_data});
}


function updateShowGrid(rec_pos, daoClass, daoMethod, action){

	var daoParam = "'"+daoClass+"','"+daoMethod+"','"+action+"'"; 
	
	$.ajax({
	  type: 'POST',
	  data: {ClassName: daoClass, MethodName:daoMethod, Page:rec_pos, Params:$('#gridRootSearchForm').serialize()  },
	  url: context_path+'/DataServiceAction',
	  success: function(data) {
		  
		  var dataAry = data.split('###');
		  var curPage = rec_pos/10+1;
		  var totPage = Math.ceil(parseInt(dataAry[1])/10);
		  
		  addRows($('.fancyTable')[0], $.parseJSON(dataAry[0]), action); 
		  var hleft = 'Page <select onchange="updateShow((this.value-1)*10)">';
		  
		  for(var i=1;i<=totPage;i++){
			  var pg = pad(i+'',4,'0');
			  pg = i;
			  if(curPage==i)hleft += '<option selected value='+i+'>'+pg+'</option>';
			  else hleft += '<option value='+i+'>'+pg+'</option>';
		  }
		  hleft += '</select> of ' + totPage;
		  document.getElementById('page_bottom_left').innerHTML = hleft;
	
		  var hright = '';
		  
		  if(curPage==1)hright+=' <input type="button" style="width:75px;height:25px;background:#D2D2D2;" disabled="disabled" value="&lt;&lt; First" class="button_example">';
		  else hright+=' <input type="button" style="width:75px;height:25px;" value="&lt;&lt; First" class="button_example" onclick="updateShowGrid(0,'+daoParam+')">';
		  
		  if(curPage==1)hright+=' <input type="button" style="width:75px;height:25px;background:#D2D2D2;" disabled="disabled" value="&lt;&lt; Previous" class="button_example">';
		  else hright+=' <input type="button" style="width:75px;height:25px;" value="&lt;&lt; Previous" class="button_example" onclick="updateShowGrid('+((curPage-2)*10)+','+daoParam+')">';
		  
		  if(curPage==totPage)hright+=' <input type="button" style="width:75px;height:25px;background:#D2D2D2;" disabled="disabled" value="Next &gt;&gt;" class="button_example">';
		  else hright+=' <input type="button" style="width:75px;height:25px;" value="Next &gt;&gt;" class="button_example" onclick="updateShowGrid('+((curPage)*10)+','+daoParam+')">';
	
		  if(curPage==totPage)hright+=' <input type="button" style="width:75px;height:25px;background:#D2D2D2;" disabled="disabled" value="Last &gt;&gt;" class="button_example">';
		  else hright+=' <input type="button" style="width:75px;height:25px;" value="Last &gt;&gt;" class="button_example" onclick="updateShowGrid('+((totPage-1)*10)+','+daoParam+')">';
		  
		  document.getElementById('page_bottom_right').innerHTML = hright;
		  
	  }
	});

}
