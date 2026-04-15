package org.example.bai5ss8.service;

import org.example.bai5ss8.dto.TourDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TourService {

    private final List<TourDto> tours = Collections.synchronizedList(new ArrayList<>());

    public void save(TourDto tourDto) {
        tours.add(copyOf(tourDto));
    }

    public List<TourDto> findAll() {
        synchronized (tours) {
            return tours.stream()
                    .map(this::copyOf)
                    .collect(Collectors.toList());
        }
    }

    private TourDto copyOf(TourDto source) {
        TourDto target = new TourDto();
        target.setTourCode(source.getTourCode());
        target.setAdultPrice(source.getAdultPrice());
        target.setChildPrice(source.getChildPrice());
        target.setStartDate(source.getStartDate());
        target.setEndDate(source.getEndDate());
        return target;
    }
}
