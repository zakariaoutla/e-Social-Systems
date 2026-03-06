package Dao;
import config.DBConnection;
import models.Employeur;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class EmployeurDao {

    public void addEmpleur(Employeur emp){

        String sql = "INSERT INTO employeurs (raisonSociale, secteurActivite) VALUES (?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setString(1, emp.getRaisonSocial());
            ps.setString(2, emp.getSecteurActivite());

           int rowadd =  ps.executeUpdate();
           if (rowadd>0){
               System.out.println("Employeurs a été enregistré avec succès!");
           }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Employeur> showEmpleur(){
        List<Employeur> employeurs = new ArrayList<>();
        String sql = "SELECT * FROM employeurs";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement prem = conn.prepareStatement(sql)) {

            ResultSet rs = prem.executeQuery();
            while (rs.next()){
                Employeur emp = new Employeur(
                        rs.getString("raisonSociale"),
                       rs.getString("secteurActivite")
                );
                emp.setId(rs.getInt("id"));
                System.out.println("DAO Found: " + emp.getRaisonSocial());
                employeurs.add(emp);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
          return employeurs;
    }

    public Employeur findById(int id){
        String sql = "SELECT * FROM employeurs WHERE id = ?";
        Employeur employeur = null;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement prem = conn.prepareStatement(sql)) {

            prem.setInt(1, id);

            ResultSet rs = prem.executeQuery();
            if (rs.next()){
                employeur = new Employeur(rs.getString("raisonSociale"), rs.getString("secteurActivite"));
                employeur.setId(rs.getInt("id"));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return employeur;
    }


}
