package com.example.crm.controller;

import com.example.crm.entity.ApplicationRequest;
import com.example.crm.entity.Course;
import com.example.crm.entity.Operator;
import com.example.crm.service.ApplicationRequestService;
import com.example.crm.service.CourseService;
import com.example.crm.service.OperatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MainController {
    private final ApplicationRequestService requestService;
    private final CourseService courseService;
    private final OperatorService operatorService;

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "home";
    }

    @GetMapping("/new-requests")
    public String newRequestsPage(Model model) {
        model.addAttribute("requests", requestService.getNewRequests());
        return "new-requests";
    }

    @GetMapping("/processed-requests")
    public String processedRequestsPage(Model model) {
        model.addAttribute("requests", requestService.getProcessedRequests());
        return "processed-requests";
    }

    @GetMapping("/add-request")
    public String addRequestPage(Model model) {
        model.addAttribute("request", new ApplicationRequest());

        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);

        System.out.println("Courses loaded: " + courses.size());
        return "add-request";
    }

    @PostMapping("/add-request")
    public String addRequest(@ModelAttribute ApplicationRequest request,
                             @RequestParam Long courseId) {
        Course course = courseService.getCourseById(courseId);
        request.setCourse(course);
        request.setHandled(false);
        requestService.saveRequest(request);
        return "redirect:/";
    }

    @GetMapping("/request/{id}")
    public String requestDetailsPage(@PathVariable Long id, Model model) {
        ApplicationRequest request = requestService.getRequestById(id);
        model.addAttribute("request", request);
        model.addAttribute("operators", operatorService.getAllOperators());
        return "request-details";
    }

    @PostMapping("/handle-request/{id}")
    public String handleRequest(@PathVariable Long id,
                                @RequestParam List<Long> operatorIds) {
        var operators = operatorIds.stream()
                .map(operatorService::getOperatorById)
                .toList();
        requestService.handleRequest(id, operators);
        return "redirect:/request/" + id;
    }

    @PostMapping("/delete-request/{id}")
    public String deleteRequest(@PathVariable Long id) {
        requestService.deleteRequest(id);
        return "redirect:/";
    }
}