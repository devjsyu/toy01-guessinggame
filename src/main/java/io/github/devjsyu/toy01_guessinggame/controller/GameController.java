package io.github.devjsyu.toy01_guessinggame.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GameController {
    @GetMapping("/game")
    public String showGamePage() {
        return "game";
    }

    @PostMapping("/game")
    public String processGamePage(@RequestParam(name = "question", required = false, defaultValue = "?") String question, Model model) {
        model.addAttribute("question", question);
        return "game";
    }
}
