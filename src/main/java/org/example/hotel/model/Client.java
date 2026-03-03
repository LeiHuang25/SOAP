package org.example.hotel.model;

public class Client {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private CreditCard creditCard;

    public Client() {}

    public Client(String firstName, String lastName, String email, CreditCard creditCard) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.creditCard = creditCard;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public CreditCard getCreditCard() { return creditCard; }
    public void setCreditCard(CreditCard creditCard) { this.creditCard = creditCard; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}