package com.example.persistency.controller;

import com.example.persistency.exception.BookNotFoundException;
import com.example.persistency.model.Book;
import com.example.persistency.model.Account;
import com.example.persistency.model.order;
import com.example.persistency.model.Role;
import com.example.persistency.repository.AccountRepository;
import jakarta.servlet.http.HttpSession;
import com.example.persistency.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@Controller
public class BookController {
    @Autowired
    BookRepository bookRepository;

    @Autowired
    AccountRepository accountRepository;



    // Get All Books
    @GetMapping({"/", "/books"})
    public String getAllBooks(Model model, HttpSession session) {
        List<Book> listBooks = bookRepository.findAll();
        System.out.println("Books: " + listBooks);
        model.addAttribute("listBooks", listBooks);
        model.addAttribute("loggedInUser", session.getAttribute("loggedInUser"));
        return "index";

    }



    @RequestMapping("/new")
    public String createBook(Model model, HttpSession session){
        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null || loggedIn.getRole() != Role.ADMIN) {
            return "accessDenied";
        }
        model.addAttribute("book", new Book());
        return "addBook";
    }

    // Create a new Book
    @PostMapping("/books")
    public String newBook(@ModelAttribute("book") Book book, Model model)
    {
        bookRepository.save(book);
        return "redirect:/books";
    }



    // Get a Single Book
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable(value = "id") Long bookId, Model model, HttpSession session) throws BookNotFoundException {

        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null || loggedIn.getRole() != Role.ADMIN) {
            return "accessDenied";
        }
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException(bookId));
        model.addAttribute("book", book);
        return "editBook";

    }

    // Update an Existing Book
    @PostMapping("/save")
    public String updateBook(@ModelAttribute("book") Book book, Model model)
            throws BookNotFoundException{
        bookRepository.save(book);
        return "redirect:/books";
    }



    // Delete a Book
    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable(value = "id") Long bookId, Model model, HttpSession session) throws BookNotFoundException {

        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null || loggedIn.getRole() != Role.ADMIN) {
            return "accessDenied";
        }
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException(bookId));
        bookRepository.delete(book);
        return "redirect:/books";
    }



    // /// /////////// CART ////////////////

    // Add book to cart by book id
    // Add book to logged-in user's cart
    @PostMapping("/cart/add/{id}")
    public String addBookToCart(@PathVariable Long id, HttpSession session) throws BookNotFoundException {
        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null) {
            return "redirect:/login"; // or your login page
        }

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        List<Book> cart = loggedIn.getCart();
        cart.add(book);
        loggedIn.setCart(cart);
        accountRepository.save(loggedIn);  // persist cart changes

        // Update session attribute to latest Account object
        session.setAttribute("loggedInUser", loggedIn);

        return "redirect:/books";
    }

    @GetMapping("/cart")
    public String showCart(HttpSession session, Model model) {
        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null) {
            return "redirect:/login";
        }

        List<Book> cart = loggedIn.getCart();
        model.addAttribute("books", cart);
        double total = cart.stream().mapToDouble(Book::getPrice).sum();
        model.addAttribute("total", total);
        model.addAttribute("loggedInUser", session.getAttribute("loggedInUser"));
        session.setAttribute("totalPrice", total);
        return "cart";
    }

    @PostMapping("/cart/remove")
    public String removeBookFromCart(@RequestParam int index, HttpSession session) {
        Account loggedIn = (Account) session.getAttribute("loggedInUser");
        if (loggedIn == null) {
            return "redirect:/login";
        }

        List<Book> cart = loggedIn.getCart();
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
            loggedIn.setCart(cart);
            accountRepository.save(loggedIn);
            session.setAttribute("loggedInUser", loggedIn);
        }
        return "redirect:/cart";
    }


    // CHECKOUT

    @PostMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        Double totalPrice = (Double) session.getAttribute("totalPrice");
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("order", new order());
        return "checkout";
    }

    @PostMapping("/submitOrder")
    public String submitOrder(@ModelAttribute("order") order orderForm, HttpSession session) {
        // You can add validation, processing, etc., here

        // Store the submitted order in session
        session.setAttribute("submittedOrder", orderForm);

        return "redirect:/orderConfirmation";
    }


//    @PostMapping("/submitOrder")
//    public String submitOrder(@ModelAttribute("order") order orderForm, HttpSession session) {
//        List<Long> bookIds = orderForm.getBookIds();
//        List<Integer> quantities = orderForm.getQuantities();
//
//        // Reduce the number of copies per book
//        for (int i = 0; i < bookIds.size(); i++) {
//            Long bookId = bookIds.get(i);
//            int qtyOrdered = quantities.get(i);
//
//            Book book = bookRepository.findById(bookId)
//                    .orElseThrow(() -> new RuntimeException("Book ID " + bookId + " not found"));
//
//            if (book.getCopies() < qtyOrdered) {
//                throw new RuntimeException("Not enough copies for " + book.getBookName());
//            }
//
//            book.setCopies(book.getCopies() - qtyOrdered);
//            bookRepository.save(book);
//        }
//
//        // Save order to session for confirmation
//        session.setAttribute("submittedOrder", orderForm);
//        return "redirect:/orderConfirmation";
//    }


    @GetMapping("/orderConfirmation")
    public String showConfirmation(HttpSession session, Model model) {
        order submittedOrder = (order) session.getAttribute("submittedOrder");

        if (submittedOrder == null) {
            return "redirect:/checkout"; // or error page
        }

        model.addAttribute("order", submittedOrder);
        return "orderConfirmation"; // the name of your confirmation page
    }
}
