package TestProgect.Test;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final QuestionRepository questionRepository; /// зависимость
    private final Random random = new Random();

    ///  Внедряем репозиторий через конструктор
    public JavaQuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // Конструктор без параметров (для тестов)
    public JavaQuestionService() {
        this.questionRepository = new QuestionRepository();  // Создаём репозиторий внутри
    }

    @Override
    public Question add(String question, String answer){ /// 	Создаёт новый Question и добавляет в хранилище
        return add(new Question(question, answer));
    }

    @Override
    public Question add(Question question){ /// 	Добавляет готовый объект Question в хранилище
        questionRepository.add(question);   ///     Делегируем репозиторию
        return question;
    }

    @Override
    public Question remove(Question question){ /// Удаляет вопрос, если он есть, иначе — исключение
        if (!questionRepository.remove(question)){
            throw new IllegalArgumentException("Вопрос не найден!" + question);
        }
        return question;
    }

    @Override
    public Collection<Question> getAll(){   /// Возвращает копию всех вопросов
        return questionRepository.getAll(); ///     Делегируем репозиторию
    }

    @Override
    public Question getRandomQuestion() { /// Возвращает случайный вопрос, если есть, иначе — исключение
        List<Question> allQuestions = questionRepository.getAll();
        if (allQuestions.isEmpty()) {
            throw  new RuntimeException("Нет доступных вопросов!");
        }

        int index = random.nextInt(allQuestions.size());
        return allQuestions.get(index);
    }
    // геттер для тестов
    public QuestionRepository getQuestionRepository() {
        return questionRepository;
    }
}
