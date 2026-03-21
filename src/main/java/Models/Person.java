package co.edu.cesde.ga.models;

public abstract class Person {

    protected Long userId;
    protected String documentType;
    protected String documentNumber;
    protected String firstName;
    protected String lastName;
    protected String status;

    protected Person() {
    }

    protected Person(Long userId, String documentType, String documentNumber, String firstName, String lastName, String status) {
        this.userId = userId;
        this.documentType = documentType;
        this.documentNumber = documentNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
    }