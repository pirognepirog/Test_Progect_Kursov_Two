package TestProgect.Test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {

    private JavaQuestionService questionService;

    @BeforeEach /// создаем новый экз. JavaQuestionService для старта с чистого состояния тестов
    void setUp() {
        questionService = new JavaQuestionService();
        // Очищаем репозиторий перед каждым тестом
        questionService.getQuestionRepository().clear();  // работает через геттер из JavaQuestionService
    }

    // ============================================
    // Тест 1: добавить вопрос (через String)
    // ============================================
    @Test
    void addQuestion_shouldAddQuestion() {
        // 1. Тестовые поля
        String questionText = "Сколько будет 2+2?";
        String answerText = "4";

        // 2. Вызов метода
        /// Метод add(String question, String answer) должен создать вопрос и сохранить его.
        Question result = questionService.add(questionText, answerText);

        // 3. Проверки
        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
        assertEquals(1, questionService.getAll().size());
    }

    // ============================================
    // Тест 2: добавить вопрос (через объект Question)
    // ============================================
    @Test
    void addQuestion_shouldAddQuestionObject() {
        // 1. Подготовка
        Question question = new Question("Какой цвет неба?", "Голубой");

        // 2. Вызов метода
        Question result = questionService.add(question); /// сохраняет переданный объект

        // 3. Проверки
        assertNotNull(result);
        assertEquals(question, result);
        assertEquals(1, questionService.getAll().size());
    }

    // ============================================
    // Тест 3: удалить существующий вопрос
    // ============================================
    @Test
    void removeQuestion_shouldRemoveExistingQuestion() {
        // 1. Подготовка
        Question question = new Question("Сколько будет 2+2?", "4");
        questionService.add(question);

        // 2. Вызов метода
        Question result = questionService.remove(question);

        // 3. Проверки
        assertNotNull(result);
        assertEquals(question, result);
        assertEquals(0, questionService.getAll().size());
    }

    // ============================================
    // Тест 4: удалить несуществующий вопрос - исключение
    // ============================================
    @Test
    void removeQuestion_shouldThrowException_whenQuestionNotFound() {
        // 1. Подготовка
        Question question = new Question("Несуществующий вопрос?", "Ответ");

        // 2. Вызов метода и проверка исключения
        assertThrows(IllegalArgumentException.class, () -> {
            questionService.remove(question);
        });
    }

    // ============================================
    // Тест 5: получить все вопросы
    // ============================================
    @Test
    void getAll_shouldReturnAllQuestions() {
        // 1. Подготовка
        questionService.add("Вопрос 1", "Ответ 1");
        questionService.add("Вопрос 2", "Ответ 2");

        // 2. Вызов метода
        /// getAll() должен вернуть все сохранённые вопросы
        Collection<Question> result = questionService.getAll();

        // 3. Проверки
        assertEquals(2, result.size());
    }

    // ============================================
    // Тест 6: получить случайный вопрос
    // ============================================
    @Test
    void getRandomQuestion_shouldReturnRandomQuestion() {
        // 1. Подготовка
        questionService.add("Вопрос 1", "Ответ 1");
        questionService.add("Вопрос 2", "Ответ 2");
        questionService.add("Вопрос 3", "Ответ 3");

        // 2. Вызов метода
        /// getRandomQuestion() должен вернуть один случайный из имеющихся вопросов
        Question result = questionService.getRandomQuestion();

        // 3. Проверки
        assertNotNull(result);
        assertTrue(questionService.getAll().contains(result));
    }

    // ============================================
    // Тест 7: getRandomQuestion когда вопросов нет - исключение RuntimeException
    // ============================================
    @Test
    void getRandomQuestion_shouldThrowException_whenNoQuestions() {
        assertThrows(RuntimeException.class, () -> {
            questionService.getRandomQuestion();
        });
    }

}
