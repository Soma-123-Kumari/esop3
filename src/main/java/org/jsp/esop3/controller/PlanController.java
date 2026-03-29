package org.jsp.esop3.controller;

import org.jsp.esop3.dto.AppResponseDTO;
import org.jsp.esop3.dto.PlanDTO;
import org.jsp.esop3.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlanController {
    @Autowired
    private PlanService planService;

    @PostMapping(value = "/savePlan")
    public @ResponseBody AppResponseDTO savePlan(@RequestBody PlanDTO planDTO){
        return planService.savePlan(planDTO);
    }

}


