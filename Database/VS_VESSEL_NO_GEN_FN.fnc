CREATE OR REPLACE FUNCTION EPISVOC.VS_VESSEL_NO_GEN_FN
(
p_gen_date              in date default sysdate,
p_zone_id               in varchar2) 
RETURN varchar2 IS
l_vessel_no                 VARCHAR2(10);
l_month                       varchar2 (2);
l_year                       varchar2 (2);
l_ret_year                   varchar2 (5);
l_srl_no                    varchar2 (4);
BEGIN

       begin
          select to_char(to_date(p_gen_date,'DD/MM/RRRR'),'MM'),to_char(to_date(p_gen_date,'DD/MM/RRRR'),'RR')
         into l_month, l_year
         from dual;
         exception
         when no_data_found then
           RAISE_APPLICATION_ERROR(-20001,'Wrong Date Parameters....');
        end;

    if p_zone_id = 'ZONE/1' then

         if l_month in ('01','02','03') then
            l_ret_year := to_char(to_number(l_year) - 1)||'-'||l_year;
         else
            l_ret_year := l_year||'-'||to_char(to_number(l_year) + 1);
         end if;
     elsif p_zone_id = 'ZONE/2' then
         if l_month in ('01','02','03') then
            l_ret_year := 'ZB-'||to_char(to_number(l_year) - 1);
         else
            l_ret_year := 'ZB-'||l_year;
         end if;        
     
     end if;    
         
    begin

            SELECT DISTINCT LPAD((NVL(MAX(TO_NUMBER(SUBSTR(VESSEL_NO,7,4))),0) + 1),4,0)
            INTO l_srl_no
            FROM VS_T_VESSEL_NUMBER
            WHERE SUBSTR(VESSEL_NO, 1,5) = l_ret_year;
         exception
         when no_data_found then
           l_srl_no := '0001';
    end;

        l_vessel_no := l_ret_year||'/'||l_srl_no;

        RETURN (l_vessel_no);
      
END VS_VESSEL_NO_GEN_FN; 
/

