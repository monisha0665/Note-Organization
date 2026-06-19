package com.noteorg.controller;

import com.noteorg.model.Subject;
import com.noteorg.model.User;
import com.noteorg.repository.SubjectRepository;
import com.noteorg.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SubjectController {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/subjects/save")
    public String saveSubject(Subject subject) {
        User user = getCurrentUser();
        if (user != null) {
            subject.setUser(user);
            subjectRepository.save(subject);
        }
        return "redirect:/notes";
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userRepository.findByEmail(auth.getName()).orElse(null);
    }
}
