package controller;

import exception.StudentException;
import dto.StudentRequestDto;
import dto.StudentResponseDto;
import dto.StudentUpdateDto;
import model.service.StudentService;
import view.StudentView;
import java.util.List;

public class StudentController {

    private final StudentView view;

    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {

        this.view = view;

        this.service = service;
    }

    public void create() {

        try {

            StudentRequestDto requestDto = view.displayStudentCreateDto();

            StudentResponseDto responseDto = service.createStudent(requestDto);

            view.displaySingleStudent(responseDto);

        } catch (StudentException e) {

            System.out.println(e.getMessage());
        }
    }

    public void showAll() {

        while (true) {
            StudentView.printPage();

            System.out.print("Choose option: ");

            String input = view.getScanner().nextLine().trim();

            switch (input) {
                case "1" -> {
                    // Show all
                    List<StudentResponseDto> all =

                            service.getAllStudents(0, Integer.MAX_VALUE);

                    view.displayStudentList(all);
                }

                case "2" -> {
                    // Show by page
                    int limit = 5;

                    int page = 1;

                    while (true) {

                        int offset = (page - 1) * limit;

                        List<StudentResponseDto> students =

                                service.getAllStudents(offset, limit);

                        if (students.isEmpty()) {

                            System.out.println("No more students.");

                            if (page > 1) page--; // go back to last valid page

                            continue;
                        }

                        System.out.println("Page " + page + " | Limit: " + limit);

                        view.displayStudentList(students);

                        StudentView.printOption();

                        System.out.print("Choose option: ");

                        String nav = view.getScanner()

                                .nextLine()

                                .trim()

                                .toLowerCase();

                        switch (nav) {

                            case "n" -> page++;

                            case "p" -> {

                                if (page > 1) page--;

                                else System.out.println("Already first page.");
                            }

                            case "l" -> {

                                System.out.print("Enter new limit per page: ");

                                try {
                                    int newLimit =

                                            Integer.parseInt(view.getScanner().nextLine().trim());

                                    if (newLimit > 0) {

                                        limit = newLimit;

                                        page = 1; // reset to first page
                                    } else {

                                        System.out.println("Limit must be greater than 0.");
                                    }
                                } catch (NumberFormatException ex) {

                                    System.out.println("Invalid number.");
                                }
                            }

                            case "g" -> {
                                //  GO TO PAGE
                                System.out.print("Enter page number: ");

                                try {
                                    int newPage =

                                            Integer.parseInt(view.getScanner().nextLine().trim());

                                    if (newPage >= 1) {

                                        page = newPage;
                                    } else {

                                        System.out.println("Page must be >= 1.");
                                    }
                                } catch (NumberFormatException ex) {

                                    System.out.println("Invalid page number.");
                                }
                            }

                            case "e" -> {
                                return; // exit pagination
                            }

                            default -> System.out.println("Invalid option!");
                        }
                    }
                }

                case "0" -> {
                    return; // exit pagination menu
                }

                default -> System.out.println("Invalid option!");
            }
        }
    }

    public void delete() {

        try {

            Long id = view.showIdInput();

            boolean removed = service.deleteId(id);

            if (removed) {

                System.out.println("Remove successfully...");

            }
        } catch (StudentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public void update() {
        try {
            Long id = view.showIdInput(); // ask ID first

            // Check existence BEFORE asking for update data
            boolean exists = service.getAllStudents(0, Integer.MAX_VALUE)

                    .stream()

                    .anyMatch(student -> student.id().equals(id));

            if (!exists) {

                System.out.println("Student with id " + id + " not found");

                return; // STOP here — do NOT ask for update fields
            }

            // Only reach here if ID exists
            StudentUpdateDto updateDto = view.displayStudentUpdateDto();

            StudentResponseDto response = service.updateById(id, updateDto);

            System.out.println("Updated successfully!");

            view.displaySingleStudent(response);

        } catch (StudentException e) {

            System.out.println(e.getMessage());
        }
    }

    public void searchByName() {

        String name = view.showSearchNameInput();

        List<StudentResponseDto> results = service.searchByName(name);

        if (results.isEmpty()) {

            System.out.println("No Students with name: " + name);

        } else {

            view.displayStudentList(results);
        }
    }

    public void run() {

        while (true) {

            int option = view.showMenuAndGetOption();

            switch (option) {

                case 1 -> create();

                case 2 -> showAll();

                case 3 -> delete();

                case 4 -> update();

                case 5 -> searchByName();

                case 0 -> {
                    System.out.println("Exit...");

                    System.exit(0);
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

}