package com.portfolio.service;

import com.portfolio.dto.SkillDTO;
import java.util.List;

public interface SkillService {
    List<SkillDTO> getAllSkills();
    SkillDTO getSkillById(Long id);
    SkillDTO createSkill(SkillDTO dto);
    SkillDTO updateSkill(Long id, SkillDTO dto);
    void deleteSkill(Long id);
}
