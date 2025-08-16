package servlet;

import dao.UserDAO;
import dao.CustomerDAO;
import model.User;
import model.Customer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        User user = new User(fullname, email, password, "user");
        UserDAO userDAO = new UserDAO();
        userDAO.registerUser(user);

        // Lấy user_id vừa tạo
        User createdUser = userDAO.checkLogin(email, password);
        if (createdUser != null) {
            Customer customer = new Customer(fullname, email, phone, createdUser.getId());
            CustomerDAO customerDAO = new CustomerDAO();
            customerDAO.insertCustomer(customer);
        }

        response.sendRedirect("login.jsp");
    }
}