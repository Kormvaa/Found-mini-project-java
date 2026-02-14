package view;

import dto.StudentRequestDto;
import dto.StudentResponseDto;
import dto.StudentUpdateDto;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentView {
    //    private final static use ban in this class only
    private final static Scanner scanner = new Scanner(System.in);

    public StudentRequestDto displayStudentCreateDto() {
        String name;
        do {
            System.out.print("Full Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) System.out.println("Name cannot be empty!");
        } while (name.isEmpty());

        String gender;
        while (true) {
            System.out.print("Gender (MALE/FEMALE): ");
            gender = scanner.nextLine().trim().toUpperCase();
            if (gender.equals("MALE") || gender.equals("FEMALE")) break;
            System.out.println("Invalid gender! Enter MALE or FEMALE.");
        }

        LocalDate date;
        while (true) {
            System.out.print("Date of Birth (yyyy-MM-dd): ");
            String dob = scanner.nextLine();
            try {
                date = LocalDate.parse(dob);
                if (date.isAfter(LocalDate.now().minusYears(4))) {
                    System.out.println("Student must be at least 4 years old!");
                } else break;
            } catch (Exception e) {
                System.out.println("Invalid date format! Use yyyy-MM-dd.");
            }
        }

        return new StudentRequestDto(name, gender, date);
    }

    public StudentUpdateDto displayStudentUpdateDto() {

        System.out.print("New Full Name (Enter to skip): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = null;

        String gender = null;
        System.out.print("New Gender (MALE/FEMALE, Enter to skip): ");
        String g = scanner.nextLine().trim().toUpperCase();
        if (!g.isEmpty()) {
            if (g.equals("MALE") || g.equals("FEMALE")) gender = g;
            else System.out.println("Invalid gender! Skipping.");
        }

        LocalDate date = null;
        System.out.print("New Date of Birth yyyy-MM-dd (Enter to skip): ");
        String dob = scanner.nextLine();
        if (!dob.isEmpty()) {
            try {
                LocalDate d = LocalDate.parse(dob);
                if (d.isAfter(LocalDate.now().minusYears(4))) {
                    System.out.println("Student must be at least 4 years old! Skipping DOB update.");
                } else date = d;
            } catch (Exception e) {
                System.out.println("Invalid date! Skipping DOB update.");
            }
        }

        return new StudentUpdateDto(name, gender, date);
    }

    public Scanner getScanner() {
        return scanner;
    }

    public String showSearchNameInput() {
        System.out.print("Enter name to search: ");
        return scanner.nextLine();
    }

    public Long showIdInput() {
        while (true) {
            System.out.print("Enter Student ID: ");
            String input = scanner.nextLine();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID! Must be a number.");
            }
        }
    }

    public int[] getPageAndLimit() {
        int page, limit;
        while (true) {
            try {
                System.out.print("Enter page number: ");
                page = Integer.parseInt(scanner.nextLine());
                if (page < 1) {
                    System.out.println("Page must be >= 1");
                    continue;
                }

                System.out.print("Enter students per page: ");
                limit = Integer.parseInt(scanner.nextLine());
                if (limit < 1) {
                    System.out.println("Limit must be >= 1");
                    continue;
                }

                return new int[]{page, limit};
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Must be a number.");
            }
        }
    }

    public void displaySingleStudent(StudentResponseDto responseDto) {
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        table.addCell("Student Information",
                new CellStyle(CellStyle.HorizontalAlign.center), 4);
        table.addCell("ID");
        table.addCell(responseDto.id().toString(), 3);
        table.addCell("Full Name");
        table.addCell(responseDto.fullName(), 3);
        table.addCell("Gender");
        table.addCell(responseDto.gender(), 3);
        table.addCell("Date of Birth");
        table.addCell(responseDto.dob().toString(), 3);
        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students) {
        Table table = new Table(4, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        String[] columns = {"ID", "FullName", "Gender", "Date of Birth"};
        for (String column : columns) {
            table.addCell(column);
        }
        students.forEach(student -> {
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dob().toString());
        });
        System.out.println(table.render());
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine)
            System.out.println(text);
        else
            System.out.print(text);
    }

    public static void printMenuAppointment() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_DOUBLE_BOX);
        table.setColumnWidth(0, 50, 100);
        table.addCell("Student Management System", cellStyle);
        table.addCell("1. Create Student 2. Show All Students  3. Delete Student by Id", cellStyle);
        table.addCell("4. Update Student by Id 5. Search Student by Name 0. Exit", cellStyle);
        print(table.render(), true);
    }

    public static void printPage() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_DOUBLE_BOX);
        table.setColumnWidth(0, 50, 100);
        table.addCell("Pagination Menu", cellStyle);
        table.addCell("1. Show all students 2. Show by page ", cellStyle);
        table.addCell("0. Exit pagination", cellStyle);
        print(table.render(), true);
    }

    public static void printOption() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_DOUBLE_BOX);
        table.setColumnWidth(0, 50, 100);
        table.addCell("Pagination Menu", cellStyle);
        table.addCell("N - Next page  P - Previous page  L - Change limit", cellStyle);
        table.addCell("G - Go to page  E - Exit pagination", cellStyle);
        print(table.render(), true);
    }

    public int showMenuAndGetOption() {
        while (true) {
            printMenuAppointment();
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();

            try {
                int option = Integer.parseInt(input);

                if (option >= 0 && option <= 5) {
                    return option;   // valid choice
                } else {
                    System.out.println("Invalid option! Please choose between 0 and 5.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

}