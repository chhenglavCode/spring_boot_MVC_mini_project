package kh.edu.bbu.firstspringboot.models;

import jakarta.persistence.*;
import kh.edu.bbu.firstspringboot.models.respone.ItemKeyValue;
import lombok.ToString;

import java.util.List;


@Entity
@Table(name="employees")
@ToString
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    private String name;
    private String gender;
    private String phone;
    private String status;
    @ManyToOne
    private Position position;
    @Transient
    public List<Position> positionList;
    @Transient
    public List<ItemKeyValue> genderList;
    public Employee(){

    }

    public Employee(int id, String name, String gender, String phone) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
    }

    public int getId() {
        return id;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public List<Position> getPositionList() {
        return positionList;
    }

    public void setPositionList(List<Position> positionList) {
        this.positionList = positionList;
    }

    public List<ItemKeyValue> getGenderList() {
        return genderList;
    }

    public void setGenderList(List<ItemKeyValue> genderList) {
        this.genderList = genderList;
    }
}
