CREATE OR REPLACE TRIGGER EPISVOC.EQ_T_PRIV_EQUIP_LIC_ASS_AI_TGR AFTER INSERT ON EPISVOC.EQ_T_PRIV_EQUIP_LIC_ASS FOR EACH ROW
DECLARE
l_license_valid_to    date := SYSDATE;
l_license_id          EQ_T_PRIV_EQUIP_LICENSE.LICENSE_ID%TYPE;
l_date                date;
l_temp_date           date;
BEGIN

if :NEW.DIRCT_ASSM = 'Y' then

    select EQ_GENPROC_PKG.GEN_PRIV_EQUIP_LICENSE_FN(sysdate,'PEL') into l_license_id from dual;


    --Commented on 10-March-2013 
    
    /*SELECT (nvl(:NEW.CFS_DATE,:NEW.CREATED_ON) + :NEW.NO_OF_PERIOD) INTO l_license_valid_to FROM DUAL;*/
    
     select :NEW.CFS_DATE + :new.NO_OF_PERIOD - 1
     into l_temp_date
     from dual ; 
     
    if l_temp_date between to_date(trunc(l_temp_date)||' 06:00:00','dd/mm/rrrr hh24:mi:ss') and to_date(trunc(l_temp_date)||' 23:59:59','dd/mm/rrrr hh24:mi:ss')  then
      l_date := trunc(l_temp_date) + 1;
      l_license_valid_to := to_date(l_date||' 05:59','dd/mm/rrrr hh24:mi');
    else 
      l_date := trunc(l_temp_date) ;
      l_license_valid_to := to_date(l_date||' 05:59','dd/mm/rrrr hh24:mi');
    end if;

    INSERT INTO EQ_T_PRIV_EQUIP_LICENSE
    (
    LICENSE_ID, PRIV_EQ_LICE_ASSM_ID, FRESH_RENEWAL_FLAG, CFS_NO, CFS_DATE, EQUIP_VEHICLE_FLAG, EQUIP_TYPE_CD,
    EQUIP_NO, EQUIP_ID_NO, INSURANCE_VALID, OWNERSHIP_DOC_VARIFIED, DOC_FORM_2_VALIDITY, INSIDE_SECUR_WALL,
    CHARGEBLE, LICENSE_NO, LICENSE_DATE, EQUIP_DETAILS, PORT_INSP_DATE, YEAR_OF_MANUFACTURE, ENGINE_NO,
    CHASIS_NO, AGENT_CD, PERIOD, ZONE_ID, INCOME_CODE, LICENSE_VALID_FROM, LICENSE_VALID_TO, APPLI_RECV_DATE,
    LICENSE_ISSUE_DATE, AMOUNT, AUTHORIZED_BY, CREATED_BY, CREATED_ON,  SAFETY_OFFICER_FLAG,
    SAFETY_OFFICER_VALIDITY_DATE, FORM_3_VALIDITY, FORM_5_VALIDITY, FORM_6_VALIDITY
    )
    VALUES
    (
    l_license_id,:NEW.PRIV_EQ_LICE_ASSM_ID,:NEW.FRESH_RENEWAL_FLAG,:NEW.CFS_NO, :NEW.CFS_DATE,:NEW.EQUIP_VEHICLE_FLAG,:NEW.EQUIP_TYPE_CD,
    NULL,:NEW.EQUIP_ID_NO,NULL,NULL,NULL,:NEW.INSIDE_SECUR_WALL,
    :NEW.LICEN_CHARG,NULL,NULL,NULL,NULL,NULL,NULL,
    NULL,:NEW.AGENT_CD,:NEW.PERIOD,:NEW.ZONE_ID,:NEW.INCOME_CODE,nvl(:NEW.CFS_DATE,:NEW.CREATED_ON),l_license_valid_to,null,
    null,:NEW.TOT_AMOUNT,:NEW.AUTHORIZED_BY,:NEW.CREATED_BY,:NEW.CREATED_ON,NULL,
    NULL,NULL,NULL,NULL
    );


end if;
END;
/




