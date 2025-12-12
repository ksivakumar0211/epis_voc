CREATE OR REPLACE TRIGGER EPISVOC."CT_TH_RENT_DEMAND_NOTE_TRG" BEFORE INSERT ON EPISVOC.CT_TH_RENT_DEMAND_NOTE FOR EACH ROW
DECLARE
l_DEMAND_NOTE_ID              CT_TH_RENT_DEMAND_NOTE.DEMAND_NOTE_ID%type;
l_month                       varchar2 (2);
l_year                        varchar2 (2);
l_ret_year                    varchar2 (5);
l_srl_no                      varchar2 (6);
p_postfix                     varchar2 (6):='CDN';
l_pval                        number:=0;
Begin
    begin
      select to_char(to_date(sysdate,'DD/MM/RRRR'),'MM'),to_char(to_date(sysdate,'DD/MM/RRRR'),'RR')
      into l_month, l_year
      from dual;
     exception
     when no_data_found then
       RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
    end;

    if l_month in ('01','02','03') then
        l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
    else
        l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
    end if;
         
     begin
     
        select pval+1
        into   l_pval
        from TC_GN_M_SYSTEMPARAMS
        where PKEY ='ct.demand_id_max_val';
        l_srl_no:=lpad(to_char(l_pval),6,'0');
        
        CT_PROCESS_PKG.CT_DEMAND_NOTE_ID_SET (l_pval);
        
        exception
         when no_data_found then
           l_srl_no := '000001';
        end;

 l_DEMAND_NOTE_ID := l_ret_year||'/'||l_srl_no||'/'||p_postfix;
:new.DEMAND_NOTE_ID := l_DEMAND_NOTE_ID;

END;
/




