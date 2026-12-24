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

        for (Employee employee1 : employees) {
            if (employee1.getId().equals(employee.getId())) {
                return ResponseEntity.status(400).body(new ApiResponse("An employee with that id is already exist")); //checked if employee it exists before
            }
        }

        employees.add(employee);

        return ResponseEntity.status(200).body(new ApiResponse("Employee added Successfully"));
    }

    //Update an employee
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee (@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId().equals(id)) {
                employee.setId(id);
                employees.set(i, employee);
                return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("There is no employee with that ID"));

    }

    //Delete an employee
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee (@PathVariable String id) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId().equals(id)) {
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("There is no employee with that id"));
    }

    //Showing employee with matched position
    @GetMapping("/get/position/{position}")
    public ResponseEntity<?> getEmployeeByPosition (@PathVariable String position) { //list for matched position

        ArrayList<Employee> employees1 = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getPosition().equalsIgnoreCase(position)) {
                employees1.add(employee);
                return ResponseEntity.status(200).body((employees1));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("There is no matched employee by that position"));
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

    @PutMapping("/apply_annual_leave/{id}")
    public ResponseEntity<?> applyAnnualLeave (@PathVariable String  id) {

        for (Employee employee1 : employees) {
            if (employee1.getId().equals(id)) {
                if (employee1.isOnLeave()) {
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is currently on leave"));
                }

                if (employee1.getAnnualLeave() <= 0) {
                    return ResponseEntity.status(400).body(new ApiResponse("Employee must have at least one day of annual leave remaining"));
                }

                employee1.setOnLeave(true);
                employee1.setAnnualLeave(employee1.getAnnualLeave() - 1);

                return ResponseEntity.status(200).body(new ApiResponse("Employee annual leave updated successfully"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("There is no employee with that ID"));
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

    @PutMapping("/promote/{supervisorID}/{employeeID}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String supervisorID, @PathVariable String employeeID) {

        boolean supervisor = false;

        for (Employee employee : employees) {
            if (employee.getId().equals(supervisorID)) {
                if (!employee.getPosition().equalsIgnoreCase("supervisor")) {
                    return ResponseEntity.status(400).body(new ApiResponse("The requester is not a supervisor"));
                }
                supervisor = true;
                break;
            }
        }

        if (!supervisor) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee not found with requesterId"));
        }

        for (Employee employee : employees) {
            if (employee.getId().equals(employeeID)) {
                if (employee.getAge() < 30) {

                    return ResponseEntity.status(400).body(new ApiResponse("Employee must be at least 30 years old"));
                }

                if (employee.isOnLeave()) {

                    return ResponseEntity.status(400).body(new ApiResponse("Employee shouldn't be on leave"));
                }

                employee.setPosition("supervisor");

                return ResponseEntity.status(200).body(new ApiResponse("Employee promoted to supervisor successfully"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("No employee found with that id"));
    }
}



