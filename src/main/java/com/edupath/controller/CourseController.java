package com.edupath.controller;

import com.edupath.model.Course;
import com.edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.swing.*;
import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService service;
//    @Autowired private CourseService service; =
//    Spring tự động tiêm CourseService vào
//    CourseController để controller dùng mà không phải khởi tạo thủ công.
    // list + filter
    @GetMapping("/list")
    //RequestParam = lấy dữ liệu từ tham số trên URL và đưa vào biến trong controller.
    public String list(@RequestParam(name = "level", defaultValue = "ALL") String level,
                       @RequestParam(name = "fee", defaultValue = "0") double fee,
                       Model model) {
        List<Course> courses= service.filter(level, fee);
        model.addAttribute("courses", courses);
        model.addAttribute("level", level);
        model.addAttribute("fee", fee);
        return "course/list";
    }

    // chi tiet
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable ("id") String id, Model model) {
        model.addAttribute("course", service.findById(id));
        return "course/detail";
    }

    // form
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable ("id") String id, Model model) {
        model.addAttribute("course", service.findById(id));
        return "course/form";
    }

    // update
    @PostMapping("/update")
    public String update(@ModelAttribute("course") Course course) {
        service.update(course);
        return "redirect:/course/list";
    }

    // delete
    @PostMapping("/delete/{id}")
    // @PathVariable dùng để lấy giá trị nằm trong đường dẫn URL (URL path), thường là {id}
    public String delete(@PathVariable ("id") String id, RedirectAttributes ra) {
        boolean ok = service.delete(id);
        if (!ok) {
            ra.addFlashAttribute("error", "Không thể xóa! Khóa học đã có học viên");
        } else {
            ra.addFlashAttribute("success", "Xóa thành công");
        }

        return "redirect:/course/list";
    }
}
