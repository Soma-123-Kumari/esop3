package org.jsp.esop3.repository;

import org.jsp.esop3.entity.PlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface PlanRepository extends JpaRepository<PlanEntity, BigInteger> {
}