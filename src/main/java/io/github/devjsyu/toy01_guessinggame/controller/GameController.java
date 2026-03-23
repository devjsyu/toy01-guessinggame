package io.github.devjsyu.toy01_guessinggame.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GameController {
    @GetMapping("/game")
    public String showGamePage() {
        return "game";
    }
}
