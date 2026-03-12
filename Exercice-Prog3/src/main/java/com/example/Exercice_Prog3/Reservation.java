package com.example.Exercice_Prog3;



import java.time.LocalDateTime;
import java.util.Objects;


public class Reservation {


    private int id;
    private String name;
    private String numeroTel;
    private String email;
    private  int numeroChambre;
    private String descriptionChambre;
    private LocalDateTime date;



    public Reservation(int id, String name, String numeroTel, String email, int numeroChambre, String descriptionChambre, LocalDateTime date) {
        this.id = id;
        this.name = name;
        this.numeroTel = numeroTel;
        this.email = email;
        this.numeroChambre = numeroChambre;
        this.descriptionChambre = descriptionChambre;
        this.date = date;
    }
    public int getId() {
        return id;
    }

    public Reservation setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Reservation setName(String name) {
        this.name = name;
        return this;
    }

    public String getNumeroTel() {
        return numeroTel;
    }

    public Reservation setNumeroTel(String numeroTel) {
        this.numeroTel = numeroTel;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public Reservation setEmail(String email) {
        this.email = email;
        return this;
    }

    public int getNumeroChambre() {
        return numeroChambre;
    }

    public Reservation setNumeroChambre(int numeroChambre) {
        this.numeroChambre = numeroChambre;
        return this;
    }

    public String getDescriptionChambre() {
        return descriptionChambre;
    }

    public Reservation setDescriptionChambre(String descriptionChambre) {
        this.descriptionChambre = descriptionChambre;
        return this;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Reservation setDate(LocalDateTime date) {
        this.date = date;
        return this;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return id == that.id && numeroChambre == that.numeroChambre && Objects.equals(name, that.name) && Objects.equals(numeroTel, that.numeroTel) && Objects.equals(email, that.email) && Objects.equals(descriptionChambre, that.descriptionChambre) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, numeroTel, email, numeroChambre, descriptionChambre, date);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", numeroTel='" + numeroTel + '\'' +
                ", email='" + email + '\'' +
                ", numeroChambre=" + numeroChambre +
                ", descriptionChambre='" + descriptionChambre + '\'' +
                ", date=" + date +
                '}';
    }
}
