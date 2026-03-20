package com.example;
import javax.persistence.*;

@Entity
@Table(name="user")

public class User {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private int id;
private String uname;
private String roll;

public User(){}

public User(String uname,String roll){
this.uname=uname;
this.roll=roll;
}

public int getId(){
    return id; 
}
public void setId(int id){
    this.id=id; 
}

public String getUname(){
    return uname; 
}
public void setUname(String uname){
    this.uname=uname; 
}

public String getRoll(){
    return roll; 
}
public void setRoll(String roll){
    this.roll=roll; 
}

}