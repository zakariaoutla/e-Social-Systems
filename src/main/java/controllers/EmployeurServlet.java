package controllers;

import Dao.EmployeurDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Employeur;

import java.util.List;


@WebServlet("/employeur")
public class EmployeurServlet extends HttpServlet {

  private   EmployeurDao employeurDao = new EmployeurDao();

  protected void doPost(HttpServletRequest req , HttpServletResponse res){
       try {
           String raisonSocial = req.getParameter("raisonSocial");
           String secteurActivite = req.getParameter("secteurActivite");


           Employeur employeur = new Employeur(raisonSocial,secteurActivite);

           employeurDao.addEmpleur(employeur);
           System.out.println("raisonSocial: "+ raisonSocial+ "secteurActivite: "+ secteurActivite);


           res.sendRedirect("employeur");
       } catch (Exception e) {
           e.printStackTrace();
       }


  }

  protected void doGet(HttpServletRequest req,  HttpServletResponse res){
      System.out.println("Servlet: doGet is working!");
      try {
          List<Employeur> resulte = employeurDao.showEmpleur();
          req.setAttribute("employeur", resulte);

          req.getRequestDispatcher("employeur.jsp").forward(req, res);
      }catch (Exception e){
          e.printStackTrace();
      }

  }



}
