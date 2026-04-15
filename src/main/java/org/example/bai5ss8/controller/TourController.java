package org.example.bai5ss8.controller;

import jakarta.validation.Valid;
import org.example.bai5ss8.dto.TourDto;
import org.example.bai5ss8.service.TourService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tours")
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("tourDto")) {
            model.addAttribute("tourDto", new TourDto());
        }
        model.addAttribute("savedTours", tourService.findAll());
        return "create-tour";
    }

    @PostMapping("/create")
    public String createTour(@Valid @ModelAttribute("tourDto") TourDto tourDto,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("savedTours", tourService.findAll());
            return "create-tour";
        }

        tourService.save(tourDto);
        redirectAttributes.addFlashAttribute("successMessage", "Tao moi tour thanh cong.");
        return "redirect:/tours/create";
    }
}
