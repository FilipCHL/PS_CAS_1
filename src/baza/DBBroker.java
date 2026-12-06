/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.sql.Statement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import model.Knjiga;
import java.sql.ResultSet;
import model.Autor;
import model.Zanr;

/**
 *
 * @author nikol
 */


public class DBBroker {
    // OVDE KUCAMO SQL KOD ZATO NAM SLUZI OVA KLASA!
    // BROKER KOMUNICIRA SA KONTROLEROM, KONTROLER SA FORMOM!!!!!!

    public List<Knjiga> ucitajListuKnjigaIzBaze() {
        
        List<Knjiga> lista = new ArrayList<>();
       
        try {
            
            String upit = "SELECT * FROM KNJIGA K JOIN AUTOR A ON k.autorID = a.ID";
            Statement st = (Statement) Konekcija.getInstace().getConnection().createStatement();
            // st omogucava da izvrsimo sql upit!
            
            ResultSet rs = st.executeQuery(upit);
            // KAO DA SMO KLIKNULI EXECUTE U SQLLYOG
            
            while(rs.next()) {
                // SVE DOK IMAM SLEDECI RED U TABELI IZVLACI MI PODATKE!
                
                int id = rs.getInt("k.id");
                String naslov = rs.getString("k.naslov");
                int godIzdanja = rs.getInt("k.godIzdanja");
                String ISBN = rs.getString("k.isbn");
                String zanrBaza = rs.getString("zanr").trim().replace(" ", "_");
                Zanr zanr = Zanr.valueOf(zanrBaza);
                
                // promenimo string zanr u objekat tip Zanr
                
                int idA = rs.getInt("a.id");
                String ime = rs.getString("a.ime");
                String prezime = rs.getString("a.prezime");
                String biografija = rs.getString("a.biografija");
                int godRodjenja= rs.getInt("a.godinaRodjenja");
                
                Autor a = new Autor(idA, ime, prezime, godRodjenja, biografija);
                
                Knjiga k = new Knjiga(id, naslov, a, ISBN, godIzdanja, zanr);
                lista.add(k);
            }
            
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       
    }
    
     return lista;
     
     
    }

    public List<Autor> ucitajListuAutoraIzBaze() {
        List<Autor> lista = new ArrayList<>();
       
        try {
            
            String upit = "SELECT * FROM AUTOR a";
            Statement st = (Statement) Konekcija.getInstace().getConnection().createStatement();
            // st omogucava da izvrsimo sql upit!
            
            ResultSet rs = st.executeQuery(upit);
            // KAO DA SMO KLIKNULI EXECUTE U SQLLYOG
            
            while(rs.next()) {
                // SVE DOK IMAM SLEDECI RED U TABELI IZVLACI MI PODATKE!
                
                
                int idA = rs.getInt("a.id");
                String ime = rs.getString("a.ime");
                String prezime = rs.getString("a.prezime");
                String biografija = rs.getString("a.biografija");
                int godRodjenja= rs.getInt("a.godinaRodjenja");
                
                Autor a = new Autor(idA, ime, prezime, godRodjenja, biografija);
                
                lista.add(a);
            }
            
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       
    }
    
     return lista;
    }

    public void obrisiKnjigu(int id) {
        
        try {
            String upit = "DELETE FROM KNJIGA WHERE id=?"; // indeksi 1,2,3
            PreparedStatement ps = Konekcija.getInstace().getConnection().prepareStatement(upit);
            ps.setInt(1, id);
            
            ps.executeUpdate();
            Konekcija.getInstace().getConnection().commit();
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
    }

    public void dodajKnjigu(Knjiga novaKnjiga) {
        try {
            String upit = "INSERT INTO KNJIGA (id, naslov, autorID, isbn, godIzdanja, zanr)"
                    + "VALUES(?,?,?,?,?,?)";
            
            PreparedStatement ps = Konekcija.getInstace().getConnection().prepareStatement(upit);
            ps.setInt(1, novaKnjiga.getId());
            ps.setString(2, novaKnjiga.getNaslov());
            ps.setInt(3, novaKnjiga.getAutor().getId());
            ps.setString(4, novaKnjiga.getISBN());
            ps.setInt(5, novaKnjiga.getGodinaIzdanja());
            ps.setString(6, String.valueOf(novaKnjiga.getZanr()));
            
            ps.executeUpdate();
            Konekcija.getInstace().getConnection().commit();
            System.out.println("Uspesno je dodata knjiga!");
            
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void azurirajKnjigu(Knjiga knjigazaizmenu) {
        try {
            String upit = "UPDATE KNJIGA SET naslov=?, autorID=?, godIzdanja=?, zanr=? where id=?";
            
            PreparedStatement ps = Konekcija.getInstace().getConnection().prepareStatement(upit);
           
            ps.setString(1, knjigazaizmenu.getNaslov());
            ps.setInt(2, knjigazaizmenu.getAutor().getId());
            
            ps.setInt(3, knjigazaizmenu.getGodinaIzdanja());
            ps.setString(4, String.valueOf(knjigazaizmenu.getZanr()));
            ps.setInt(5, knjigazaizmenu.getId());
            
            
            ps.executeUpdate();
            Konekcija.getInstace().getConnection().commit();
            System.out.println("Uspesno je izmenjena knjiga!");
            
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
