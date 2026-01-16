import com.itheima.config.SpringConfig;
import com.itheima.service.BookService;
import com.itheima.service.impl.BookServiceImpl;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App2_mytest {
    public static void main(String[] args) {
        new AnnotationConfigApplicationContext(SpringConfig.class)
    }
}
