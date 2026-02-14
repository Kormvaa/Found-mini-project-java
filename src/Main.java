import controller.StudentController;
import db.StudentDb;
import mapper.StudentMapper;
import dao.StudentDao;
import dao.StudentDaoImpl;
import model.service.StudentService;
import model.service.StudentServiceImpl;
import view.StudentView;

public class Main {
    public static void main(String[] args) {

        StudentDb db = new StudentDb();

        StudentDao dao = new StudentDaoImpl(db);

        StudentMapper mapper = new StudentMapper();

        StudentService service = new StudentServiceImpl(dao,mapper);

        StudentView view = new StudentView();

        StudentController controller = new StudentController(view,service);

        controller.run();

    }
}