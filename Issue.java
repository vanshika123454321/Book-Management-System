package com.example;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="issue")

public class Issue {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private int id;
private String uname;
private String title;

@Temporal(TemporalType.DATE)
private Date issue_date;

public Issue(){}

public Issue(String uname,String title,Date issue_date){
this.uname=uname;
this.title=title;
this.issue_date=issue_date;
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

public String getTitle(){
    return title; 
}
public void setTitle(String title){
    this.title=title; 
}

public Date getIssue_date(){
    return issue_date; 
}
public void setIssue_date(Date issue_date){
    this.issue_date=issue_date; 
}

}