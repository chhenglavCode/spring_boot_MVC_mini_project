package kh.edu.bbu.firstspringboot.service.impl;

import kh.edu.bbu.firstspringboot.constants.Constants;
import kh.edu.bbu.firstspringboot.models.Position;
import kh.edu.bbu.firstspringboot.repository.PositionRepository;
import kh.edu.bbu.firstspringboot.service.PositionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {
    private final PositionRepository positionRepository;

    public PositionServiceImpl(PositionRepository positionRepository) {
        this.positionRepository = positionRepository;
    }

    @Override
    public List<Position> getAllPositions() {
        return positionRepository.findAllByStatus(Constants.STATUS_ACTIVE);
    }
}
