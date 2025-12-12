CREATE OR REPLACE procedure EPISVOC.temp_equip
(
 P_RECORDSET          OUT     SYS_REFCURSOR,
 p_licence_id   varchar2
)
is
--gate in register 
begin

OPEN P_RECORDSET FOR
SELECT c.equip_type_cd,a.equip_id_no, a.fresh_renewal_flag, a.period, a.inside_secur_wall,
       c.engine_no, c.chasis_no, e.equip_type_desc, d.agent_nm,
          d.street_no
       || ' '
       || d.place
       || ' '
       || d.city
       || ' '
       || d.district
       || ' '
       || d.postal_code "address",
       a.application_date, 
       --c.license_valid_from,
       case 
          when a.fresh_renewal_flag = 'F' 
          then c.license_valid_from
          else
          EQ_PRIV_EQUIP_GET_FROM_DATE (c.EQUIP_NO,c.license_valid_from) 
       end as license_valid_from,
       c.LICENSE_VALID_TO,
       c.license_id,
       c.EQUIP_NO,a.APPL_ID
  FROM eq_t_priv_equip_opr_appli a,
       eq_t_priv_equip_lic_ass b,
       eq_t_priv_equip_license c,
       po_mh_agent d,
       eq_mh_equip_type e
 WHERE a.appl_id = b.appl_id
   AND b.priv_eq_lice_assm_id = c.priv_eq_lice_assm_id
   AND d.party_cd = a.agent_cd
   AND a.equip_type_cd = e.equip_type_cd
   AND c.license_id = p_licence_id;

end; 
/

