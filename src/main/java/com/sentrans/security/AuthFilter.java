package com.sentrans.security;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*") // filtre toutes les requêtes
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
		String appURL = req.getContextPath();
        String loginURI = req.getContextPath() + "/login.xhtml";
        String homeURI = req.getContextPath() + "/home.xhtml";
        String reservationURI = req.getContextPath() + "/reserver.xhtml";
        String reserverTicketURI = req.getContextPath() + "/reserver/compagnie.xhtml";



        boolean loggedIn = (session != null && session.getAttribute("connectedPerson") != null);
        boolean loginRequest = req.getRequestURI().equals(loginURI);
        boolean imageRequest = req.getRequestURI().startsWith(req.getContextPath() + "/image/");

        boolean homeRequest = req.getRequestURI().equals(homeURI);
        boolean reservationRequest = req.getRequestURI().equals(reservationURI);
        boolean signupRequest = req.getRequestURI().contains("signup.xhtml");
        boolean reserverTicketRequest = req.getRequestURI().equals(reserverTicketURI);
        boolean resourceRequest = req.getRequestURI().startsWith(req.getContextPath() + "/javax.faces.resource/");
        if ( req.getRequestURI().equals(appURL) || loggedIn || loginRequest || resourceRequest ||homeRequest || imageRequest ||reservationRequest || reserverTicketRequest || signupRequest) {
            chain.doFilter(request, response); // continuer la chaîne
        } else {
            res.sendRedirect(loginURI); // redirection vers login
        }
    }
}