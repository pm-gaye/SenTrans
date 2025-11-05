package com.sentrans.servlet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/image/*")
public class ImageServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "C:/projectSoutenceRessource/";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    String filePath = request.getPathInfo();

	    if (filePath == null || "/".equals(filePath)) {
	        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Nom de fichier manquant");
	        return;
	    }

	    Path path = Paths.get(UPLOAD_DIR, filePath);

	    if (Files.exists(path) && !Files.isDirectory(path)) {
	        String contentType = getServletContext().getMimeType(path.toString());
	        response.setContentType(contentType != null ? contentType : "application/octet-stream");

	        Files.copy(path, response.getOutputStream());
	    } else {
	        response.sendError(HttpServletResponse.SC_NOT_FOUND);
	    }
	}

}