
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryGUI extends JFrame {

    // COLOURS
    private final Color CREAM = new Color(250, 246, 240);
    private final Color BLUSH = new Color(232, 213, 204);
    private final Color BROWN = new Color(121, 90, 80);
    private final Color DARK_BROWN = new Color(75, 53, 46);
    private final Color WHITE = Color.WHITE;

    private Library library = new Library();

    // DASHBOARD
    private JLabel totalBooksValue;
    private JLabel availableBooksValue;
    private JLabel issuedBooksValue;

    // NAVIGATION
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // ADD BOOK
    private JTextField bookIdField;
    private JTextField titleField;
    private JTextField authorField;

    // VIEW BOOKS
    private DefaultTableModel tableModel;
    private JTable bookTable;

    // SEARCH BOOK
    private JTextField searchField;
    private JTextArea searchResultArea;

    // ISSUE BOOK
    private JTextField issueBookIdField;
    private JTextField studentIdField;
    private JTextField studentNameField;

    // RETURN BOOK
    private JTextField returnBookIdField;

    public LibraryGUI() {

        setTitle("Book Heaven - Library Management System");
        setSize(1100, 700);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(CREAM);

        createSidebar();
        createMainContent();

        setVisible(true);
    }

    // SIDEBAR
    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(270, 700));
        sidebar.setBackground(BROWN);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(30, 18, 20, 18)
        );

        JLabel logo = new JLabel("BOOK HEAVEN");
        logo.setFont(new Font("Serif", Font.BOLD, 22));
        logo.setForeground(WHITE);

        JLabel subtitle = new JLabel("Library Management");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(BLUSH);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

        addMenuButton(sidebar, "Dashboard", "dashboard");
        addMenuButton(sidebar, "Add Book", "addBook");
        addMenuButton(sidebar, "View Books", "viewBooks");
        addMenuButton(sidebar, "Search Book", "searchBook");
        addMenuButton(sidebar, "Issue Book", "issueBook");
        addMenuButton(sidebar, "Return Book", "returnBook");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("Your little world of books");
        footer.setFont(new Font("Serif", Font.ITALIC, 13));
        footer.setForeground(BLUSH);

        sidebar.add(footer);

        add(sidebar, BorderLayout.WEST);
    }

    // NAVIGATION BUTTONS
    private void addMenuButton(
        JPanel sidebar,
        String text,
        String screen
    ) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 15));
        button.setForeground(WHITE);
        button.setBackground(BROWN);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(230, 48));
        button.setPreferredSize(new Dimension(230, 48));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 18, 10, 10)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {

            if (screen.equals("dashboard")) {
                updateDashboard();
            }

            if (screen.equals("viewBooks")) {
                updateBookTable();
            }

            if (screen.equals("searchBook")) {
                searchField.setText("");
                searchResultArea.setText("");
            }

            if (screen.equals("issueBook")) {
                clearIssueFields();
            }

            if (screen.equals("returnBook")) {
                returnBookIdField.setText("");
            }

            cardLayout.show(contentPanel, screen);
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(8));
    }

    // MAIN CONTENT
    private void createMainContent() {

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(CREAM);

        contentPanel.add(createDashboard(), "dashboard");
        contentPanel.add(createAddBookScreen(), "addBook");
        contentPanel.add(createViewBooksScreen(), "viewBooks");
        contentPanel.add(createSearchBookScreen(), "searchBook");
        contentPanel.add(createIssueBookScreen(), "issueBook");
        contentPanel.add(createReturnBookScreen(), "returnBook");

        add(contentPanel, BorderLayout.CENTER);

        updateDashboard();
    }

    // DASHBOARD
    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(20, 25));
        panel.setBackground(CREAM);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 40, 35, 40)
        );

        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(CREAM);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel welcome = new JLabel("Welcome to Book Heaven");
        welcome.setFont(new Font("Serif", Font.BOLD, 34));
        welcome.setForeground(DARK_BROWN);

        JLabel description = new JLabel(
            "Manage your library with simplicity and elegance."
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 15));
        description.setForeground(BROWN);

        headingPanel.add(welcome);
        headingPanel.add(Box.createVerticalStrut(10));
        headingPanel.add(description);

        panel.add(headingPanel, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setBackground(CREAM);

        totalBooksValue = addDashboardCard(
            cards, "TOTAL BOOKS", "0",
            "Books registered in the library"
        );

        availableBooksValue = addDashboardCard(
            cards, "AVAILABLE BOOKS", "0",
            "Books ready to be borrowed"
        );

        issuedBooksValue = addDashboardCard(
            cards, "ISSUED BOOKS", "0",
            "Books currently with students"
        );

        addDashboardCard(
            cards, "LIBRARY STATUS", "Active",
            "Your library is ready"
        );

        panel.add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "A good book is a wonderful friend."
        );
        footer.setFont(new Font("Serif", Font.ITALIC, 18));
        footer.setForeground(BROWN);
        footer.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    // DASHBOARD CARDS
    private JLabel addDashboardCard(
        JPanel panel,
        String heading,
        String value,
        String description
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(WHITE);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUSH, 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 20)
            )
        );

        JLabel title = new JLabel(heading);
        title.setFont(new Font("SansSerif", Font.BOLD, 13));
        title.setForeground(BROWN);

        JLabel number = new JLabel(value);
        number.setFont(new Font("Serif", Font.BOLD, 38));
        number.setForeground(DARK_BROWN);

        JLabel detail = new JLabel(description);
        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detail.setForeground(BROWN);

        card.add(title);
        card.add(Box.createVerticalStrut(18));
        card.add(number);
        card.add(Box.createVerticalStrut(10));
        card.add(detail);

        panel.add(card);

        return number;
    }

    // ADD BOOK SCREEN
    private JPanel createAddBookScreen() {

        JPanel panel = createScreenPanel();

        panel.add(
            createHeadingPanel(
                "Add a New Book",
                "Enter the details below to add a book to your library."
            ),
            BorderLayout.NORTH
        );

        JPanel form = createFormPanel();

        bookIdField = createTextField();
        titleField = createTextField();
        authorField = createTextField();

        form.add(createLabel("Book ID"));
        form.add(bookIdField);

        form.add(createLabel("Book Title"));
        form.add(titleField);

        form.add(createLabel("Author Name"));
        form.add(authorField);

        JPanel buttons = createButtonPanel();

        JButton addButton = new JButton("Add Book");
        styleButton(addButton, BROWN, WHITE);

        JButton clearButton = new JButton("Clear");
        styleButton(clearButton, BLUSH, DARK_BROWN);

        addButton.addActionListener(e -> addBook());
        clearButton.addActionListener(e -> clearFields());

        buttons.add(addButton);
        buttons.add(clearButton);

        form.add(buttons);

        // ENTER KEY: ID -> TITLE -> AUTHOR -> ADD
        bookIdField.addActionListener(e -> titleField.requestFocus());
        titleField.addActionListener(e -> authorField.requestFocus());
        authorField.addActionListener(e -> addBook());

        panel.add(createCenteredPanel(form), BorderLayout.CENTER);

        return panel;
    }

    // VIEW BOOKS SCREEN
    private JPanel createViewBooksScreen() {

        JPanel panel = createScreenPanel();

        panel.add(
            createHeadingPanel(
                "All Books",
                "View and manage all books in your library."
            ),
            BorderLayout.NORTH
        );

        String[] columns = {
            "Book ID", "Book Title", "Author", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = new JTable(tableModel);
        bookTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        bookTable.setRowHeight(38);
        bookTable.setBackground(WHITE);
        bookTable.setForeground(DARK_BROWN);
        bookTable.setGridColor(BLUSH);
        bookTable.setSelectionBackground(BLUSH);
        bookTable.setSelectionForeground(DARK_BROWN);

        bookTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );
        bookTable.getTableHeader().setBackground(BROWN);
        bookTable.getTableHeader().setForeground(WHITE);
        bookTable.getTableHeader().setPreferredSize(
            new Dimension(100, 42)
        );

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(BLUSH, 2)
        );
        scrollPane.getViewport().setBackground(WHITE);

        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Books");
        styleButton(refreshButton, BROWN, WHITE);
        refreshButton.addActionListener(e -> updateBookTable());

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        bottomPanel.setBackground(CREAM);
        bottomPanel.add(refreshButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // SEARCH BOOK SCREEN
    private JPanel createSearchBookScreen() {

        JPanel panel = createScreenPanel();

        panel.add(
            createHeadingPanel(
                "Find Your Book",
                "Search for a book using its ID or title."
            ),
            BorderLayout.NORTH
        );

        // OUTER BOX
        JPanel outerBox = new JPanel();
        outerBox.setLayout(
            new BoxLayout(outerBox, BoxLayout.Y_AXIS)
        );
        outerBox.setBackground(WHITE);
        outerBox.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUSH, 2),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)
            )
        );
        outerBox.setPreferredSize(new Dimension(690, 490));

        JLabel searchLabel = createLabel(
            "Enter Book ID or Book Title"
        );
        searchLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        searchField = createTextField();
        searchField.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );
        searchField.setPreferredSize(new Dimension(620, 40));
        searchField.setMaximumSize(new Dimension(620, 40));
        searchField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttons = createButtonPanel();
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton searchButton = new JButton("Search Book");
        styleButton(searchButton, BROWN, WHITE);

        JButton clearButton = new JButton("Clear");
        styleButton(clearButton, BLUSH, DARK_BROWN);

        searchButton.addActionListener(e -> searchBook());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            searchResultArea.setText("");
            searchField.requestFocus();
        });

        buttons.add(searchButton);
        buttons.add(clearButton);

        // INNER BOOK DETAILS BOX
        searchResultArea = new JTextArea();

        searchResultArea.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );
        searchResultArea.setForeground(DARK_BROWN);
        searchResultArea.setBackground(WHITE);
        searchResultArea.setEditable(false);
        searchResultArea.setLineWrap(true);
        searchResultArea.setWrapStyleWord(true);
        searchResultArea.setMargin(
            new Insets(14, 16, 14, 16)
        );
        searchResultArea.setBorder(
            BorderFactory.createLineBorder(BLUSH, 2)
        );

        // No scroll pane. The entire result area is visible.
        searchResultArea.setPreferredSize(
            new Dimension(620, 285)
        );
        searchResultArea.setMinimumSize(
            new Dimension(620, 285)
        );
        searchResultArea.setMaximumSize(
            new Dimension(620, 285)
        );
        searchResultArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        // ENTER KEY SEARCH
        searchField.addActionListener(e -> searchBook());

        outerBox.add(searchLabel);
        outerBox.add(Box.createVerticalStrut(10));
        outerBox.add(searchField);
        outerBox.add(Box.createVerticalStrut(12));
        outerBox.add(buttons);
        outerBox.add(Box.createVerticalStrut(14));
        outerBox.add(searchResultArea);

        panel.add(
            createCenteredPanel(outerBox),
            BorderLayout.CENTER
        );

        return panel;
    }

    // ISSUE BOOK SCREEN
    private JPanel createIssueBookScreen() {

        JPanel panel = createScreenPanel();

        panel.add(
            createHeadingPanel(
                "Issue a Book",
                "Enter the book and student details to issue a book."
            ),
            BorderLayout.NORTH
        );

        JPanel form = createFormPanel();

        issueBookIdField = createTextField();
        studentIdField = createTextField();
        studentNameField = createTextField();

        form.add(createLabel("Book ID"));
        form.add(issueBookIdField);

        form.add(createLabel("Student USN"));
        form.add(studentIdField);

        form.add(createLabel("Student Name"));
        form.add(studentNameField);

        JPanel buttons = createButtonPanel();

        JButton issueButton = new JButton("Issue Book");
        styleButton(issueButton, BROWN, WHITE);

        JButton clearButton = new JButton("Clear");
        styleButton(clearButton, BLUSH, DARK_BROWN);

        issueButton.addActionListener(e -> issueBook());
        clearButton.addActionListener(e -> clearIssueFields());

        buttons.add(issueButton);
        buttons.add(clearButton);

        form.add(buttons);

        // ENTER KEY: BOOK ID -> USN -> NAME -> ISSUE
        issueBookIdField.addActionListener(
            e -> studentIdField.requestFocus()
        );

        studentIdField.addActionListener(
            e -> studentNameField.requestFocus()
        );

        studentNameField.addActionListener(
            e -> issueBook()
        );

        panel.add(createCenteredPanel(form), BorderLayout.CENTER);

        return panel;
    }

    // RETURN BOOK SCREEN
    private JPanel createReturnBookScreen() {

        JPanel panel = createScreenPanel();

        panel.add(
            createHeadingPanel(
                "Return a Book",
                "Enter the Book ID to return an issued book."
            ),
            BorderLayout.NORTH
        );

        JPanel form = createFormPanel();

        returnBookIdField = createTextField();

        form.add(createLabel("Book ID"));
        form.add(returnBookIdField);

        JPanel buttons = createButtonPanel();

        JButton returnButton = new JButton("Return Book");
        styleButton(returnButton, BROWN, WHITE);

        JButton clearButton = new JButton("Clear");
        styleButton(clearButton, BLUSH, DARK_BROWN);

        returnButton.addActionListener(e -> returnBook());

        clearButton.addActionListener(e -> {
            returnBookIdField.setText("");
            returnBookIdField.requestFocus();
        });

        buttons.add(returnButton);
        buttons.add(clearButton);

        form.add(buttons);

        // ENTER KEY RETURNS BOOK
        returnBookIdField.addActionListener(e -> returnBook());

        panel.add(createCenteredPanel(form), BorderLayout.CENTER);

        return panel;
    }

    // COMMON SCREEN PANEL
    private JPanel createScreenPanel() {

        JPanel panel = new JPanel(new BorderLayout(20, 25));
        panel.setBackground(CREAM);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 40, 35, 40)
        );

        return panel;
    }

    // COMMON HEADING
    private JPanel createHeadingPanel(
        String headingText,
        String subtitleText
    ) {

        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(CREAM);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel(headingText);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(DARK_BROWN);

        JLabel subtitle = new JLabel(subtitleText);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(BROWN);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(10));
        headingPanel.add(subtitle);

        return headingPanel;
    }

    // COMMON FORM PANEL
    private JPanel createFormPanel() {

        JPanel form = new JPanel();
        form.setBackground(WHITE);
        form.setLayout(new GridLayout(0, 1, 10, 8));
        form.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUSH, 2),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
            )
        );

        form.setPreferredSize(new Dimension(520, 390));

        return form;
    }

    // CENTER A FORM
    private JPanel createCenteredPanel(JPanel form) {

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(CREAM);
        center.add(form);

        return center;
    }

    // COMMON BUTTON PANEL
    private JPanel createButtonPanel() {

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 5)
        );

        buttonPanel.setBackground(WHITE);

        return buttonPanel;
    }

    // REFRESH BOOK TABLE
    private void updateBookTable() {

        if (tableModel == null) {
            return;
        }

        tableModel.setRowCount(0);

        for (Book book : library.getBooks()) {

            String status = book.isIssued()
                ? "Issued"
                : "Available";

            tableModel.addRow(new Object[] {
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                status
            });
        }
    }

    // SEARCH BOOK OPERATION
    private void searchBook() {

        String searchText = searchField.getText().trim();

        if (searchText.isEmpty()) {

            searchResultArea.setText(
                "Please enter a Book ID or Title."
            );

            searchField.requestFocus();
            return;
        }

      
Book book = library.searchBook(searchText);

if (book != null) {

    StringBuilder result = new StringBuilder();

    result.append("BOOK DETAILS\n\n");

    result.append("Book ID       : ")
          .append(book.getBookId()).append("\n");

    result.append("Book Title    : ")
          .append(book.getTitle()).append("\n");

    result.append("Author        : ")
          .append(book.getAuthor()).append("\n");

    result.append("Status        : ")
          .append(book.isIssued() ? "ISSUED" : "AVAILABLE");

    if (book.isIssued()) {

        Student student = book.getIssuedTo();

        result.append("\n\n");
        result.append("ISSUED TO\n\n");

        if (student != null) {

            result.append("Student Name  : ")
                  .append(student.getStudentName()).append("\n");

            result.append("Student USN   : ")
                  .append(student.getStudentId());

        } else {

            result.append(
                "Student details are not available."
            );
        }
    }

    searchResultArea.setText(result.toString());
    searchResultArea.setCaretPosition(0);

} else {

    searchResultArea.setText(
        "No book found with that ID or title."
    );
}
    }
    // ISSUE BOOK OPERATION
    private void issueBook() {

        String idText = issueBookIdField.getText().trim();
        String studentId = studentIdField.getText().trim();
        String studentName = studentNameField.getText().trim();

        if (idText.isEmpty()
                || studentId.isEmpty()
                || studentName.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all the fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int id;

        try {

            id = Integer.parseInt(idText);

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive Book ID.",
                "Invalid Book ID",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String result = library.issueBook(
            id, studentId, studentName
        );

        if (result.equals("Book issued successfully!")) {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            clearIssueFields();
            updateBookTable();
            updateDashboard();

        } else {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Unable to Issue Book",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // RETURN BOOK OPERATION
    private void returnBook() {

        String idText = returnBookIdField.getText().trim();

        if (idText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter the Book ID.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int id;

        try {

            id = Integer.parseInt(idText);

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive Book ID.",
                "Invalid Book ID",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String result = library.returnBook(id);

        if (result.equals("Book returned successfully!")) {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            returnBookIdField.setText("");
            updateBookTable();
            updateDashboard();

        } else {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Unable to Return Book",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // ADD BOOK OPERATION
    private void addBook() {

        String idText = bookIdField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        if (idText.isEmpty() || title.isEmpty() || author.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all the fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int id;

        try {

            id = Integer.parseInt(idText);

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive Book ID.",
                "Invalid Book ID",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        boolean added = library.addBook(id, title, author);

        if (added) {

            JOptionPane.showMessageDialog(
                this,
                "Book added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();
            updateDashboard();
            updateBookTable();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "A book with this ID already exists.",
                "Duplicate Book ID",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // CLEAR ADD BOOK FORM
    private void clearFields() {

        bookIdField.setText("");
        titleField.setText("");
        authorField.setText("");
        bookIdField.requestFocus();
    }

    // CLEAR ISSUE BOOK FORM
    private void clearIssueFields() {

        issueBookIdField.setText("");
        studentIdField.setText("");
        studentNameField.setText("");
        issueBookIdField.requestFocus();
    }

    // UPDATE DASHBOARD
    private void updateDashboard() {

        if (totalBooksValue == null) {
            return;
        }

        int total = library.getBooks().size();
        int issued = 0;

        for (Book book : library.getBooks()) {

            if (book.isIssued()) {
                issued++;
            }
        }

        int available = total - issued;

        totalBooksValue.setText(String.valueOf(total));
        availableBooksValue.setText(String.valueOf(available));
        issuedBooksValue.setText(String.valueOf(issued));
    }

    // LABEL
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(DARK_BROWN);

        return label;
    }

    // TEXT FIELD
    private JTextField createTextField() {

        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUSH, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            )
        );

        return field;
    }

    // BUTTON STYLE
    private void styleButton(
        JButton button,
        Color background,
        Color foreground
    ) {

        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 22, 10, 22)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LibraryGUI();
        });
    }
}
