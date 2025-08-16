package servlet;

import dao.BookDAO;
import dao.OrderDAO;
import model.Book;
import model.Order;
import model.OrderItem;
import model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet("/createOrder")
public class CreateOrderServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String[] bookIds = request.getParameterValues("selectedBooks");
        String[] quantities = request.getParameterValues("quantity");
        if (bookIds == null || quantities == null) {
            request.setAttribute("message", "Vui lòng chọn ít nhất một cuốn sách");
            RequestDispatcher dispatcher = request.getRequestDispatcher("search.jsp");
            dispatcher.forward(request, response);
            return;
        }

        BookDAO bookDAO = new BookDAO();
        List<OrderItem> items = new ArrayList<>();
        double total = 0.0;
        for (int i = 0; i < bookIds.length; i++) {
            int bookId = Integer.parseInt(bookIds[i]);
            int quantity = Integer.parseInt(quantities[i]);
            Book book = bookDAO.selectBook(bookId);
            if (book != null && book.getStock() >= quantity) {
                OrderItem item = new OrderItem(0, bookId, quantity, book.getPrice());
                items.add(item);
                total += book.getPrice() * quantity;
            }
        }

        if (items.isEmpty()) {
            request.setAttribute("message", "Không có sách hợp lệ để tạo đơn hàng");
            RequestDispatcher dispatcher = request.getRequestDispatcher("search.jsp");
            dispatcher.forward(request, response);
            return;
        }

        Order order = new Order(user.getId(), new Date(), total, "pending");
        OrderDAO orderDAO = new OrderDAO();
        int orderId = orderDAO.createOrder(order, items);

        request.setAttribute("orderId", orderId);
        RequestDispatcher dispatcher = request.getRequestDispatcher("order.jsp");
        dispatcher.forward(request, response);
    }
}