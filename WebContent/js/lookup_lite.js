// Lookup Start............................................................

var lookup_map = {};

var dataKey;var dataCols;var filtDataAry;var fields;var lookupDiv=null;var gab;
var rec_tot;var rec_cur;var rec_cols;var lkp_btn; var lkp_srh_vals;

var selRec;

var key_flg=false;

function setRadioFocus(){
	try{
		document.getElementsByName('lov_radio')[0].focus();
		document.getElementsByName('lov_radio')[0].checked=true;
	}catch(e){alert(e);}
}

function getOffset( el ) {
    var _x = 0;
    var _y = 0;
    while( el && !isNaN( el.offsetLeft ) && !isNaN( el.offsetTop ) ) {
        _x += el.offsetLeft - el.scrollLeft;
        _y += el.offsetTop - el.scrollTop;
        el = el.offsetParent;
    }
    return { top: _y, left: _x };
}

function radioSel(rd,e){
	
	var myDiv = document.getElementById('myDiv');
	console.log( rd.scrollTop + ":" + getOffset( rd ).top + ":" + myDiv.offsetHeight + ":" + myDiv.scrollTop);
	
	if(getOffset( rd ).top - myDiv.offsetHeight-20>0)myDiv.scrollTop=getOffset( rd ).top - myDiv.offsetHeight-20;

	if(e.keyCode==13){
		ls(rd.id.substring("lov_radio".length+1));
	}
	key_flg = true;
	
	var key = e.keyCode-48;
	
	if(key<0 || key>9)return;

	selRec += (""+key);
	
	var rec = parseInt(selRec,10);
	
	if(rec>rec_tot){rec = parseInt(key,10);selRec=""+rec;}

	
	try{
		document.getElementsByName('lov_radio')[rec-1].focus();
		document.getElementsByName('lov_radio')[rec-1].checked=true;
	}catch(e){}
	
	
}

function populate2K(){
	
	if(rec_cur==rec_tot)return;
	
	selRec = '';

	try{
		var table = document.getElementById('lookupTable');
		if(table==null)return;
		var count = 0;
		//var cols = dataCols.length;
		var cols = fields.length;
		var rowCount = table.rows.length;
		for (var i = rec_cur; i<rec_tot;i++) {
			var row = table.insertRow(rowCount++);
			row.id=i;
			if(i%2==0)row.className='lEven';
			else row.className='lOdd';
			row.onclick = function(){ if(!key_flg)ls(this.id);else key_flg=false; };

			var rcell = row.insertCell(0);rcell.style.textAlign='right';
			//rcell.innerHTML = (i+1) +" <input type=radio id=lov_radio_"+i+" name=lov_radio onkeyDown=radioSel(this,event)>&nbsp;";
			rcell.innerHTML = " <input type=radio id=lov_radio_"+i+" name=lov_radio onkeyDown=radioSel(this,event)>&nbsp;";
			

			for(var j=0;j<rec_cols;j++){
				var cell = row.insertCell(j+1);
				cell.innerHTML = filtDataAry[i*cols+j];
			}
			if((++count)==1000){
				rec_cur=i+1;
				if(rec_cur<rec_tot)return; 
			}
		}
		rec_cur = rec_tot;
		setTimeout("document.getElementById('srhLbl').innerHTML = ' Records Found: "+rec_tot+" Done'",200);
	}
	catch(e){
	}

}


function ls(i){

	for(var j=0;j<fields.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		if(fld!=null)fld.value= filtDataAry[i*fields.length+j];
	}
	closeLookup();
}

function closeLookup(){
	document.getElementById('myDiv').innerHTML="";
	document.getElementById('srhLbl').innerHTML="";
	document.body.removeChild(lookupDiv);lookupDiv=null;
	setTimeout(function(){if(lkp_btn!=null)lkp_btn.focus();try{afterLookup(fields[0]);}catch(e){}},100);
}
function checkLovScroll(myDiv){
	 if (myDiv.offsetHeight + myDiv.scrollTop >= myDiv.scrollHeight-200) {
		 populate2K();
	  }
}

function loadLookup(key,flds,btn){
	
	if(lookupDiv!=null)return;

	if(btn!=null)lkp_btn = btn;
	
	if(acCache[key]==false && btn!=null)lookup_map[key]=null;
	
	var lval = lookup_map[key];
	if(lval==null){loadXMLDoc(key,flds);return;}
	dataKey = key;
	fields = flds.split(',');
	lkp_srh_vals = new Array(fields.length);
	for(var j=0;j<fields.length;j++){
		var fld = document.forms[0].elements[fields[j]];
		lkp_srh_vals[j]='';
		if(fld!=null){
			lkp_srh_vals[j]=fld.value;
			fld.value= '';
		}
	}
	lookupDiv = document.createElement("div");
	lookupDiv.setAttribute('id', 'lookupDivID');
	lookupDiv.className = "lookupDiv";
	lookupDiv.setAttribute('style', 'position:absolute;top:50px;left:100px;margin:0');
	
	lookupDiv.innerHTML = 
	"<table style='width:100%;background-color:#A8BEDB;padding:0px;'><tr><td class=welcomeText>Lookup Window</td><td align=right><button style='margin:0px;' onclick='closeLookup()'>X</button></td></tr></table>"+	
	"Search: <input id=lov_search style='width:200px' onkeyDown='if(event.keyCode==27){closeLookup();return false;} if(event.keyCode==9){setRadioFocus();return false;}' onkeyup='if(event.keyCode==13){event.keyCode=0;filterLookup();}'> <button onclick='filterLookup()'>Search</button> "+
	"<hr><div onscroll='checkLovScroll(this)' id=myDiv style='width:400px;height:300px;overflow:scroll;'></div>"+
	"<hr><div id=srhLbl style='display:inline'></div>";
	document.body.appendChild(lookupDiv);
	document.getElementById('lov_search').focus();
	filterLookup();
}

