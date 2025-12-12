CREATE OR REPLACE FUNCTION "EQ_ASSESSMENT_CHG_FN" (
p_ref_type_cd                                        varchar2,
p_rate_cd                                         varchar2,
p_foreign_coastal                                  varchar2,
p_no_of_equip_req                                   number,
p_tonnes_per_hoist                                  number default null,
p_total_tonnes                                      number default null,
p_no_of_hoist                                      number default null,
p_packages                                          number default null,
p_no_of_shift                                      number default null,
p_no_of_hours                                      number default null,
p_outside_port_area                                  varchar2 default 'N'
)
return number IS
v_val                                             number;
l_RATE_VALUE                                      number;
l_pval                                              TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_pval_for_outside_port_flag                       TC_GN_M_SYSTEMPARAMS.PVAL%type;
l_remainder                                           number(3,2);
l_no_of_shift                                      number (12,1);
BEGIN

     begin
            select RATE_VALUE/nvl(UNIT_VALUE,1) into l_RATE_VALUE
            from EQ_M_RATE e
            where e.RATE_CD = p_rate_cd
            and e.DEL_FLAG = 'N'
            and e.VALID_UPTO is null;
      exception
          when no_data_found then
             raise_application_error(-20001,'Rate is not present in the Rate Master...');
     end;

    if p_tonnes_per_hoist is not null and p_no_of_hoist is not null
        and p_no_of_hours is null
        and p_no_of_shift is null then

        v_val := p_tonnes_per_hoist * p_no_of_hoist * l_RATE_VALUE;

    elsif p_no_of_shift is not null
        and p_tonnes_per_hoist is null and p_no_of_hoist is null
        and p_no_of_hours is null then

        select mod(p_no_of_shift,1) into l_remainder from dual;

        if l_remainder > 0.5 then
           l_no_of_shift := ceil(p_no_of_shift);
        elsif l_remainder = 0 then
           l_no_of_shift := p_no_of_shift;
        else
           l_no_of_shift := floor(p_no_of_shift) + 0.5 ;
        end if;

        --- commented on 25-March -2013 at Tuticorin 

        /*if p_no_of_shift between 0.1 and 0.5 then
          l_no_of_shift := 1;
        end if;*/

           v_val := l_no_of_shift  * l_RATE_VALUE;

    elsif p_no_of_hours is not null and
          p_tonnes_per_hoist is null and p_no_of_hoist is null
          and p_no_of_shift is null then

        if p_outside_port_area = 'Y' then
            select pval into l_pval_for_outside_port_flag from TC_GN_M_SYSTEMPARAMS
            where pkey ='eq.ass.outsidePort';
        else
            l_pval_for_outside_port_flag:= 0;
        end if;

        v_val := p_no_of_hours * l_RATE_VALUE*((100+l_pval_for_outside_port_flag)/100);
    else
       raise_application_error(-20001,'Value can not be generated due to improper parameters...');
    end if;
return (v_val);
END; 
/

