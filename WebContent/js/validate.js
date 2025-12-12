var msg_checkDouble="Please Enter Number In {0},{1} Format";
var msg_checkInteger="Please Enter Integer Number";
var msg_checkMinLength="Minimum length is {0}";
var msg_checkNumber="Please Enter Numeric Data";
var msg_checkPositive="Please Enter Positive Number";
var msg_checkReqd="Field is required.";
var msg_nonZero="Please Enter Non Zero Numeric Value";
var msg_invalidEmail="Invalid E-mail ID";
var msg_fileExt="Supported File Extensions: {0}";

var errFldMsg = null;


function removeErrMsg()
{
  var elems = document.forms[0].elements;
  for(var i=0;i<elems.length;i++)
  {
	var dv = document.getElementById("msg_" + elems[i].name);
	if(dv!=null)dv.innerHTML='';
  }
}

function trimAllFields()
{
  var tds = document.getElementsByTagName("input");
  for(var i=0;i<tds.length;i++)
  {
    if(tds[i].type==null || tds[i].type=='text')
    {
      if(tds[i].readOnly==false)tds[i].value=tds[i].value.replace(/^\s+|\s+$/g,"");;
    }
  }
  tds = document.getElementsByTagName("textarea");
  for(var i=0;i<tds.length;i++)
  {
      if(tds[i].readOnly==false)tds[i].value=tds[i].value.replace(/^\s+|\s+$/g,"");;
  }
}

function validateFields(flds)
{
  removeErrMsg();trimAllFields();
  var rtnVF = true; var firstFld = null;
  if(flds==null)return true;
  
  var fldsAry = flds.split(',');
  
  for(var i=0;i<fldsAry.length;i++)
  {
    var vary = fldsAry[i].split('#');
    var elem = document.forms[0].elements[vary[0]];
    errFldMsg = null;
    for(var j=1; j<vary.length;j++){
        if(vary[j].charAt(0)=='R')checkReqd(elem);
        if(elem.value.length==0)break;
        if(vary[j].charAt(0)=='M')checkMinLength(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='P')checkPositive(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='N')checkNumber(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='I')checkInteger(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='D')checkDouble(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='Z')checkZero(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='E')checkEmail(elem);
        if(vary[j].charAt(0)=='F')checkFunction(elem,vary[j].substring(2));
        if(vary[j].charAt(0)=='X')checkFileExt(elem,vary[j].substring(2));
        if(errFldMsg!=null)break;
    }
    if(errFldMsg!=null){
    	rtnVF = false;
    	document.getElementById("msg_"+elem.name).innerHTML=errFldMsg+'<br>';
    	if(firstFld==null)firstFld = elem;
    }
  	  
  }
  if(!rtnVF)setTimeout(function(){firstFld.focus();},100);
  return rtnVF;  
}  


function checkEmail(elem) 
{
	var str = elem.value;
    if(str=='')return;
    var at="@";
	var dot=".";
	var lat=str.indexOf(at);
	var lstr=str.length;
    var valid="1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ@._";
    for (var i=0; i<lstr; i++)
    {
          if (valid.indexOf(str.charAt(i)) < 0) {
              errFldMsg=msg_invalidEmail;
          }
    }
	if (str.indexOf(at)==-1){
      errFldMsg=msg_invalidEmail;
	}
	if (str.indexOf(at)==-1 || str.indexOf(at)==0 || str.indexOf(at)==lstr){
      errFldMsg=msg_invalidEmail;
	}
	if (str.indexOf(dot)==-1 || str.indexOf(dot)==0 || str.indexOf(dot)==lstr){
      errFldMsg=msg_invalidEmail;
	}
	 if (str.indexOf(at,(lat+1))!=-1){
      errFldMsg=msg_invalidEmail;
	 }
	 if (str.substring(lat-1,lat)==dot || str.substring(lat+1,lat+2)==dot){
      errFldMsg=msg_invalidEmail;
	 }
	 if (str.indexOf(dot,(lat+2))==-1){
      errFldMsg=msg_invalidEmail;
	 }
	 if (str.indexOf(" ")!=-1){
      errFldMsg=msg_invalidEmail;
	 }
}


