package com.sakthi.jobwork.service;

import com.sakthi.jobwork.entity.Challan;
import com.sakthi.jobwork.repository.ChallanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChallanService {
    private final ChallanRepository challanRepository;

    public List<Challan> getAllChallans(Long organizationId) {
        return challanRepository.findByOrganizationId(organizationId);
    }

    public Challan createChallan(Challan challan) {
        return challanRepository.save(challan);
    }
}
