package kh.edu.bbu.firstspringboot.models.views;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "group_v")
@Entity
public class GroupView {
    @Id
    private int id ;
    private int total_employee;
    private String name ;
    private String status ;

    public int getId() {
        return id;
    }

    public int getTotal_employee() {
        return total_employee;
    }

    public void setTotal_employee(int total_employee) {
        this.total_employee = total_employee;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
