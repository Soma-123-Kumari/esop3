package org.jsp.esop3.service;

import org.jsp.esop3.dto.AppResponseDTO;
import org.jsp.esop3.dto.PlanDTO;

public interface PlanService {
    AppResponseDTO savePlan(PlanDTO planDto);

    AppResponseDTO currentActive();
}