function filterLookup(){

	document.getElementById('myDiv').innerHTML="";
	document.getElementById('srhLbl').innerHTML="";
	
	var ary = lookup_map[dataKey].split('####');
	
	dataCols = ary[0].split(',');
	var dataAry = ary[1].split(',,');
	
	var cols = fields.length;

	
	var stxt=document.getElementById('lov_search').value.toLowerCase();
	filtDataAry = new Array();
	
	for(var i=0;i<dataAry.length;i+=cols){
		var s = '';
		for(var j=i;j<i+cols;j++){
			s+=' '+dataAry[j];
		}
		if(s.toLowerCase().indexOf(' '+stxt)>=0){
			var match = true;
			var scnt = 0;
			for(var j=i;j<i+cols;j++){
				if(dataAry[j].indexOf(lkp_srh_vals[scnt++])<0)match=false;
			}
			if(match){}
			for(var j=i;j<i+cols;j++){
				filtDataAry.push(dataAry[j]);
			}
		}
	}

	var tot=filtDataAry.length/cols;

	if(tot==1){ls(0);return;}

	var sb = new Array(tot+2);
	sb[0]="<table id=lookupTable class=gridtable><tr class=tableheader><th width='60px'>&nbsp;</th>";
	var scols = 0;var dwidth = 0;
	for(var i=0;i<dataCols.length;i+=2){
		if(dataCols[i+1]=='0'){sb[0]+="</tr>";break;}
		else{
			scols++;
			dwidth += parseInt(dataCols[i+1]);
			sb[0]+="<th width="+dataCols[i+1]+">"+dataCols[i]+"</th>";
		}
	}
	lookupDiv.style.width=(dwidth+60)+'px';
	//lookupDiv.style.margin= (-1*dwidth/2)+'px';
	document.getElementById('myDiv').style.width=(dwidth+50)+'px';

	sb[tot+1] = "</table>";
	document.getElementById('myDiv').innerHTML = sb.join("");
	document.getElementById('srhLbl').innerHTML = ' Records Found: ' + tot + ' Loading';
	rec_cur = 0;rec_tot = tot;rec_cols=scols;
	populate2K();
}

function loadXMLDoc(key,flds){
	$.ajax({
	      type: 'POST',
	      data: {TASK: "LOV",ClassName:key.split(',')[0], MethodName:key.split(',')[1]},
	      url: context_path + '/DataServiceAction',
	      success: function(data) {
	    	  lookup_map[key] = data;
				loadLookup(key,flds);
	      }
  });
}

//Lookup End..............................................................


//AUTO COMPLETE START.....................................................

//setAutoComplete('GatepassLicenseAction.action','lookupAgent','bean.agentNameDesc,bean.agent_cd,bean.agentCategory',1, 'Agent Name,300,Agent Code,80,Agent Category,70', null);			

var acData = {}; var acCache = {}; var ac_keyCount = 0; var acPrevData = '';

function setAutoComplete(task, ids, minlen, params, cache){

if(cache==null){acCache[task] = true;}else{acCache[task]=cache;}
	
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
	acPrevData = $(this).val();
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

	
	var sdata= {TASK: "LOV",ClassName:task.split(',')[0], MethodName:task.split(',')[1], LikeParam: request.term};
	var url = context_path + "/DataServiceAction";
	
	if(acCache[task]==false)lookup_map[task]=null;
		
	var lval = lookup_map[task];
	if(lval!=null){
		var data = lval;
		var mdata = data.split('####');
		var cols = ids.split(',').length;
		var ddata = mdata[1].split(',,');
		data = "";
		for(var i=0;i<ddata.length;i+=cols){
			var str = "";
			if(ddata[i].toLowerCase().indexOf(request.term.toLowerCase())!=0)continue;
			for(var j=0;j<cols;j++){
				str += "###" +  ddata[i+j];
			}
			data += ',{"label": "data", "values": "' + str.substr(3) + '"}';
		}
		data = data.substr(1);
		
		var hdata = mdata[0];
		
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
	}
	else{

		$.post(url,sdata,
				function(data) {
			
					lookup_map[task] = data;
					
					var mdata = data.split('####');
					var cols = ids.split(',').length;
					var ddata = mdata[1].split(',,');
					data = "";
					for(var i=0;i<ddata.length;i+=cols){
						var str = "";
						//if(ddata[i].indexOf(request.term)==-1)continue;
						
						if(ddata[i].toLowerCase().indexOf(request.term.toLowerCase())!=0)continue;
						for(var j=0;j<cols;j++){
							str += "###" +  ddata[i+j];
						}
						data += ',{"label": "data", "values": "' + str.substr(3) + '"}';
					}
					data = data.substr(1);
					
					var hdata = mdata[0];
					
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
		var html = ''; width = headings.length*5+15;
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
		return $( "<li style='margin-bottom:-3px;'>" )
		.append( html )
		.appendTo( ul );
	}


};

}

//AUTO COMPLETE END.......................................................

