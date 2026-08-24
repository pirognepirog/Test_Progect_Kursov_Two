package TestProgect.Test;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class QuestionRepository {

    private final List<Question> questions = new ArrayList<>();

    public QuestionRepository(){
        // Add Test answer  http://localhost:8080/exam/java
        questions.add(new Question("Сколько будет 2 + 2?", "4"));
        questions.add(new Question("Сколько лап у собаки?", "4"));
        questions.add(new Question("Южные птицы летают или плавают?", "Летают"));
        questions.add(new Question("Как называется наша галактика?","Млечный путь"));
        questions.add(new Question("Сколько глаз у стрекозы?","28 тыс."));
        questions.add(new Question("Продолжите выражение: Собака лает ...","Ветер носит!"));
    }

    public List<Question> getAll(){
        return new ArrayList<>(questions);
    }

    public void add(Question question){
        questions.add(question);
    }

    public boolean remove(Question question){
        return questions.remove(question);
    }

    public int size(){
        return questions.size();
    }

    // метод для очистки, так как тесты падают из-за того, что в репозитории уже есть тесты, и ожидаемый
    // результат не является положительным
    public void clear() {
        questions.clear();
    }
}