function checkDouble(elem,tary)
{
    checkNumber(elem);
    if(errFldMsg!=null){return;}
    
    var ary = tary.split(" ");
    var intV = parseInt(ary[0])-parseInt(ary[1]);
    var decV = parseInt(ary[1]);
    var fval = parseFloat(elem.value);
    if(fval<0)fval=fval*-1;
    fval = "" + fval;

    var dpos = fval.indexOf(".");
    if(dpos>=0)
    {
      if(fval.substring(0,dpos).length>intV || fval.substring(dpos+1).length>decV)
      {
    	errFldMsg=getArgMsg(msg_checkDouble,intV,decV);
      }
    }
    else
    {
      if(fval.length>intV){errFldMsg=getArgMsg(msg_checkDouble,intV,decV);}
    }
    return true;
}


function checkNumber(elem)
{
  if(isNaN(elem.value))
  {
	  errFldMsg=getArgMsg(msg_checkNumber);
  }
}

function checkInteger(elem)
{
  if(isNaN(elem.value))
  {
	errFldMsg=getArgMsg(msg_checkInteger);
  }
  else
  {
    if(elem.value.indexOf('.')>=0)
    {
    	errFldMsg=getArgMsg(msg_checkInteger);
    }
  }
}

function checkPositive(elem)
{
  var rtn = (!isNaN(elem.value));
  no = parseInt(elem.value);
  if(no<0)rtn=false;
  if(!rtn)
  {
	errFldMsg=getArgMsg(msg_checkPositive);
  }
}

function checkReqd(elem)
{
  if(elem.value.length==0)
  {
	  errFldMsg = getArgMsg(msg_checkReqd);
  }
}

function checkZero(elem)
{
  if(isNaN(elem.value))
  {
	  errFldMsg=getArgMsg(msg_checkNumber);
  }
  if(elem.value.length==0 || elem.value=='0')
  {
	  errFldMsg=getArgMsg(msg_nonZero);
  }
}

function checkMinLength(elem,ary)
{
  if(elem.value.length<parseInt(ary))
  {
	errFldMsg=getArgMsg(msg_checkMinLength,ary);
  }
}


function checkFunction(elem,ary)
{
  var fn = eval(ary);
  errFldMsg = fn(elem);
}

function checkFileExt(fl,ext)
{
   var vary = ext.split(" ");
   var bl = false;
   for(var i=0;i<vary.length;i++)
   {
      if(fl.value.indexOf(vary[i])>=0)bl=true;
   }
   if(!bl)
   {
    errFldMsg = getArgMsg(msg_fileExt,ext);
   }
}


function makeMandatory(fields,bool){
	var ary = fields.split(",");
	for(var i=0;i<ary.length;i++){
		var ldiv = document.getElementById('man_' + ary[i]);
		if(ldiv==null){alert('man_' + ary[i] + ' not found'); continue;}
		if(bool==true)ldiv.innerHTML = ' *';
		else ldiv.innerHTML = '';
	}
}

function makeReadonly(fields,bool){
	var ary = fields.split(",");
	for(var i=0;i<ary.length;i++){
		var fld = document.forms[0].elements[ary[i]];
		if(fld==null){alert(ary[i] + ' not found'); continue;}
		if(bool==true){
			fld.readOnly=true;
			fld.className='readOnlyTextBox';
		}
		else {
			fld.readOnly=false;
			fld.className='';
		}
	}
}


function replaceAll(txt,s1,s2)
{
  while(true)
  {
    var tmp = txt.replace(s1,s2);
	  if(txt==tmp)return txt;
	  txt=tmp;
  }
}


function getArgMsg()
{
  var str = arguments[0];
  for(var i=1;i<arguments.length;i++)
  {
	str = replaceAll(str,"{"+(i-1)+"}",arguments[i]);
  }
  return str;
}


function check_date_input(frmId, flds, no)
{
	var fldsAry = flds.split(',');
	for(var i=0;i<fldsAry.length;i++){
		$('[name="'+fldsAry[i]+'"]', '#'+frmId).blur(function(){
			check_date(this,no); try{check_date_blur(this);}catch(e){}
		});	
	}
}


$.fn.serializeObject = function()
{
	   var o = {};
	   var a = this.serializeArray();
	   $.each(a, function() {
	       if (o[this.name]) {
	           if (!o[this.name].push) {
	               o[this.name] = [o[this.name]];
	           }
	           o[this.name].push(this.value || '');
	       } else {
	           o[this.name] = this.value || '';
	       }
	   });
	   return o;
};


function showToolTip(frmId, fields){
	var fldsAry = fields.split(',');
	for(var i=0;i<fldsAry.length;i++){
		$('[name="'+fldsAry[i]+'"]', '#'+frmId).mouseover(function() { showTextToolTip(this.value, 250); });
		$('[name="'+fldsAry[i]+'"]', '#'+frmId).mouseout(function() { hideTextToolTip(); });
	}
}

