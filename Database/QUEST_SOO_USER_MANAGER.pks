CREATE OR REPLACE PACKAGE "QUEST_SOO_USER_MANAGER" 
IS
--
-- This package contains routines for user management, mostly for QCO
--
-- Person Date Comments
-- --------- ------ -----------------------------------------------
-- Han B Xie May2001 Created.

 PROCEDURE grant_user (user_p VARCHAR2);
 PROCEDURE revoke_user (user_p VARCHAR2);
 FUNCTION validate_user (user_p VARCHAR2) RETURN INTEGER;

END; -- EPISVOC.QUEST_SOO_USER_MANAGER
/

