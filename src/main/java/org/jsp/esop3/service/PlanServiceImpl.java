package org.jsp.esop3.service;

import org.jsp.esop3.dto.AppResponseDTO;
import org.jsp.esop3.dto.PlanDTO;
import org.jsp.esop3.entity.PlanEntity;
import org.jsp.esop3.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PlanServiceImpl implements PlanService {

    @Autowired
    private PlanRepository planRepository;

    @Override
    public AppResponseDTO savePlan(PlanDTO planDto) {

        PlanEntity entity = new PlanEntity();
        entity.setAltkey(BigInteger.valueOf(ThreadLocalRandom.current().nextLong(5000, 99999)));
        entity.setStartdate(planDto.getStartDate());
        entity.setEnddate(planDto.getEndDate());
        entity.setCurrentPlan(planDto.isCurrentPlan());
        entity.setMonetizationDate(planDto.getMonetisationDate());
        entity.setVestingFactor(planDto.getVestingFactor());

        planRepository.save(entity);
        return new AppResponseDTO("200", null, "SUCCESS", entity);
    }

    @Override
    public AppResponseDTO currentActive() {
        return null;
    }
}