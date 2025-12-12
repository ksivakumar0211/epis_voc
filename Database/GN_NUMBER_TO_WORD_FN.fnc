CREATE OR REPLACE FUNCTION EPISVOC.GN_NUMBER_TO_WORD_FN
(digit in number,p_rs in varchar2) return varchar2 is
 word varchar2(200);
 name  varchar2(10);
 num number(11,2);
 div number(11,2);
 ten number(2);
 two number(2);
 one  number(1);
 l_paisa_check number;
begin
  num :=nvl(digit,0);
  div :=10000000.00;
    if nvl(num,0) > 0
     then
          if nvl(num,0) < 1 then
                 word :='Paisa';
            else
                word := p_rs;--'Rs';
          end if;
    end if;
while nvl(num,0) > 0
       loop
            ten :=floor(nvl(num,0)/nvl(div,0));
            two :=floor(nvl(ten,0)/10) * 10;
            one :=nvl(ten,0) - nvl(two,0);
             if nvl(ten,0) > 0
                then
                   if(nvl(ten,0) between 1 and 19) or (nvl(one,0) = 0) then
                            begin
                                 select nw_name into name from GN_M_NUMWORD
                                 where nw_cd = nvl(ten,0);
                           exception
                                 when no_data_found then
                         name :='';
                end;
            word:=word||' '||name;
            else
                 begin
                   select nw_name into name from GN_M_NUMWORD
                                 where nw_cd = nvl(two,0);
                           exception
                                 when no_data_found then
                         name :='';
                         end;
            word:=word||' '||name;
                 begin
                   select nw_name into name from GN_M_NUMWORD
                                 where nw_cd = nvl(one,0);
                           exception
                                 when no_data_found then
                         name :='';
                             end;
              word:=word||' '||name;
            end if;
        if nvl(div,0) > 1 then
            begin
              select nw_name into name from GN_M_NUMWORD
                                 where nw_cd = nvl(div,0);
                           exception
                                 when no_data_found then
                         name :='';
                         end;
            word:=word||' '||name;
        end if;
        end if;
        num :=nvl(num,0) - (nvl(ten,0) * nvl(div,0));
        div :=nvl(div,0) /100;
        if nvl(div,0) = 10 then
                div :=nvl(div,0) * 10;
        end if;
        if nvl(digit,0) >= 1 and nvl(num,0) > 0 then
            if nvl(div,0) < 1 then
                word :=word||' '||'and';
            end if;
        end if;
        if nvl(num,0) = 0 then
            select instr(digit,'.') into l_paisa_check from dual;
            if l_paisa_check = 0 then
             word :=word||' '||'Only';
            else
                word :=word||' '||'Paisa Only';
            end if;
        end if;
     end loop;

    return(UPPER(word));

end GN_NUMBER_TO_WORD_FN; 
/

