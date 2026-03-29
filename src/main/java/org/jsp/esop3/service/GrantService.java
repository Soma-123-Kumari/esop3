package org.jsp.esop3.service;

import org.jsp.esop3.dto.AppResponseDTO;
import org.jsp.esop3.dto.GrantDTO;
import java.math.BigInteger;
import java.util.List;

public interface GrantService {

    AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList);

    AppResponseDTO processGetGrants();

    AppResponseDTO processGrantById(BigInteger malarkey);

    AppResponseDTO processGrantsByPlanId(BigInteger planId);

    AppResponseDTO processAcceptGrants(List<BigInteger> altKeyList);

    AppResponseDTO processAccessGrants(List<BigInteger> altKeyList);

    AppResponseDTO processgetGrantByPlanIdAndGrantStatusAndAllocationStatus(
            BigInteger planId,
            String grantStatus,
            String allocationStatus
    );

}
