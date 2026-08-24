package TestProgect.Test;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionRepository questionService;
    private final Random random = new Random();


    public ExaminerServiceImpl(QuestionRepository questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions (int amount) {
        // 1. Получаем все вопросы из репозитория
        List<Question> allQuestions = questionService.getAll();

        // 2. Проверяем, что запрошено не больше, чем есть
        if (amount > allQuestions.size()) {
            throw new QuestionAmountException("Запрошено слишком много вопросов! Доступно: "
                    + allQuestions.size());
        }

        // 3. Выбираем случайные вопросы (без повторений)
        Set<Question> result = new HashSet<>();
        while (result.size() < amount) {
            int randomIndex = random.nextInt(allQuestions.size());
            result.add(allQuestions.get(randomIndex));
        }
        return result;
    }
}
