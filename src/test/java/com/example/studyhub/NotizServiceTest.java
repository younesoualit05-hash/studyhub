package com.example.studyhub;
import com.example.studyhub.persistence.NotizRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class NotizServiceTest {
    @Test
    void testSpeichern() {
        NotizRepository notizRepository = new NotizRepository();
        NotizService service = new NotizService(notizRepository);
        NotizForm form = new NotizForm();

        form.setTitel("MergeSort");
        service.speichern(form);
        assertEquals(service.alleNotizen().size(), 1);
        assertEquals(service.alleNotizen().get(0).getTitel(),"MergeSort");
    }
}

