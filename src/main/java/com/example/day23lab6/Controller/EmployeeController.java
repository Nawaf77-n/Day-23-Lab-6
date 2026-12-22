package com.example.day23lab6.Controller;

import com.example.day23lab6.API.ApiResponse;
import com.example.day23lab6.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList<Employee> employees = new ArrayList<>();

    //Display all employees
    @GetMapping("/get")
    public ResponseEntity<?> getEmployees () {

        if (employees.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("List is empty! Enter employee"));
        }

        return ResponseEntity.status(200).body(employees);
    }

    //Add an employee to the list
    @PostMapping("/add")
    public ResponseEntity<?> addEmployee (@RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {

            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        employees.add(employee);

        return ResponseEntity.status(200).body(new ApiResponse("Employee added Successfully"));
    }

    //Update an employee
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee (@PathVariable @Valid int id, @RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }
//
//        for (int i = 0; i <= employees.size() - 1 ; i++) {
//
//            if (employee.getId() != id) {
//                return ResponseEntity.status(400).body(new ApiResponse("Enter a valid id"));
//            }
//            if (employee.getId() == id) {
//
//                employees.set(i, employee);
//
//                return ResponseEntity.status(200).body("Employee updated successfully");
//
//            }
//
//        }

        for (Employee employee1 : employees) {

            if (employee1.getId() != id) {
                return ResponseEntity.status(400).body(new ApiResponse("Enter a valid id"));
            } else {

                employees.set(employees.indexOf(employee1.getId()), employee);

                return ResponseEntity.status(200).body("Employee updated successfully");

            }

        }

        return null;
    }

    //Delete an employee
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee (@PathVariable int id) {

        for (Employee employee : employees) {
            if (employee.getId() == id) {

                employees.remove(employee);

                return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
            }
            if (employee.getId() != id) {
                return ResponseEntity.status(400).body(new ApiResponse("Enter a valid id"));
            }
        }
        return null;

    }

    //Showing employee with matched position
    @GetMapping("/get/position/{position}")
    public ResponseEntity<?> getEmployeeByPosition (@PathVariable String position) {

        for (Employee employee : employees) {
            if (employee.getPosition().equalsIgnoreCase(position)) {
                return ResponseEntity.status(200).body((employee));
            }
        }
        return null;
    }

    //showing employees between range of ages
    @GetMapping("/get/age_range/{min}/{max}")
    public ResponseEntity<?> getEmployeeAgeRange (@PathVariable int min, @PathVariable int max) {

        ArrayList<Employee> employees1 = new ArrayList<>();

        if (min > max) {
            return ResponseEntity.status(400).body(new ApiResponse("Min shouldn't greater than max"));
        }

        for (Employee employee : employees) {
            if (employee.getAge() >= min && employee.getAge() <= max) {
                employees1.add(employee);
            }
        }

        return ResponseEntity.status(200).body(employees1);

    }

//    @PutMapping("/apply_annual_leave/{id}")
//    public ResponseEntity<?> applyAnnualLeave (@PathVariable int id, @RequestBody @Valid Employee employee, Errors errors) {
//
//        if (errors.hasErrors()) {
//
//            String message = errors.getFieldError().getDefaultMessage();
//
//            return ResponseEntity.status(400).body(message);
//
//        }
//
//        for (Employee employee1 : employees) {
//            if (employee1.getId() != id) {
//
//                return ResponseEntity.status(400).body(new ApiResponse("Enter a valid ID!"));
//            }
//            if (employee1.getId() == id && !employee1.isOnLeave() && employee1.getAnnualLeave() >= 1) {
//                employee.setOnLeave(false);
//                employee.setAnnualLeave(employee1.getAnnualLeave() - 1);
//
//                return ResponseEntity.status(200).body()
//            }
//        }
//    }

    @PutMapping("/apply_annual_leave/{id}")
    public ResponseEntity<?> applyAnnualLeave (@PathVariable int id) {

        for (Employee employee1 : employees) {
            if (employee1.getId() != id) {

                return ResponseEntity.status(400).body(new ApiResponse("Employee doesn't exist. Enter a valid ID!"));
            }
            if (employee1.getId() == id && !employee1.isOnLeave() && employee1.getAnnualLeave() >= 1) {
                employee1.setOnLeave(false);
                employee1.setAnnualLeave(employee1.getAnnualLeave() - 1);

                return ResponseEntity.status(200).body(employee1);
            }
            else {
                return ResponseEntity.status(400).body(new ApiResponse("You are not eligible")); //we should add more conditions and specify why
            }
        }

        return null;
    }

    @GetMapping("/no_annual_leave")
    public ResponseEntity<?> getNoAnnualLeave() {

        ArrayList<Employee> noLeave = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getAnnualLeave() == 0) {
                noLeave.add(employee);
            }
        }

        if (noLeave.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There is no employee with no annual leave"));
        }

        return ResponseEntity.status(200).body(noLeave);
    }

    @GetMapping("/promote")
    public ResponseEntity<?> promoteEmployee (@PathVariable int id) {

        for (Employee employee : employees) {
            if (employee.getId() == id && employee.getPosition().equalsIgnoreCase("supervisor") && employee.getAge() >= 30 && employee.isOnLeave()) {
                employee.setPosition("supervisor");
            }
        }
        return ResponseEntity.status(200).body(employees);

    }


}
