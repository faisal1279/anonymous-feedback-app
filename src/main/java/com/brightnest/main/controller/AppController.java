package com.brightnest.main.controller;

import com.brightnest.main.model.Feedback;
import com.brightnest.main.service.FeedbackService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Controller
public class AppController {

    private final FeedbackService feedbackService;

    public AppController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping({"/","/home"})
    public String homePage(@RequestParam(defaultValue = "0") int page, Model model, HttpServletRequest httpServletRequest) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Feedback> feedbackPage = feedbackService.getFeedbacks(pageable);

        model.addAttribute("feedbacks", feedbackPage.getContent());
        model.addAttribute("totalPages", feedbackPage.getTotalPages());
        model.addAttribute("currentPage", page);
        if(httpServletRequest.isUserInRole("ADMIN")){
            model.addAttribute("admin", true);
        }
        return "home-page";
    }
    @GetMapping("/search")
    public String searchPage(@RequestParam String searchQuery, Model model) {
        List<Feedback> feedbacks = feedbackService.searchFeedbackByName(searchQuery);

        model.addAttribute("feedbacks", feedbacks);
        model.addAttribute("searchQuery", searchQuery);
        return "home-page";
    }
    @GetMapping("/user-dashboard")
    public String userDashboardPage(Model model,HttpServletRequest httpServletRequest) {
        String username = httpServletRequest.getUserPrincipal().getName();
        List<Feedback> feedbacks = feedbackService.searchFeedbackByUser(username);

        model.addAttribute("feedbacks", feedbacks);
        return "user-dashboard-page";
    }
    @GetMapping("/user-dashboard/search")
    public String userSearchDashboardPage(Model model,HttpServletRequest httpServletRequest,@RequestParam String searchQuery) {
        String username = httpServletRequest.getUserPrincipal().getName();
        List<Feedback> feedbacks = feedbackService.searchFeedbackByUserAndFeedback(username,searchQuery);

        model.addAttribute("feedbacks", feedbacks);
        model.addAttribute("searchQuery", searchQuery);
        model.addAttribute("searchAction", "/user-dashboard/search");


        if (httpServletRequest.getUserPrincipal() == null) {
            return "redirect:/login";
        }

        return "user-dashboard-page";
    }
    @GetMapping("/feedback/{feedbackId}")
    public String feedbackDetails(@PathVariable UUID feedbackId, Model model) {
        Feedback feedback = feedbackService.getFeedbackById(feedbackId);
        model.addAttribute("feedback", feedback);
        return "feedback-page";
    }

    @GetMapping("/feedback")
    public String postFeedbackPage(Model model) {
        model.addAttribute("feedback", new Feedback());
        model.addAttribute("mode","add");
        return "post-page";
    }
    @PostMapping("/feedback")
    public String saveFeedback(@ModelAttribute Feedback feedback, HttpServletRequest  httpServletRequest) {
        String username = httpServletRequest.getUserPrincipal().getName();
        feedback.setFeedbackBy(username);
        LocalDateTime currentTime = LocalDateTime.now();
        feedback.setCreatedAt(currentTime);
        feedbackService.saveFeedback(feedback);
        return "redirect:/user-dashboard";
    }
    @GetMapping("/feedback/{feedbackId}/edit")
    public String editFeedback(@PathVariable UUID feedbackId, Model model) {
        Feedback feedback = feedbackService.getFeedbackById(feedbackId);
        model.addAttribute("feedback", feedback);
        model.addAttribute("mode","edit");
        return "post-page";
    }
    @PostMapping("/feedback/{feedbackId}/edit")
    public String doEditFeedback(@PathVariable UUID feedbackId, @ModelAttribute Feedback feedback,HttpServletRequest httpServletRequest) {
        String username = httpServletRequest.getUserPrincipal().getName();
        feedback.setFeedbackBy(username);
        LocalDateTime currentTime = LocalDateTime.now();
        feedback.setFeedbackId(feedbackId);
        feedback.setCreatedAt(currentTime);
        feedbackService.saveFeedback(feedback);
        return "redirect:/user-dashboard";
    }
    @PostMapping("/feedback/{feedbackId}/delete")
    public String deleteFeedback(@PathVariable UUID feedbackId,HttpServletRequest   httpServletRequest) {
        feedbackService.deleteFeedbackById(feedbackId);

        if (httpServletRequest.isUserInRole("USER")) {
            return "redirect:/user-dashboard";
        } else{
            return "redirect:/";
        }
    }

}


