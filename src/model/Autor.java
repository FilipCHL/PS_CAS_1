/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author nikol
 */
public class Autor {
    private int id;
    private String ime;
    private String prezime;
    private int godinRodjenja;
    private String biografija;

    public Autor() {
    }

    public Autor(String ime, String prezime, int godinRodjenja, String biografija) {
        this.ime = ime;
        this.prezime = prezime;
        this.godinRodjenja = godinRodjenja;
        this.biografija = biografija;
    }
    
    public Autor(int id, String ime, String prezime, int godinRodjenja, String biografija) {
        this.ime = ime;
        this.prezime = prezime;
        this.godinRodjenja = godinRodjenja;
        this.biografija = biografija;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public int getGodinRodjenja() {
        return godinRodjenja;
    }

    public String getBiografija() {
        return biografija;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public void setGodinRodjenja(int godinRodjenja) {
        this.godinRodjenja = godinRodjenja;
    }

    public void setBiografija(String biografija) {
        this.biografija = biografija;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    

    @Override
    public String toString() {
        return ime+" "+prezime;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Autor other = (Autor) obj;
        if (this.godinRodjenja != other.godinRodjenja) {
            return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        return Objects.equals(this.prezime, other.prezime);
    }
    
    
    
}
