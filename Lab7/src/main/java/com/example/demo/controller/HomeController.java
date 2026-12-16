package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.example.demo.model.Count;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.MyString;
import com.example.demo.model.questions.QuestionTrueFalse;

@SessionAttributes({"count", "score"})
@Controller
public class HomeController {

    private static final int TOTAL_QUESTIONS = 5; 

    @ModelAttribute("count")
    public Count setUpCount() {
        return new Count();
    }

    @ModelAttribute("score")
    public Count setUpScore() {
        return new Count();
    }

    @GetMapping("/")
    public String home(@ModelAttribute("count") Count count, @ModelAttribute("score") Count score) {
        count.count = 0;
        score.count = 0;
        return "home";
    }

    @GetMapping({"/get_question", "/get-question"})
    public String questionForm(@ModelAttribute("count") Count count,
                               @ModelAttribute("score") Count score,
                               Model model) {
        if (count.count >= TOTAL_QUESTIONS) {
            return showResults(score, model);
        }

        GetQuestion getQuestion = new GetQuestion();
        MyString myStringObject = new MyString();
        myStringObject.setMyString(getQuestion.nextQuestion(count.count).getQuestion());

        model.addAttribute("myString", myStringObject);
        model.addAttribute("questionNumber", count.count + 1);
        model.addAttribute("totalQuestions", TOTAL_QUESTIONS);
        model.addAttribute("currentScore", score.count);

        return "question";
    }

    @PostMapping({"/get_question", "/get-question"})
    public String questionFormPOST(@ModelAttribute("count") Count count,
                                   @ModelAttribute("score") Count score,
                                   @RequestParam String answer,
                                   Model model) {
        GetQuestion getQuestion = new GetQuestion();
        QuestionTrueFalse currentQ = getQuestion.nextQuestion(count.count);

       
        Boolean answerBool = Boolean.valueOf(answer);
        if (answerBool.equals(currentQ.getAnswer())) {
            score.count = score.count + 1;
            model.addAttribute("feedback", "Correct!");
            model.addAttribute("isCorrect", true);
        } else {
            model.addAttribute("feedback", "Wrong! The correct answer was: " + currentQ.getAnswer());
            model.addAttribute("isCorrect", false);
        }

       
        count.count = count.count + 1;

        
        if (count.count >= TOTAL_QUESTIONS) {
            return showResults(score, model);
        }
        MyString myStringObject = new MyString();
        myStringObject.setMyString(getQuestion.nextQuestion(count.count).getQuestion());

        model.addAttribute("myString", myStringObject);
        model.addAttribute("questionNumber", count.count + 1);
        model.addAttribute("totalQuestions", TOTAL_QUESTIONS);
        model.addAttribute("currentScore", score.count);

        return "question";
    }

    private String showResults(Count score, Model model) {
        int percentage = (int) Math.round(((double) score.count / TOTAL_QUESTIONS) * 100);
        model.addAttribute("finalScore", score.count);
        model.addAttribute("totalQuestions", TOTAL_QUESTIONS);
        model.addAttribute("percentage", percentage);
        return "result";
    }
}