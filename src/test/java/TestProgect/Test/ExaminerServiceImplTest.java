package TestProgect.Test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
 class ExaminerServiceImplTest {

    @Mock
    private QuestionRepository questionRepository;
    @InjectMocks
    private ExaminerServiceImpl examinerService;

    private List<Question> testQuestion;

    @BeforeEach
    void setUp() {
        testQuestion = new ArrayList<>();
        testQuestion.add(new Question("Вопрос 1", "Ответ 1"));
        testQuestion.add(new Question("Вопрос 2", "Ответ 2"));
        testQuestion.add(new Question("Вопрос 3", "Ответ 3"));
        testQuestion.add(new Question("Вопрос 4", "Ответ 4"));
        testQuestion.add(new Question("Вопрос 5", "Ответ 5"));
        testQuestion.add(new Question("Вопрос 6", "Ответ 6"));
        testQuestion.add(new Question("Вопрос 7", "Ответ 7"));
        testQuestion.add(new Question("Вопрос 8", "Ответ 8"));
    }

    // ============================================
    // Тест 1: getQuestions возвращает правильное количество вопросов
    // ============================================
    @Test
    void getQuestions_shouldReturnCorrectAmount() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. Вызов метода
            Collection<Question> result = examinerService.getQuestions(2);
        // 2. Проверки
            assertEquals(2,result.size(), "Должно вернуться 2 вопроса!");
            verify(questionRepository, times(1)).getAll();
    }

    // ============================================
    // Тест 2: getQuestions возвращает уникальные вопросы (без дубликатов)
    // ============================================
    @Test
    void getQuestions_shouldReturnUniqueQuestions() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. Вызов метода
            Collection<Question> result = examinerService.getQuestions(5);

        // 2. Проверка на то, что все вопросы уникальны
            long distinctCount = result.stream().distinct().count();
            assertEquals(result.size(), distinctCount, "Все вопросы должны быть уникальны!");
    }

    // ============================================
    // Тест 3: getQuestions выбрасывает исключение, если запрошено больше вопросов, чем есть
    // ============================================
    @Test
    void getQuestions_shouldThrowException_whenAmountTooLarge() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. Проверка исплючения
            assertThrows(QuestionAmountException.class, () -> {
            examinerService.getQuestions(10); // всего создано 8 вопросов
        });
    }

    // ============================================
    // Тест 4: getQuestions возвращает случайные вопросы (случайный набор)
    // ============================================
    @Test
    void getQuestions_shouldReturnRandomQuestions() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. Вызов метода 2 раза подряд
            Collection<Question> result1 = examinerService.getQuestions(3);
            Collection<Question> result2 = examinerService.getQuestions(3);

        // 2. Проверки
        assertEquals(3,result1.size());
        assertEquals(3,result2.size());

        // Проверяем, что метод вызывался 2 раза
        verify(questionRepository, times(2)).getAll();

        // Проверяем что набор тестов не null
        assertNotNull(result1);
        assertNotNull(result2);
    }

    // ============================================
    // Тест 5: getQuestions возвращает только существующие вопросы
    // ============================================
    @Test
    void getQuestions_shouldReturnOnlyExistingQuestions() {

        // Условие
        when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. Вызов метода
        Collection<Question> result = examinerService.getQuestions(3);

        // 2. Проверяем, все ли вопросы находятся в списке
        for (Question q : result) {
            assertTrue(testQuestion.contains(q), "Вопрос должен существовать в памяти!");
        }
    }

    // ============================================
    // Тест 6: getQuestions с amount = 0 возвращает пустую коллекцию
    // ============================================
    @Test
    void getQuestions_shouldReturnEmptyCollection_whenAmountIsZero() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. вызов метода с 0
        Collection<Question> result = examinerService.getQuestions(0);

        // 2. Проверки
        assertNotNull(result);
        assertTrue(result.isEmpty(), "При запросе 0, должна вернуться пустая коллекция");
    }

    // ============================================
    // Тест 7: getQuestions с amount = 1 возвращает один вопрос
    // ============================================
    @Test
    void getQuestions_shouldReturnOneQuestion_whenAmountIsOne() {
        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. вызов метода
        Collection<Question> result = examinerService.getQuestions(1);

        // 2. Проверки
        assertEquals(1, result.size());
        assertNotNull(result.iterator().next());
        verify(questionRepository, times(1)).getAll();
    }

    // ============================================
    // Тест 8: getQuestions с amount = размеру списка возвращает все вопросы
    // ============================================
    @Test
    void getQuestions_shouldReturnAllQuestions_whenAmountEqualsSize() {

        // Условие
            when(questionRepository.getAll()).thenReturn(testQuestion);
        // 1. вызов метода
        Collection<Question> result = examinerService.getQuestions(8);

        // 2. Проверки
        assertEquals(8, result.size());
        verify(questionRepository, times(1)).getAll();
    }
    // ============================================
    // Тест 9: getQuestions когда нет вопросов в списке - выброс исключения
    // ============================================
    @Test
    void getQuestions_shouldThrowException_whenNoQuestions() {
         when(questionRepository.getAll()).thenReturn(List.of());

         assertThrows(QuestionAmountException.class, () -> {
             examinerService.getQuestions(1);
         });
    }


 }