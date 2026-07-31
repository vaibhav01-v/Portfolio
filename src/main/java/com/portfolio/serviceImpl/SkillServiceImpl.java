package com.portfolio.serviceImpl;

import com.portfolio.dto.SkillDTO;
import com.portfolio.entity.Skill;
import com.portfolio.exception.ResourceNotFoundException;
import com.portfolio.repository.SkillRepository;
import com.portfolio.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    @Override
    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public SkillDTO getSkillById(Long id) {
        return toDTO(findEntity(id));
    }

    @Override
    @Transactional
    public SkillDTO createSkill(SkillDTO dto) {
        Skill skill = toEntity(dto);
        return toDTO(skillRepository.save(skill));
    }

    @Override
    @Transactional
    public SkillDTO updateSkill(Long id, SkillDTO dto) {
        Skill skill = findEntity(id);
        skill.setSkillName(dto.getSkillName());
        skill.setCategory(dto.getCategory());
        skill.setPercentage(dto.getPercentage());
        skill.setImage(dto.getImage());
        return toDTO(skillRepository.save(skill));
    }

    @Override
    @Transactional
    public void deleteSkill(Long id) {
        skillRepository.delete(findEntity(id));
    }

    private Skill findEntity(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
    }

    private SkillDTO toDTO(Skill skill) {
        SkillDTO dto = new SkillDTO();
        dto.setId(skill.getId());
        dto.setSkillName(skill.getSkillName());
        dto.setCategory(skill.getCategory());
        dto.setPercentage(skill.getPercentage());
        dto.setImage(skill.getImage());
        return dto;
    }

    private Skill toEntity(SkillDTO dto) {
        Skill skill = new Skill();
        skill.setSkillName(dto.getSkillName());
        skill.setCategory(dto.getCategory());
        skill.setPercentage(dto.getPercentage());
        skill.setImage(dto.getImage());
        return skill;
    }
}
