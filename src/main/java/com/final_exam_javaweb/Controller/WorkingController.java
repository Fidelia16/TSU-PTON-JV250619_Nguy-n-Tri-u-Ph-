package com.final_exam_javaweb.Controller;

import com.final_exam_javaweb.Model.working_management;
import com.final_exam_javaweb.Service.WorkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/Controller")
public class WorkingController {
    @Autowired
    private WorkingService workingService;
    @GetMapping("/findAll")
    public String findAll(Model model) {
        model.addAttribute("workings", workingService.findAll());
        return "working";
    }
    @GetMapping("/search")
    public String findByName(@RequestParam String keyword, Model model) {
        List<working_management> workings = workingService.findByName(keyword);
        model.addAttribute("workings", workings);
        model.addAttribute("keyword", keyword);
        return "search";
    }
    @GetMapping("/initCreate")
    public String initCreate(Model model) {
        model.addAttribute("working", new working_management());
        return "create";
    }
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("working") working_management working, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "create";
        }
        boolean result= workingService.create(working);
        if (result) {
            return "redirect:/Controller/findAll";
        }
        return "error";
    }
    @GetMapping("/delete")
    public String delete(@RequestParam int id) {
        boolean result= workingService.delete(id);
        if (result) {
            return "redirect:/Controller/findAll";
        }return "error";
    }
    @GetMapping("/initUpdate")
    public String initUpdate(@RequestParam int id, Model model) {
        working_management working= workingService.findById(id);
        model.addAttribute("working", working);
        return "update";
    }
    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("working") working_management working, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "update";
        }
        boolean result= workingService.update(working);
        if (result) {
            return "redirect:/Controller/findAll";
        }return "error";
    }
}
