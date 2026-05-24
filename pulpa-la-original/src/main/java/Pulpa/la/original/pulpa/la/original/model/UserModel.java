package Pulpa.la.original.pulpa.la.original;

import jakarta.persistence.*;


@Entity
@Table(name = "user")
public class UserModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    priveta Long id;

    @Colum
    private String firstName;

    @Colum
    private String LastName;

    @Colum
    privete String email;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    Public String getFistName() {
        return firstName;
    }
    Public void SetFirstName(Long firstName) {

    }
     public Long getemail() {
        return email;
    }
    public void setId(Long email) {
        this.id = id;
    }

