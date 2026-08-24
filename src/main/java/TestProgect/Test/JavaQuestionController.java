package TestProgect.Test;

import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam")
public class JavaQuestionController {

    private final QuestionService questionService;


    public JavaQuestionController(QuestionService questionService){
        this.questionService = questionService;
    }

    // GET /exam/java — получить все вопросы
    //http://localhost:8080/exam/java
    @GetMapping("/java")
    public Collection<Question> getAllQuestions(){
        return questionService.getAll();
    }

    // POST /exam/java/add?question=...&answer=... — добавить вопрос
    @PostMapping("/java/add")
    // http://localhost:8080/exam/java/add?question=Сколько%20будет%202%2B2&answer=4
    public Question addQuestion(@RequestParam String question,
                                @RequestParam String answer) {
        return questionService.add(question, answer);
    }

    // DELETE /exam/java/remove?question=...&answer=... — удалить вопрос
    @DeleteMapping("/java/remove")
    public Question removeQuestion(@RequestParam String question,
                                   @RequestParam String answer) {
       return questionService.remove(new Question(question, answer));
    }


}
