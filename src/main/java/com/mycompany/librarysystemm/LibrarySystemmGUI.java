/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.librarysystemm;

/**
 *
 * @author benes
 */

import javax.swing.*; 
import javax.swing.border.EmptyBorder; 
import javax.swing.plaf.basic.BasicScrollBarUI; 
import javax.swing.table.DefaultTableCellRenderer; 
import javax.swing.table.DefaultTableModel; 
import javax.swing.table.JTableHeader; 
import javax.swing.table.TableCellRenderer; 
import java.awt.*; 
import java.awt.event.*; 
import java.awt.geom.RoundRectangle2D; 
import java.time.LocalDate; 
import java.time.LocalTime; 
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException; 
import java.time.format.ResolverStyle; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.Map;

public class LibrarySystemmGUI extends JFrame {
    
       // COLOR PALETTE 
    private static final Color SIDEBAR = new Color(222, 151, 153); 
    private static final Color CARD = new Color(177, 111, 113); 
    private static final Color LIGHT_PINK = new Color(255, 239, 239); 
    private static final Color DARK_RED = new Color(92, 28, 35); 
    private static final Color RED = new Color(174, 76, 83); 
    private static final Color WHITE = Color.WHITE; 
    private static final Color BLACK = new Color(56, 39, 41); 
    private static final Color LIGHT_GRAY = new Color(255, 250, 250); 
    private static final Color GREEN = new Color(91, 130, 103); 
 
    private static final Color ROW_LINE = new Color(235, 220, 218); 
 
    // DATA 
    private final ArrayList<User> users = new ArrayList<>(); 
    private final ArrayList<Book> books = new ArrayList<>(); 
    private final ArrayList<Transaction> transactions = new ArrayList<>(); 
    private final ArrayList<Reservation> reservations = new ArrayList<>(); 
    private final ArrayList<String> activityLogs = new ArrayList<>(); 
    private final ArrayList<String> messages = new ArrayList<>(); 
 
    private User currentUser; 
 
    // PAGE COMPONENTS 
    private CardLayout pageLayout; 
    private JPanel pagePanel; 
    private JLabel welcomeLabel; 
    private JTextField searchField; 
    private String currentSearch = ""; 
    private TabView transactionTabs; 
    private final Map<String, AppButton> navButtons = new HashMap<>(); 
 
    private DefaultTableModel booksModel; 
    private JTable booksTable; 
    private DefaultTableModel scholarlyModel; 
    private JTable scholarlyTable; 
    private DefaultTableModel borrowedModel; 
    private JTable borrowedTable; 
    private DefaultTableModel returnedModel; 
    private JTable returnedTable; 
    private DefaultTableModel bookmarkModel; 
    private JTable bookmarkTable; 
    private DefaultTableModel usersModel; 
    private JTable usersTable; 
 
    private JTextArea notificationArea; 
    private JTextArea activityArea; 
 
    private final DateTimeFormatter dateFormatter = 
            DateTimeFormatter.ofPattern("MMM dd, yyyy");
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LibrarySystemmGUI.class.getName());

    public LibrarySystemmGUI() {
          initializeData(); 
 
        setTitle("AcadLib - Library Management System");
            setSize(1920, 1080); 
        setMinimumSize(new Dimension(1280, 800)); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
 
        showLogin(); 
    }
           // INITIAL DATA 
    private void initializeData() { 
 
        users.add(new User( 
                "A001", "Admin", "Administrator", 
                "admin@gmail.com", "admin", "admin123", "Admin" 
        )); 
 
        users.add(new User( 
                "S001", "Natalia", "Superal", 
                "natalia@gmail.com", "natalia", "1234", "Student" 
        )); 
 
        books.add(new Book( 
                "9780134685991", "Effective Java", 
                "Joshua Bloch", "Programming", "Book", "Available" 
        )); 
 
        books.add(new Book( 
                "9780132350884", "Clean Code", 
                "Robert C. Martin", "Programming", "Book", "Available" 
        )); 
 
        books.add(new Book( 
                "9780262033848", "Introduction to Algorithms", 
                "Thomas H. Cormen", "Computer Science", "Book", "Available" 
        )); 
 
        books.add(new Book( 
                "9781491950357", "Designing Data-Intensive Applications", 
                "Martin Kleppmann", "Technology", "Scholarly Work", "Available" 
        )); 
 
        books.add(new Book( 
                "9780131103627", "The C Programming Language", 
                "Brian Kernighan", "Programming", "Book", "Available" 
        )); 
    } 
 
    // LOGIN 
    private void showLogin() { 
 
        getContentPane().removeAll(); 
        navButtons.clear(); 
 
        JPanel background = new JPanel(new GridBagLayout()); 
        background.setBackground(LIGHT_PINK); 
 
        RoundedPanel shell = new RoundedPanel(34, WHITE, true); 
        shell.setLayout(new GridLayout(1, 2)); 
        shell.setPreferredSize(new Dimension(930, 590)); 
 
        // brand side 
        JPanel brand = new JPanel(); 
        brand.setBackground(SIDEBAR); 
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS)); 
 
        JLabel title = new JLabel("AcadLib"); 
        title.setFont(new Font("Arial", Font.BOLD, 46)); 
        title.setForeground(WHITE); 
        title.setAlignmentX(Component.CENTER_ALIGNMENT); 
 
        JLabel subtitle = new JLabel("Academic Library System"); 
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18)); 
        subtitle.setForeground(LIGHT_PINK); 
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT); 
 
        brand.add(Box.createVerticalGlue()); 
        brand.add(title); 
        brand.add(Box.createVerticalStrut(6)); 
        brand.add(subtitle); 
        brand.add(Box.createVerticalGlue()); 
 
        // form side 
        JPanel form = new JPanel(new GridBagLayout()); 
        form.setBackground(WHITE); 
        form.setBorder(new EmptyBorder(40, 55, 46, 55)); 
 
        InputField usernameField = new InputField(); 
        InputPassword passwordField = new InputPassword(); 
 
        addLabeled(form, "Username or Email", usernameField); 
        addLabeled(form, "Password", passwordField); 
 
        AppButton loginButton = createButton("LOGIN", DARK_RED, WHITE); 
        loginButton.setFont(new Font("Arial", Font.BOLD, 16)); 
        loginButton.setPreferredSize(new Dimension(300, 50)); 
        addTo(form, loginButton, new Insets(8, 0, 12, 0)); 
 
        AppButton registerButton = 
                createButton("CREATE STUDENT ACCOUNT", CARD, DARK_RED); 
        registerButton.setPreferredSize(new Dimension(300, 46)); 
        addTo(form, registerButton, new Insets(0, 0, 0, 0)); 
 
        JLabel hint = new JLabel( 
                "Admin: admin / admin123     Student: natalia / 1234" 
        ); 
        hint.setFont(new Font("Arial", Font.PLAIN, 12)); 
        hint.setForeground(BLACK); 
        hint.setHorizontalAlignment(SwingConstants.CENTER); 
        addTo(form, hint, new Insets(24, 0, 0, 0)); 
 
        shell.add(brand); 
        shell.add(form); 
 
        loginButton.addActionListener(e -> { 
 
            String username = usernameField.getText().trim(); 
            String password = new String(passwordField.getPassword()); 
 
            User found = findUser(username, password); 
 
            if (found != null) { 
                currentUser = found; 
                addLog(currentUser.getFullName() + " logged into AcadLib."); 
                showMainApplication(); 
 
            } else { 
                JOptionPane.showMessageDialog( 
                        this, 
                        "Invalid username or password.", 
                        "Login Failed", 
                        JOptionPane.ERROR_MESSAGE 
                ); 
            } 
        }); 
 
        registerButton.addActionListener(e -> showRegistration()); 
 
        background.add(shell); 
        add(background); 
        getRootPane().setDefaultButton(loginButton); 
 
        revalidate(); 
        repaint(); 
    } 
 
    // REGISTRATION 
    private void showRegistration() { 
 
        getContentPane().removeAll(); 
 
        JPanel background = new JPanel(new GridBagLayout()); 
        background.setBackground(LIGHT_PINK); 
 
        RoundedPanel panel = new RoundedPanel(34, WHITE, true); 
        panel.setLayout(new GridBagLayout()); 
        panel.setBorder(new EmptyBorder(34, 55, 46, 55)); 
        panel.setPreferredSize(new Dimension(580, 740)); 
 
        JLabel title = new JLabel("Student Registration"); 
        title.setFont(new Font("Arial", Font.BOLD, 32)); 
        title.setForeground(DARK_RED); 
        title.setHorizontalAlignment(SwingConstants.CENTER); 
        addTo(panel, title, new Insets(0, 0, 22, 0)); 
 
        InputField idField = new InputField(); 
        InputField firstNameField = new InputField(); 
        InputField lastNameField = new InputField(); 
        InputField emailField = new InputField(); 
        InputField usernameField = new InputField(); 
        InputPassword passwordField = new InputPassword(); 
 
        addLabeled(panel, "Student ID", idField); 
        addLabeled(panel, "First Name", firstNameField); 
        addLabeled(panel, "Last Name", lastNameField); 
        addLabeled(panel, "Email", emailField); 
        addLabeled(panel, "Username", usernameField); 
        addLabeled(panel, "Password", passwordField); 
 
        AppButton registerButton = createButton("REGISTER", DARK_RED, WHITE); 
        AppButton backButton = createButton("BACK", CARD, DARK_RED); 
 
        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 16, 0)); 
        buttonRow.setOpaque(false); 
        buttonRow.add(registerButton); 
        buttonRow.add(backButton); 
        buttonRow.setPreferredSize(new Dimension(300, 48)); 
        addTo(panel, buttonRow, new Insets(10, 0, 0, 0)); 
 
        registerButton.addActionListener(e -> { 
 
            String id = idField.getText().trim(); 
            String first = firstNameField.getText().trim(); 
            String last = lastNameField.getText().trim(); 
            String email = emailField.getText().trim(); 
            String username = usernameField.getText().trim(); 
            String password = new String(passwordField.getPassword()); 
 
            if (id.isEmpty() || first.isEmpty() || last.isEmpty() 
                    || email.isEmpty() || username.isEmpty() 
                    || password.isEmpty()) { 
 
                JOptionPane.showMessageDialog( 
                        this, "Please complete all fields." 
                ); 
                return; 
            } 
 
            for (User user : users) { 
                if (user.username.equalsIgnoreCase(username) 
                        || user.id.equalsIgnoreCase(id) 
                        || user.email.equalsIgnoreCase(email)) { 
 
                    JOptionPane.showMessageDialog( 
                            this, 
                            "Student ID, email, or username already exists.", 
                            "Registration Error", 
                            JOptionPane.ERROR_MESSAGE 
                    ); 
                    return; 
                } 
            } 
 
            users.add(new User( 
                    id, first, last, email, username, password, "Student" 
            )); 
 
            JOptionPane.showMessageDialog( 
                    this, "Registration successful!" 
            ); 
 
            showLogin(); 
        }); 
 
        backButton.addActionListener(e -> showLogin()); 
 
        background.add(panel); 
        add(background); 
        getRootPane().setDefaultButton(registerButton); 
 
        revalidate(); 
        repaint(); 
    } 
 
    // MAIN APPLICATION 
    private void showMainApplication() { 
 
        getContentPane().removeAll(); 
        getRootPane().setDefaultButton(null); 
        navButtons.clear(); 
 
        JPanel mainPanel = new JPanel(new BorderLayout()); 
        mainPanel.setBackground(LIGHT_GRAY); 
 
        JPanel sidebar = createSidebar(); 
 
        pageLayout = new CardLayout(); 
        pagePanel = new JPanel(pageLayout); 
        pagePanel.setBackground(LIGHT_GRAY); 
 
        pagePanel.add(createProfileCardPage(), "ACCOUNT"); 
        if (currentUser.isAdmin()) { 
            pagePanel.add(createAdminPage(), "HOME"); 
            pagePanel.add(createAdminReservationsPage(), "ADMIN_RESERVATIONS"); 
            pagePanel.add(createAdminContentsPage(), "ADMIN_CONTENTS"); 
            pagePanel.add(createAddAdminPage(), "ADD_ADMIN"); 
            pagePanel.add(createMessagesPage(), "MESSAGES"); 
        } else { 
            pagePanel.add(createHomePage(), "HOME"); 
            pagePanel.add(createRepositoryPage(), "REPOSITORY"); 
            JPanel booksPage = createBooksPage(); booksPage.setName("BOOKS"); 
pagePanel.add(booksPage, "BOOKS"); 
            JPanel scholarlyPage = createScholarlyWorksPage(); 
scholarlyPage.setName("SCHOLARLY"); pagePanel.add(scholarlyPage, "SCHOLARLY"); 
            pagePanel.add(createTransactionsPage(), "TRANSACTIONS"); 
            pagePanel.add(createBookmarksPage(), "BOOKMARKS"); 
            pagePanel.add(createMessagesPage(), "MESSAGES"); 
        } 
 
        mainPanel.add(sidebar, BorderLayout.WEST); 
        JPanel contentArea = new JPanel(new BorderLayout(0, 12)); 
        contentArea.setBackground(LIGHT_GRAY); 
        contentArea.add(createGlobalTopBar(), BorderLayout.NORTH); 
        contentArea.add(pagePanel, BorderLayout.CENTER); 
        mainPanel.add(contentArea, BorderLayout.CENTER); 
 
        add(mainPanel); 
 
        updateWelcome(); 
        showPage("HOME"); 
 
        revalidate(); 
        repaint(); 
    } 
 
    // SIDEBAR 
    private JPanel createSidebar() { 
        JPanel sidebar = new JPanel(); 
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS)); 
        sidebar.setPreferredSize(new Dimension(205, 0)); 
        sidebar.setBackground(SIDEBAR); 
        sidebar.setBorder(new EmptyBorder(22, 12, 18, 12)); 
 
        AppButton home = navButton(sidebar, "Home", "HOME", false); 
        AppButton account = navButton(sidebar, "Account", "ACCOUNT", false); 
        home.addActionListener(e -> showPage("HOME")); 
        account.addActionListener(e -> showPage("ACCOUNT")); 
        sidebar.add(Box.createVerticalStrut(10)); 
        sidebar.add(divider()); 
        sidebar.add(Box.createVerticalStrut(10)); 
 
        if (currentUser.isAdmin()) { 
            AppButton addAdmin = navButton(sidebar, "Add Admin", "ADD_ADMIN", false); 
            AppButton messagesButton = navButton(sidebar, "Messages", "MESSAGES", false); 
            addAdmin.addActionListener(e -> showPage("ADD_ADMIN")); 
            messagesButton.addActionListener(e -> showPage("MESSAGES")); 
        } else { 
            AppButton repository = navButton(sidebar, "Repository  ▸", "REPOSITORY", false); 
            JPanel repositoryItems = new JPanel(); 
            repositoryItems.setOpaque(false); 
            repositoryItems.setLayout(new BoxLayout(repositoryItems, BoxLayout.Y_AXIS)); 
            AppButton booksButton = navButton(repositoryItems, "Books", "BOOKS", true); 
            AppButton scholarlyButton = navButton(repositoryItems, "Scholarly Works", 
"SCHOLARLY", true); 
            sidebar.add(repositoryItems); 
            repositoryItems.setVisible(false); 
            repository.addActionListener(e -> { 
                repositoryItems.setVisible(!repositoryItems.isVisible()); 
                repository.setText(repositoryItems.isVisible() ? "Repository  ▾" : "Repository  ▸"); 
                sidebar.revalidate(); sidebar.repaint(); 
            }); 
            booksButton.addActionListener(e -> showPage("BOOKS")); 
            scholarlyButton.addActionListener(e -> showPage("SCHOLARLY")); 
 
            sidebar.add(Box.createVerticalStrut(8)); 
            AppButton transactions = navButton(sidebar, "Transactions  ▸", "TRANSACTIONS", 
false); 
            JPanel transactionItems = new JPanel(); 
            transactionItems.setOpaque(false); 
            transactionItems.setLayout(new BoxLayout(transactionItems, BoxLayout.Y_AXIS)); 
            AppButton borrowed = navButton(transactionItems, "Borrowed", "BORROWED", true); 
            AppButton history = navButton(transactionItems, "History", "HISTORY", true); 
            sidebar.add(transactionItems); 
            transactionItems.setVisible(false); 
            transactions.addActionListener(e -> { 
            transactionItems.setVisible(!transactionItems.isVisible()); 
            transactions.setText(transactionItems.isVisible() ? "Transactions  ▾" : "Transactions  ▸"); 
                sidebar.revalidate(); sidebar.repaint(); 
            }); 
            borrowed.addActionListener(e -> { showPage("TRANSACTIONS"); if (transactionTabs != 
null) transactionTabs.select(0); setNavigationHighlight("BORROWED"); }); 
            history.addActionListener(e -> { showPage("TRANSACTIONS"); if (transactionTabs != 
null) transactionTabs.select(1); setNavigationHighlight("HISTORY"); }); 
            sidebar.add(Box.createVerticalStrut(8)); 
            AppButton bookmark = navButton(sidebar, "Bookmarks", "BOOKMARKS", false); 
            bookmark.addActionListener(e -> showPage("BOOKMARKS")); 
        } 
 
        sidebar.add(Box.createVerticalGlue()); 
        AppButton signOut = navButton(sidebar, "Sign Out", "SIGNOUT", false); 
        signOut.setBackground(DARK_RED); 
        signOut.addActionListener(e -> { 
            int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to sign out?", 
"Sign Out", JOptionPane.YES_NO_OPTION); 
            if (result == JOptionPane.YES_OPTION) { 
                addLog(currentUser.getFullName() + " signed out."); 
                currentUser = null; 
                showLogin(); 
            } 
        }); 
        return sidebar; 
    } 
 
    private AppButton navButton(JPanel parent, String text, String key, boolean sub) { 
        AppButton button = new AppButton(text, SIDEBAR, WHITE, new Color(255, 224, 226), 
DARK_RED); 
        button.setFont(new Font("Arial", Font.BOLD, sub ? 13 : 14)); 
        button.setToolTipText(text.replace("  ▾", "")); 
        button.setHorizontalAlignment(SwingConstants.LEFT); 
        button.setBorder(new EmptyBorder(sub ? 9 : 11, sub ? 22 : 12, sub ? 9 : 11, 8)); 
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, sub ? 38 : 42)); 
        button.setPreferredSize(new Dimension(sub ? 160 : 180, sub ? 38 : 42)); 
        button.setAlignmentX(Component.LEFT_ALIGNMENT); 
        parent.add(button); 
        parent.add(Box.createVerticalStrut(4)); 
        if (key != null) navButtons.put(key, button); 
        return button; 
    } 
 
    private void setNavigationHighlight(String key) { 
        for (AppButton b : navButtons.values()) b.setActive(false); 
        AppButton selected = navButtons.get(key); 
        if (selected != null) selected.setActive(true); 
    } 
 
    private JPanel createGlobalTopBar() { 
        JPanel top = new JPanel(new BorderLayout(22, 0)); 
        top.setOpaque(false); 
        top.setBorder(new EmptyBorder(18, 28, 4, 30)); 
 
        RoundedPanel search = new RoundedPanel(22, WHITE, true); 
        search.setOutline(CARD); 
        search.setLayout(new BorderLayout(10, 0)); 
        search.setBorder(new EmptyBorder(7, 16, 7, 16)); 
        search.setPreferredSize(new Dimension(0, 48)); 
        JLabel glass = new JLabel("⌕"); 
        glass.setFont(new Font("Arial", Font.BOLD, 25)); 
        glass.setForeground(DARK_RED); 
        search.add(glass, BorderLayout.WEST); 
        searchField = new JTextField(); 
        searchField.setText("Search"); 
        searchField.setFont(new Font("Arial", Font.PLAIN, 15)); 
        searchField.setBorder(null); 
        searchField.setOpaque(false); 
        searchField.addFocusListener(new FocusAdapter() { 
            public void focusGained(FocusEvent e) { 
                if ("Search".equals(searchField.getText())) searchField.setText(""); 
            } 
            public void focusLost(FocusEvent e) { 
                if (searchField.getText().trim().isEmpty()) searchField.setText("Search"); 
            } 
        }); 
        searchField.addActionListener(e -> performSearch()); 
        search.add(searchField, BorderLayout.CENTER); 
        top.add(search, BorderLayout.CENTER); 
 
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 8)); 
        right.setOpaque(false); 
        JLabel welcome = new JLabel("Welcome, " + 
                (currentUser == null ? "" : currentUser.firstName) + "!"); 
        welcome.setFont(new Font("Arial", Font.BOLD, 17)); 
        welcome.setForeground(Color.BLACK); 
        right.add(welcome); 
 
        if (!currentUser.isAdmin()) { 
            AppButton messages = createButton("Messages", CARD, DARK_RED); 
            messages.setPreferredSize(new Dimension(112, 40)); 
            messages.setFont(new Font("Arial", Font.BOLD, 12)); 
            messages.setBorder(new EmptyBorder(8, 8, 8, 8)); 
            messages.addActionListener(e -> showPage("MESSAGES")); 
            right.add(messages); 
        } 
 
        AppButton notifications = createButton("Notifications", CARD, DARK_RED); 
        notifications.setPreferredSize(new Dimension(132, 40)); 
        notifications.setFont(new Font("Arial", Font.BOLD, 12)); 
        notifications.setBorder(new EmptyBorder(8, 8, 8, 8)); 
        notifications.addActionListener(e -> showNotifications()); 
        right.add(notifications); 
 
        right.setPreferredSize(new Dimension(currentUser.isAdmin() ? 430 : 520, 48)); 
        right.setMinimumSize(new Dimension(currentUser.isAdmin() ? 430 : 520, 48)); 
        top.add(right, BorderLayout.EAST); 
        return top; 
    } 
 
    private JComponent divider() { 
 
        JSeparator separator = new JSeparator(); 
        separator.setForeground(mix(SIDEBAR, WHITE, 0.35)); 
        separator.setBackground(SIDEBAR); 
        separator.setAlignmentX(Component.LEFT_ALIGNMENT); 
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2)); 
 
        return separator; 
    } 
 
    // HOME PAGE 
    private JPanel createHomePage() { 
 
        JPanel panel = new JPanel(new BorderLayout(0, 26)); 
        panel.setBackground(LIGHT_GRAY); 
        panel.setBorder(new EmptyBorder(30, 36, 30, 36)); 
 
        // body 
        JPanel body = new JPanel(new BorderLayout(28, 0)); 
        body.setOpaque(false); 
 
        JPanel left = new JPanel(new BorderLayout(0, 26)); 
        left.setOpaque(false); 
 
        JPanel cards = new JPanel(new GridLayout(1, 2, 22, 0)); 
        cards.setOpaque(false); 
        cards.add(createFeatureCard("BOOKS", "📚", "BOOKS")); 
        cards.add(createFeatureCard("SCHOLARLY WORKS", "🎓", "SCHOLARLY")); 
 
        left.add(cards, BorderLayout.CENTER); 
        left.add(createProfileCardPreview(), BorderLayout.SOUTH); 
 
        JPanel guidelines = createGuidelines(); 
        guidelines.setPreferredSize(new Dimension(360, 0)); 
 
        body.add(left, BorderLayout.CENTER); 
        body.add(guidelines, BorderLayout.EAST); 
 
        panel.add(body, BorderLayout.CENTER); 
 
        return panel; 
    } 
 
    // SEARCH BAR 
    private JPanel createSearchBar() { 
 
        RoundedPanel panel = new RoundedPanel(32, WHITE, true); 
        panel.setOutline(SIDEBAR); 
        panel.setLayout(new BorderLayout(10, 0)); 
        panel.setBorder(new EmptyBorder(6, 22, 12, 24)); 
 
        JLabel icon = new JLabel("⌕"); 
        icon.setFont(new Font("Arial", Font.BOLD, 28)); 
        icon.setForeground(DARK_RED); 
        panel.add(icon, BorderLayout.WEST); 
 
        searchField = new JTextField(); 
        searchField.setText("Search"); 
        searchField.setFont(new Font("Arial", Font.BOLD, 16)); 
        searchField.setForeground(BLACK); 
        searchField.setCaretColor(DARK_RED); 
        searchField.setBackground(WHITE); 
        searchField.setBorder(null); 
        panel.add(searchField, BorderLayout.CENTER); 
 
        searchField.addFocusListener(new FocusAdapter() { 
            @Override 
            public void focusGained(FocusEvent e) { 
                if (searchField.getText().equals("Search")) { 
                    searchField.setText(""); 
                } 
            } 
 
            @Override 
            public void focusLost(FocusEvent e) { 
                if (searchField.getText().trim().isEmpty()) { 
                    searchField.setText("Search"); 
                } 
            } 
        }); 
 
        searchField.addActionListener(e -> performSearch()); 
 
        return panel; 
    } 
 
    private void performSearch() { 
        String query = searchField.getText().trim(); 
        currentSearch = query.equalsIgnoreCase("Search") ? "" : query.toLowerCase(); 
        showPage("BOOKS"); 
        if (!currentSearch.isEmpty()) { 
            boolean found = false; 
            for (Book b : books) if (matchesSearch(b)) { found = true; break; } 
            if (!found) JOptionPane.showMessageDialog(this, "No matching library content was found."); 
        } 
    } 
 
    // FEATURE CARD 
    private JPanel createFeatureCard(String title, String icon, String page) { 
 
        RoundedPanel card = new RoundedPanel(32, CARD, true); 
        card.setLayout(new BorderLayout()); 
        card.setBorder(new EmptyBorder(20, 10, 30, 16)); 
        card.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
 
        JLabel iconLabel = new JLabel(icon); 
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 100)); 
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        card.add(iconLabel, BorderLayout.CENTER); 
 
        JLabel titleLabel = new JLabel(title); 
        titleLabel.setFont(new Font("Arial", Font.BOLD, 21)); 
        titleLabel.setForeground(DARK_RED); 
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        card.add(titleLabel, BorderLayout.SOUTH); 
 
        addCardInteraction(card, CARD, page); 
 
        return card; 
    } 
 
    private void addCardInteraction(RoundedPanel card, Color base, String page) { 
 
        card.addMouseListener(new MouseAdapter() { 
            @Override 
            public void mouseClicked(MouseEvent e) { 
                showPage(page); 
            } 
 
            @Override 
            public void mouseEntered(MouseEvent e) { 
                card.setFill(mix(base, WHITE, 0.22)); 
            } 
 
            @Override 
            public void mouseExited(MouseEvent e) { 
                card.setFill(base); 
            } 
        }); 
    } 
 
    // PROFILE PREVIEW 
    private JPanel createProfileCardPreview() { 
 
        RoundedPanel panel = new RoundedPanel(32, CARD, true); 
        panel.setLayout(new BorderLayout(22, 0)); 
        panel.setBorder(new EmptyBorder(14, 28, 20, 34)); 
        panel.setPreferredSize(new Dimension(0, 135)); 
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
 
        JLabel icon = new JLabel("🪪"); 
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 72)); 
        panel.add(icon, BorderLayout.WEST); 
 
        JPanel text = new JPanel(); 
        text.setOpaque(false); 
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS)); 
 
        JLabel title = new JLabel("Library Card"); 
        title.setFont(new Font("Arial", Font.BOLD, 27)); 
        title.setForeground(DARK_RED); 
 
        JLabel name = new JLabel(currentUser.getFullName()); 
        name.setFont(new Font("Arial", Font.PLAIN, 18)); 
        name.setForeground(BLACK); 
 
        text.add(Box.createVerticalGlue()); 
        text.add(title); 
        text.add(Box.createVerticalStrut(6)); 
        text.add(name); 
        text.add(Box.createVerticalGlue()); 
 
        panel.add(text, BorderLayout.CENTER); 
 
        addCardInteraction(panel, CARD, "ACCOUNT"); 
 
        return panel; 
    } 
 
    // GUIDELINES 
    private JPanel createGuidelines() { 
 
        RoundedPanel panel = new RoundedPanel(32, LIGHT_PINK, true); 
        panel.setOutline(SIDEBAR); 
        panel.setLayout(new BorderLayout(0, 8)); 
        panel.setBorder(new EmptyBorder(26, 20, 32, 26)); 
 
        JLabel title = new JLabel("LIBRARY GUIDELINES"); 
        title.setFont(new Font("Arial", Font.BOLD, 25)); 
        title.setForeground(DARK_RED); 
        title.setHorizontalAlignment(SwingConstants.CENTER); 
        panel.add(title, BorderLayout.NORTH); 
 
        JTextArea text = new JTextArea(); 
        text.setFont(new Font("Arial", Font.PLAIN, 16)); 
        text.setForeground(BLACK); 
        text.setBackground(LIGHT_PINK); 
        text.setCaretColor(DARK_RED); 
        text.setLineWrap(true); 
        text.setWrapStyleWord(true); 
        text.setEditable(false); 
        text.setBorder(new EmptyBorder(12, 14, 10, 14)); 
 
        text.setText( 
                "1. Handle all library materials with care.\n\n" 
                + "2. Return borrowed books on time.\n\n" 
                + "3. Students may borrow up to three books at a time.\n\n" 
                + "4. A book cannot be borrowed while reserved or unavailable.\n\n" 
                + "5. Reservations are accepted until 5:00 PM.\n\n" 
                + "6. Keep your library account information updated.\n\n" 
                + "7. Respect library staff and other library users." 
        ); 
 
        JScrollPane scroll = new JScrollPane(text); 
        scroll.setBorder(null); 
        scroll.getViewport().setBackground(LIGHT_PINK); 
        styleScrollBars(scroll); 
        panel.add(scroll, BorderLayout.CENTER); 
 
        return panel; 
    } 
 
    // BOOKS PAGE 
    private JPanel createRepositoryPage() { 
        JPanel panel = pageShell("REPOSITORY"); 
        JPanel cards = new JPanel(new GridLayout(1, 2, 28, 0)); 
        cards.setOpaque(false); 
        cards.add(repositoryTile("BOOKS", "▤", "BOOKS")); 
        cards.add(repositoryTile("SCHOLARLY WORKS", "▧", "SCHOLARLY")); 
        panel.add(cards, BorderLayout.CENTER); 
        return panel; 
    } 
 
    private JPanel repositoryTile(String title, String symbol, String page) { 
        RoundedPanel tile = new RoundedPanel(28, CARD, true); 
        tile.setLayout(new BorderLayout(0, 18)); 
        tile.setBorder(new EmptyBorder(28, 24, 24, 24)); 
        JLabel icon = new JLabel(symbol, SwingConstants.CENTER); 
        icon.setFont(new Font("Serif", Font.BOLD, 116)); 
        icon.setForeground(LIGHT_PINK); 
        JLabel label = new JLabel(title, SwingConstants.CENTER); 
        label.setFont(new Font("Arial", Font.BOLD, 22)); 
        label.setForeground(WHITE); 
        tile.add(icon, BorderLayout.CENTER); 
        tile.add(label, BorderLayout.SOUTH); 
        tile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
        tile.addMouseListener(new MouseAdapter() { public void mouseClicked(MouseEvent e) 
{ showPage(page); } }); 
        return tile; 
    } 
 
    private JPanel pageShell(String title) { 
        JPanel panel = new JPanel(new BorderLayout(0, 18)); 
        panel.setBackground(LIGHT_GRAY); 
        panel.setBorder(new EmptyBorder(18, 28, 24, 28)); 
        panel.add(pageHeader(title), BorderLayout.NORTH); 
        return panel; 
    } 
 
    private JPanel createBooksPage() { 
        JPanel panel = pageShell("BOOKS"); 
        JPanel grid = new JPanel(new GridLayout(0, 2, 18, 14)); 
        grid.setOpaque(false); 
        for (Book b : books) { 
            if (b.type.equalsIgnoreCase("Book") && matchesSearch(b)) grid.add(contentCard(b)); 
        } 
        panel.add(new JScrollPane(grid), BorderLayout.CENTER); 
        return panel; 
    } 
 
    private JPanel createScholarlyWorksPage() { 
        JPanel panel = pageShell("SCHOLARLY WORKS"); 
        JPanel grid = new JPanel(new GridLayout(0, 2, 18, 14)); 
        grid.setOpaque(false); 
        for (Book b : books) { 
            if (b.type.equalsIgnoreCase("Scholarly Work") && matchesSearch(b)) 
grid.add(contentCard(b)); 
        } 
        panel.add(new JScrollPane(grid), BorderLayout.CENTER); 
        return panel; 
    } 
 
    private JPanel contentCard(Book book) { 
        RoundedPanel card = new RoundedPanel(16, WHITE, true); 
        card.setOutline(SIDEBAR); 
        card.setLayout(new BorderLayout(12, 8)); 
        card.setBorder(new EmptyBorder(12, 14, 12, 14)); 
        Dimension uniformCardSize = new Dimension(430, 150); 
        card.setPreferredSize(uniformCardSize); 
        card.setMinimumSize(uniformCardSize); 
        card.setMaximumSize(uniformCardSize); 
        JLabel cover = new JLabel("ACADLIB", SwingConstants.CENTER); 
        cover.setOpaque(true); cover.setBackground(new Color(74, 48, 49)); 
cover.setForeground(WHITE); 
        cover.setFont(new Font("Arial", Font.BOLD, 16)); cover.setPreferredSize(new 
Dimension(104, 120)); cover.setMinimumSize(new Dimension(104, 120)); 
cover.setMaximumSize(new Dimension(104, 120)); 
        JPanel details = new JPanel(); details.setOpaque(false); details.setLayout(new 
BoxLayout(details, BoxLayout.Y_AXIS)); 
        JLabel title = new JLabel("<html><b>" + book.title + "</b></html>"); 
title.setForeground(DARK_RED); title.setFont(new Font("Arial", Font.BOLD, 15)); 
        JLabel author = new JLabel("By " + book.author); author.setFont(new Font("Arial", 
Font.PLAIN, 12)); 
        JLabel genre = new JLabel("Category: " + book.genre); genre.setFont(new Font("Arial", 
Font.PLAIN, 12)); 
        JLabel status = new JLabel("Status: " + book.status); status.setFont(new Font("Arial", 
Font.BOLD, 12)); status.setForeground(book.status.equalsIgnoreCase("Available") ? GREEN : 
RED); 
        details.add(title); details.add(Box.createVerticalStrut(8)); details.add(author); 
details.add(Box.createVerticalStrut(6)); details.add(genre); 
details.add(Box.createVerticalStrut(6)); details.add(status); 
        card.add(cover, BorderLayout.WEST); card.add(details, BorderLayout.CENTER); 
        card.setToolTipText("Click to view details: " + book.isbn); 
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
        MouseAdapter openDetails = new MouseAdapter() { 
            @Override public void mouseClicked(MouseEvent e) { 
                showContentDetails(book); 
            } 
        }; 
        card.addMouseListener(openDetails); 
        details.addMouseListener(openDetails); 
        for (Component child : details.getComponents()) child.addMouseListener(openDetails); 
        cover.addMouseListener(openDetails); 
        return card; 
    } 
 
    private void showContentDetails(Book book) { 
        JPanel details = new JPanel(); 
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS)); 
        details.add(new JLabel("Title: " + book.title)); 
        details.add(new JLabel("Author: " + book.author)); 
        details.add(new JLabel("Category: " + book.genre)); 
        details.add(new JLabel("ISBN: " + book.isbn)); 
        details.add(new JLabel("Availability: " + book.status)); 
        details.setBorder(new EmptyBorder(8, 8, 8, 8)); 
        Object[] options = {"Reserve", "Bookmark", "Close"}; 
        int choice = JOptionPane.showOptionDialog(this, details, "Content Details", 
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, 
options, options[2]); 
        if (choice == 0) reserveBook(book); 
        else if (choice == 1) bookmarkBook(book); 
    } 
 
    private boolean matchesSearch(Book b) { 
        String all = (b.title + " " + b.author + " " + b.genre + " " + b.isbn).toLowerCase(); 
        return currentSearch.isEmpty() || all.contains(currentSearch); 
    } 
 
    private Book chooseContent(String kind) { 
        java.util.List<Book> choices = new ArrayList<>(); 
        for (Book b : books) if ((kind.equals("book") ? b.type.equalsIgnoreCase("Book") : 
b.type.equalsIgnoreCase("Scholarly Work"))) choices.add(b); 
        if (choices.isEmpty()) return null; 
        String[] labels = choices.stream().map(b -> b.title + " — " + b.author).toArray(String[]::new); 
        String selected = (String) JOptionPane.showInputDialog(this, "Select a " + kind + ":", 
"Select Content", JOptionPane.PLAIN_MESSAGE, null, labels, labels[0]); 
        if (selected == null) return null; 
        for (Book b : choices) if ((b.title + " — " + b.author).equals(selected)) return b; 
        return null; 
    } 
 
    private void reserveBook(Book b) { 
        if (!b.status.equalsIgnoreCase("Available") || hasActiveReservation(b.isbn)) { 
            JOptionPane.showMessageDialog(this, "This item is unavailable because it is already reserved or borrowed."); 
            return; 
        } 
        JTextField dateField = new 
JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), 12); 
        JTextField timeField = new JTextField("4:30 PM", 8); 
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8)); 
        form.add(new JLabel("Reservation date (DD/MM/YYYY):")); form.add(dateField); 
        form.add(new JLabel("Reservation time (e.g. 4:30 PM):")); form.add(timeField); 
        form.add(new JLabel("Reservation cutoff:")); form.add(new JLabel("5:00 PM")); 
        int result = JOptionPane.showConfirmDialog(this, form, "Reserve " + b.title, 
JOptionPane.OK_CANCEL_OPTION); 
        if (result != JOptionPane.OK_OPTION) return; 
        LocalDate date; 
        LocalTime time; 
        try { 
            date = LocalDate.parse(dateField.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT)); 
        } catch (DateTimeParseException ex) { 
            JOptionPane.showMessageDialog(this, "Invalid date. Use DD/MM/YYYY, for example 25/12/2026."); 
            return; 
        } 
        time = parseReservationTime(timeField.getText().trim()); 
        if (time == null) { 
            JOptionPane.showMessageDialog(this, "Invalid time. Use a format such as 4:30 PM."); 
            return; 
        } 
        if (time.isAfter(LocalTime.of(17, 0))) { 
            JOptionPane.showMessageDialog(this, "Reservations are only allowed until 5:00 PM."); 
            return; 
        } 
        reservations.add(new Reservation(currentUser.id, b.isbn, b.title, date, 
time.format(DateTimeFormatter.ofPattern("h:mm a")), "Pending")); 
        b.status = "Unavailable"; 
        addLog(currentUser.getFullName() + " requested reservation for " + b.title + " on " + date + 
" at " + time); 
        JOptionPane.showMessageDialog(this, "Reservation submitted for admin approval.\nDate: " + date + "\nTime: " + time.format(DateTimeFormatter.ofPattern("h:mm a"))); 
        refreshAllTables(); 
    } 
 
    private LocalTime parseReservationTime(String value) { 
        DateTimeFormatter[] formats = { 
            DateTimeFormatter.ofPattern("h:mm a"), 
            DateTimeFormatter.ofPattern("hh:mm a"), 
            DateTimeFormatter.ofPattern("H:mm") 
        }; 
        for (DateTimeFormatter format : formats) { 
            try { return LocalTime.parse(value.toUpperCase(), format); } 
            catch (DateTimeParseException ignored) { } 
        } 
        return null; 
    } 
 
    private boolean hasActiveReservation(String isbn) { 
        for (Reservation r : reservations) { 
            if (r.isbn.equalsIgnoreCase(isbn) 
                    && !r.status.equalsIgnoreCase("Returned")) return true; 
        } 
        return false; 
    } 
 
    private void bookmarkBook(Book b) { 
        if (!currentUser.bookmarks.contains(b.isbn)) currentUser.bookmarks.add(b.isbn); 
        addLog(currentUser.getFullName() + " bookmarked " + b.title); 
        refreshBookmarks(); 
        JOptionPane.showMessageDialog(this, "Added to bookmarks!"); 
    } 
 
    // PROFILE AND LIBRARY CARD 
    private JPanel createProfileCardPage() { 
 
        JPanel main = new JPanel(new BorderLayout(0, 24)); 
        main.setBackground(LIGHT_GRAY); 
        main.setBorder(new EmptyBorder(18, 28, 24, 28)); 
 
        main.add(pageHeader("PROFILE & LIBRARY CARD"), BorderLayout.NORTH); 
 
        JPanel content = new JPanel(new GridLayout(1, 2, 28, 0)); 
        content.setOpaque(false); 
 
        // profile 
        RoundedPanel profile = new RoundedPanel(32, LIGHT_PINK, true); 
        profile.setOutline(SIDEBAR); 
        profile.setLayout(new BoxLayout(profile, BoxLayout.Y_AXIS)); 
        profile.setBorder(new EmptyBorder(32, 40, 44, 46)); 
 
        JLabel profileTitle = new JLabel("PROFILE"); 
        profileTitle.setFont(new Font("Arial", Font.BOLD, 30)); 
        profileTitle.setForeground(DARK_RED); 
        profileTitle.setAlignmentX(Component.LEFT_ALIGNMENT); 
        profile.add(profileTitle); 
        profile.add(Box.createVerticalStrut(24)); 
 
        addProfileLabel(profile, "Student ID: " + currentUser.id); 
        addProfileLabel(profile, "Name: " + currentUser.getFullName()); 
        addProfileLabel(profile, "Email: " + currentUser.email); 
        addProfileLabel(profile, "Username: " + currentUser.username); 
        addProfileLabel(profile, "Account Type: " + currentUser.role); 
 
        profile.add(Box.createVerticalGlue()); 
 
 
        // library card 
        RoundedPanel card = new RoundedPanel(32, CARD, true); 
        card.setLayout(new BorderLayout(0, 20)); 
        card.setBorder(new EmptyBorder(32, 40, 44, 46)); 
 
        JLabel cardTitle = new JLabel((currentUser.isAdmin() ? "ADMIN" : "STUDENT") + " LIBRARY CARD"); 
        cardTitle.setFont(new Font("Arial", Font.BOLD, 22)); 
        cardTitle.setForeground(DARK_RED); 
        card.add(cardTitle, BorderLayout.NORTH); 
 
        JPanel cardBody = new JPanel(new BorderLayout(22, 0)); 
        cardBody.setOpaque(false); 
 
        JLabel icon = new JLabel("🪪"); 
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 90)); 
        icon.setVerticalAlignment(SwingConstants.TOP); 
        cardBody.add(icon, BorderLayout.WEST); 
 
        JPanel lines = new JPanel(); 
        lines.setOpaque(false); 
        lines.setLayout(new BoxLayout(lines, BoxLayout.Y_AXIS)); 
 
        addCardLabel(lines, "Name: " + currentUser.getFullName()); 
        addCardLabel(lines, "ID: " + currentUser.id); 
        addCardLabel(lines, "Role: " + currentUser.role); 
        addCardLabel(lines, "Status: ACTIVE"); 
 
        cardBody.add(lines, BorderLayout.CENTER); 
        card.add(cardBody, BorderLayout.CENTER); 
 
        JPanel idActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0)); 
        idActions.setOpaque(false); 
        AppButton fullScreen = createButton("VIEW CARD", CARD, DARK_RED); 
        fullScreen.setPreferredSize(new Dimension(105, 34)); 
        fullScreen.setMaximumSize(new Dimension(105, 34)); 
        idActions.add(fullScreen); 
        card.add(idActions, BorderLayout.SOUTH); 
        fullScreen.addActionListener(e -> showLibraryCardPreview()); 
 
        RoundedPanel numberStrip = new RoundedPanel(20, LIGHT_PINK); 
        numberStrip.setLayout(new BorderLayout()); 
        numberStrip.setBorder(new EmptyBorder(12, 20, 12, 20)); 
 
        JLabel cardNumber = new JLabel("CARD NO. " + currentUser.id); 
        cardNumber.setFont(new Font("Arial", Font.BOLD, 18)); 
        cardNumber.setForeground(DARK_RED); 
        numberStrip.add(cardNumber, BorderLayout.CENTER); 
 
        card.add(numberStrip, BorderLayout.SOUTH); 
 
        content.add(profile); 
        content.add(card); 
 
        main.add(content, BorderLayout.CENTER); 
 
        return main; 
    } 
 
    private void exportLibraryCard() { 
        JFileChooser chooser = new JFileChooser(); 
        chooser.setSelectedFile(new java.io.File("AcadLib_ID_" + currentUser.id + ".txt")); 
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) { 
            try (java.io.PrintWriter out = new java.io.PrintWriter(chooser.getSelectedFile())) { 
                out.println("ACADLIB " + (currentUser.isAdmin() ? "ADMIN" : "STUDENT") + " LIBRARY CARD"); 
                out.println("Name: " + currentUser.getFullName()); 
                out.println((currentUser.isAdmin() ? "Admin ID: " : "Student ID: ") + currentUser.id); 
                out.println("Program: Diploma in Information Technology"); 
                out.println("Status: ACTIVE"); 
                JOptionPane.showMessageDialog(this, "Library ID details exported."); 
            } catch (java.io.IOException ex) { JOptionPane.showMessageDialog(this, "Could not save the ID file: " + ex.getMessage()); } 
        } 
    } 
 
    private void showLibraryCardPreview() { 
        JPanel preview = new JPanel(new BorderLayout(12, 12)); 
        preview.setBackground(LIGHT_PINK); preview.setBorder(new EmptyBorder(28, 34, 28, 
34)); 
        JLabel heading = new JLabel("ACADLIB • " + (currentUser.isAdmin() ? "ADMIN" : 
"STUDENT") + " LIBRARY CARD", SwingConstants.CENTER); 
        heading.setFont(new Font("Arial", Font.BOLD, 24)); heading.setForeground(DARK_RED); 
        JLabel details = new JLabel("<html><center><h2>" + currentUser.getFullName() + "</h2>" + currentUser.id + "<br>Diploma in Information Technology<br>ACTIVE MEMBER</center></html>", SwingConstants.CENTER); 
        details.setFont(new Font("Arial", Font.PLAIN, 20)); preview.add(heading, 
BorderLayout.NORTH); preview.add(details, BorderLayout.CENTER); 
        JOptionPane.showMessageDialog(this, preview, "Library ID", 
JOptionPane.PLAIN_MESSAGE); 
    } 
 
    private void addProfileLabel(JPanel panel, String text) { 
 
        JLabel label = new JLabel(text); 
        label.setFont(new Font("Arial", Font.PLAIN, 18)); 
        label.setForeground(BLACK); 
        label.setAlignmentX(Component.LEFT_ALIGNMENT); 
        label.setBorder(new EmptyBorder(0, 0, 0, 0)); 
        panel.add(label); 
        panel.add(Box.createVerticalStrut(20)); 
    } 
 
    private void addCardLabel(JPanel panel, String text) { 
 
        JLabel label = new JLabel(text); 
        label.setFont(new Font("Arial", Font.BOLD, 17)); 
        label.setForeground(DARK_RED); 
        label.setAlignmentX(Component.LEFT_ALIGNMENT); 
        panel.add(label); 
        panel.add(Box.createVerticalStrut(16)); 
    } 
 
    // TRANSACTIONS 
    private JPanel createTransactionsPage() { 
 
        JPanel panel = new JPanel(new BorderLayout(0, 16)); 
        panel.setBackground(LIGHT_GRAY); 
        panel.setBorder(new EmptyBorder(18, 28, 24, 28)); 
 
        panel.add(pageHeader("TRANSACTIONS"), BorderLayout.NORTH); 
 
        borrowedModel = new DefaultTableModel( 
                new Object[]{"ISBN", "Book", "Date Borrowed", "Due Date", "Status"}, 0 
        ); 
 
        borrowedTable = new JTable(borrowedModel); 
        styleTable(borrowedTable); 
 
        returnedModel = new DefaultTableModel( 
                new Object[]{"ISBN", "Book", "Date", "Activity", "Status"}, 0 
        ); 
 
        returnedTable = new JTable(returnedModel); 
        styleTable(returnedTable); 
 
        transactionTabs = new TabView( 
                new String[]{"BORROWED", "HISTORY"}, 
                new JComponent[]{tableCard(borrowedTable), tableCard(returnedTable)} 
        ); 
 
        panel.add(transactionTabs, BorderLayout.CENTER); 
 
        AppButton returnButton = 
                createButton("RETURN SELECTED BOOK", DARK_RED, WHITE); 
        returnButton.addActionListener(e -> returnSelectedBook()); 
 
        AppButton refresh = createButton("REFRESH", CARD, DARK_RED); 
        refresh.addActionListener(e -> refreshTransactions()); 
 
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6)); 
        bottom.setOpaque(false); 
        bottom.add(returnButton); 
        bottom.add(refresh); 
 
        panel.add(bottom, BorderLayout.SOUTH); 
 
        refreshTransactions(); 
 
        return panel; 
    } 
 
    // BOOKMARKS 
    private JPanel createBookmarksPage() { 
 
        JPanel panel = new JPanel(new BorderLayout(0, 16)); 
        panel.setBackground(LIGHT_GRAY); 
        panel.setBorder(new EmptyBorder(18, 28, 24, 28)); 
 
        panel.add(pageHeader("BOOKMARKS"), BorderLayout.NORTH); 
 
        bookmarkModel = new DefaultTableModel( 
                new Object[]{"ISBN", "Title", "Author", "Genre"}, 0 
        ); 
 
        bookmarkTable = new JTable(bookmarkModel); 
        styleTable(bookmarkTable); 
        panel.add(tableCard(bookmarkTable), BorderLayout.CENTER); 
 
        AppButton remove = createButton("REMOVE BOOKMARK", RED, WHITE); 
        remove.addActionListener(e -> removeBookmark()); 
 
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6)); 
        bottom.setOpaque(false); 
        bottom.add(remove); 
 
        panel.add(bottom, BorderLayout.SOUTH); 
 
        refreshBookmarks(); 
 
        return panel; 
    } 
 
    // ADMIN DASHBOARD AND MANAGEMENT SCREENS 
    private JPanel createAdminPage() { 
        JPanel panel = pageShell("ADMIN DASHBOARD"); 
        JPanel tiles = new JPanel(new GridLayout(1, 2, 22, 0)); tiles.setOpaque(false); 
        tiles.add(adminTile("MANAGE RESERVATION", "▣", "ADMIN_RESERVATIONS")); 
        tiles.add(adminTile("MANAGE CONTENTS", "▦", "ADMIN_CONTENTS")); 
        panel.add(tiles, BorderLayout.CENTER); 
        return panel; 
    } 
 
    private JPanel adminTile(String label, String symbol, String page) { 
        RoundedPanel tile = new RoundedPanel(24, CARD, true); tile.setLayout(new 
BorderLayout(0, 16)); 
        tile.setBorder(new EmptyBorder(24, 18, 24, 18)); 
        JLabel icon = new JLabel(symbol, SwingConstants.CENTER); icon.setFont(new 
Font("Arial", Font.BOLD, 78)); icon.setForeground(LIGHT_PINK); 
        JLabel text = new JLabel("<html><center>" + label + "</center></html>", 
SwingConstants.CENTER); text.setFont(new Font("Arial", Font.BOLD, 18)); 
text.setForeground(WHITE); 
        tile.add(icon, BorderLayout.CENTER); tile.add(text, BorderLayout.SOUTH); 
tile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
        tile.addMouseListener(new MouseAdapter() { public void mouseClicked(MouseEvent e) 
{ showPage(page); } }); return tile; 
    } 
 
    private JPanel createAdminReservationsPage() { 
        JPanel panel = pageShell("MANAGE RESERVATION"); 
        DefaultTableModel model = new DefaultTableModel(new Object[]{"#", "TITLE", "USER", 
"RESERVATION DATE", "TIME", "UPDATE STATUS"}, 0) { public boolean isCellEditable(int r,int 
c){return false;} }; 
        JTable table = new JTable(model); styleTable(table); 
        Runnable refresh = () -> { 
            model.setRowCount(0); 
            int i = 1; 
            for (Reservation r : reservations) { 
                User u = findUser(r.userId); 
                model.addRow(new Object[]{i++, r.title, u == null ? r.userId : u.getFullName(), r.date, 
r.time, r.status}); 
            } 
        }; 
        refresh.run(); panel.add(tableCard(table), BorderLayout.CENTER); 
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT,10,4)); 
actions.setOpaque(false); 
        JComboBox<String> status = new JComboBox<>(new String[]{"Accepted", "Borrowed", 
"To Return", "Returned"}); 
        styleCombo(status); 
        AppButton update = createButton("UPDATE STATUS", GREEN, WHITE), back = 
createButton("BACK", CARD, DARK_RED); 
        actions.add(status); actions.add(update); actions.add(back); panel.add(actions, 
BorderLayout.SOUTH); 
        update.addActionListener(e -> updateReservationStatus(table, model, 
status.getSelectedItem().toString(), refresh)); 
        back.addActionListener(e -> showPage("HOME")); 
        return panel; 
    } 
 
    private void updateReservationStatus(JTable table, DefaultTableModel model, String status, 
Runnable refresh) { 
        int row = table.getSelectedRow(); 
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a reservation first."); return; } 
        int index = table.convertRowIndexToModel(row); 
        int n = Integer.parseInt(model.getValueAt(index, 0).toString()) - 1; 
        if (n >= 0 && n < reservations.size()) { 
            Reservation r = reservations.get(n); 
            r.status = status; 
            Book b = findBook(r.isbn); 
            if (b != null) b.status = status.equals("Returned") ? "Available" : "Unavailable"; 
            addLog("Admin updated reservation for " + r.title + " to " + status); 
            User reservationOwner = findUser(r.userId); 
            if (reservationOwner != null) { 
                reservationOwner.notifications.add( 
                        "Your reservation for '" + r.title + "' is now " + status + "." 
                ); 
            } 
            refresh.run(); 
            refreshAllTables(); 
        } 
    } 
 
    private JPanel createAdminContentsPage() { 
        JPanel panel = pageShell("MANAGE CONTENTS"); 
        DefaultTableModel model = new DefaultTableModel(new Object[]{"CATEGORY", "TITLE", 
"AUTHOR", "YEAR", "UPDATE STATUS", "UPDATE"},0){public boolean isCellEditable(int r,int c)
{return false;}}; 
        JTable table=new JTable(model); styleTable(table); 
        Runnable refresh=()->{model.setRowCount(0); for(Book b:books) model.addRow(new 
Object[]{b.type,b.title,b.author,"2026",b.status,"Edit"});}; refresh.run(); 
        panel.add(tableCard(table),BorderLayout.CENTER); 
        JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT,10,4)); 
actions.setOpaque(false); 
        AppButton add=createButton("ADD NEW",DARK_RED,WHITE), 
edit=createButton("EDIT",DARK_RED,WHITE), 
remove=createButton("REMOVE",DARK_RED,WHITE), 
back=createButton("BACK",CARD,DARK_RED); 
        actions.add(add); actions.add(edit); actions.add(remove); actions.add(back); 
panel.add(actions,BorderLayout.SOUTH); 
        add.addActionListener(e->{showBookForm(null);refresh.run();}); 
        edit.addActionListener(e->{int row=table.getSelectedRow();if(row<0)
{JOptionPane.showMessageDialog(this,"Select content first.");return;} String 
title=model.getValueAt(table.convertRowIndexToModel(row),1).toString();for(Book 
b:books)if(b.title.equals(title)){showBookForm(b);break;}refresh.run();}); 
        remove.addActionListener(e->{int row=table.getSelectedRow();if(row<0)
{JOptionPane.showMessageDialog(this,"Select content first.");return;}String title=model.getValueAt(table.convertRowIndexToModel(row),1).toString();books.removeIf(b -> b.title.equals(title));addLog("Admin removed content: "+title);refresh.run();}); 
        back.addActionListener(e->showPage("HOME")); return panel; 
    } 
 
 
    private JPanel createAddAdminPage() { 
        JPanel panel = pageShell("ADD ADMIN"); 
        JPanel form = new JPanel(new GridLayout(0, 2, 12, 12)); 
        form.setBackground(WHITE); 
        form.setBorder(new EmptyBorder(28, 34, 28, 34)); 
        JTextField id = new JTextField(), first = new JTextField(), last = new JTextField(); 
        JTextField email = new JTextField(), username = new JTextField(); 
        JPasswordField password = new JPasswordField(); 
        form.add(new JLabel("Admin ID")); form.add(id); 
        form.add(new JLabel("First Name")); form.add(first); 
        form.add(new JLabel("Last Name")); form.add(last); 
        form.add(new JLabel("Email")); form.add(email); 
        form.add(new JLabel("Username")); form.add(username); 
        form.add(new JLabel("Password")); form.add(password); 
        AppButton save = createButton("CREATE ADMIN", DARK_RED, WHITE); 
        AppButton back = createButton("BACK", CARD, DARK_RED); 
        form.add(save); form.add(back); 
        panel.add(form, BorderLayout.CENTER); 
        save.addActionListener(e -> { 
            String newId=id.getText().trim(), f=first.getText().trim(), l=last.getText().trim(); 
            String em=email.getText().trim(), un=username.getText().trim(), pw=new 
String(password.getPassword()); 
            if(newId.isEmpty()||f.isEmpty()||l.isEmpty()||em.isEmpty()||un.isEmpty()||pw.isEmpty()) 
{ JOptionPane.showMessageDialog(this,"Complete all fields."); return; } 
            for(User u:users) if(u.id.equalsIgnoreCase(newId)||u.username.equalsIgnoreCase(un)||u.email.equalsIgnoreCase(em)){JOptionPane.showMessageDialog(this,"ID, username, or email already exists.");return;} 
            users.add(new User(newId,f,l,em,un,pw,"Admin")); addLog("Admin account created: "+un); 
            JOptionPane.showMessageDialog(this,"Admin account created successfully."); 
            
id.setText("");first.setText("");last.setText("");email.setText("");username.setText("");password.setText(""); 
        }); 
        back.addActionListener(e -> showPage("HOME")); 
        return panel; 
    } 
 
    private JPanel createMessagesPage() { 
        JPanel panel = pageShell("MESSAGES"); 
        JTextArea conversation = new JTextArea(); conversation.setEditable(false); 
conversation.setLineWrap(true); conversation.setWrapStyleWord(true); 
        conversation.setFont(new Font("Arial",Font.PLAIN,15)); 
        Runnable refresh = () -> { conversation.setText(""); for(String m:messages) 
conversation.append(m+"\n\n"); }; 
        refresh.run(); 
        JScrollPane scroll = new JScrollPane(conversation); 
scroll.setBorder(BorderFactory.createLineBorder(SIDEBAR)); 
        JTextField input = new JTextField(); AppButton send = 
createButton("SEND",DARK_RED,WHITE); 
        JPanel bottom = new JPanel(new BorderLayout(10,0)); bottom.setOpaque(false); 
bottom.add(input,BorderLayout.CENTER); bottom.add(send,BorderLayout.EAST); 
        JPanel center = new JPanel(new BorderLayout(0,12)); center.setOpaque(false); 
center.add(scroll,BorderLayout.CENTER); center.add(bottom,BorderLayout.SOUTH); 
        panel.add(center,BorderLayout.CENTER); 
        send.addActionListener(e -> { String msg=input.getText().trim(); 
        if(msg.isEmpty())return;
        messages.add(currentUser.getFullName()+" ("+currentUser.role+"): "+msg); 
        addLog("Message sent by "+currentUser.getFullName()); 
        input.setText("");
        refresh.run(); });
        return panel; 
    }
 
    private void showNotifications() { 
        if (currentUser == null) return; 
        if (currentUser.notifications.isEmpty()) { 
            JOptionPane.showMessageDialog(this, "No new notifications.", "Notifications", 
JOptionPane.INFORMATION_MESSAGE); 
            return; 
        } 
        StringBuilder text = new StringBuilder(); 
        for (String item : currentUser.notifications) { 
            text.append("• ").append(item).append("\n\n"); 
        } 
        JOptionPane.showMessageDialog(this, text.toString(), "Notifications", 
JOptionPane.INFORMATION_MESSAGE); 
    } 
 
    private User findUser(String id) { for(User u:users) if(u.id.equals(id)) return u; return null; } 
 
 
    // BOOK FORM 
    private void showBookForm(Book existing) { 
 
        JDialog dialog = new JDialog( 
                this, 
                existing == null ? "Add Book" : "Edit Book", 
                true 
        ); 
 
        JPanel panel = new JPanel(new GridBagLayout()); 
        panel.setBackground(LIGHT_GRAY); 
        panel.setBorder(new EmptyBorder(28, 44, 32, 44)); 
 
        JLabel title = new JLabel( 
                existing == null ? "ADD BOOK" : "EDIT BOOK" 
        ); 
 
        title.setFont(new Font("Arial", Font.BOLD, 30)); 
        title.setForeground(DARK_RED); 
        addTo(panel, title, new Insets(0, 0, 18, 0)); 
 
        InputField isbn = new InputField(); 
        InputField bookTitle = new InputField(); 
        InputField author = new InputField(); 
 
        addLabeled(panel, "ISBN", isbn); 
        addLabeled(panel, "Title", bookTitle); 
        addLabeled(panel, "Author", author); 
 
        JComboBox<String> genre = new JComboBox<>(new String[]{ 
                "Programming", "Computer Science", "Technology", 
                "Mathematics", "Business", "Literature", 
                "Education", "Research", "Other" 
        }); 
        styleCombo(genre); 
        addLabeled(panel, "Genre", genre); 
 
        JComboBox<String> type = new JComboBox<>(new String[]{ 
                "Book", "Scholarly Work" 
        }); 
        styleCombo(type); 
        addLabeled(panel, "Type", type); 
 
        JComboBox<String> status = new JComboBox<>(new String[]{ 
                "Available", "Unavailable" 
        }); 
        styleCombo(status); 
        addLabeled(panel, "Status", status); 
 
        if (existing != null) { 
            isbn.setText(existing.isbn); 
            bookTitle.setText(existing.title); 
            author.setText(existing.author); 
            genre.setSelectedItem(existing.genre); 
            type.setSelectedItem(existing.type); 
            status.setSelectedItem(existing.status); 
        } 
 
        AppButton save = createButton("SAVE", DARK_RED, WHITE); 
        AppButton cancel = createButton("CANCEL", CARD, DARK_RED); 
 
        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 16, 0)); 
        buttonRow.setOpaque(false); 
        buttonRow.add(save); 
        buttonRow.add(cancel); 
        buttonRow.setPreferredSize(new Dimension(380, 48)); 
        addTo(panel, buttonRow, new Insets(12, 0, 0, 0)); 
 
        save.addActionListener(e -> { 
 
            if (isbn.getText().trim().isEmpty() 
                    || bookTitle.getText().trim().isEmpty() 
                    || author.getText().trim().isEmpty()) { 
 
                JOptionPane.showMessageDialog( 
                        dialog, 
                        "ISBN, Title, and Author are required." 
                ); 
                return; 
            } 
 
            if (existing == null) { 
 
                for (Book book : books) { 
                    if (book.isbn.equalsIgnoreCase(isbn.getText().trim())) { 
                        JOptionPane.showMessageDialog( 
                                dialog, "This ISBN already exists." 
                        ); 
                        return; 
                    } 
                } 
 
                books.add(new Book( 
                        isbn.getText().trim(), 
                        bookTitle.getText().trim(), 
                        author.getText().trim(), 
                        genre.getSelectedItem().toString(), 
                        type.getSelectedItem().toString(), 
                        status.getSelectedItem().toString() 
                )); 
 
                addLog("Admin added book: " + bookTitle.getText()); 
 
            } else { 
 
                String newIsbn = isbn.getText().trim(); 
 
                for (Book book : books) { 
                    if (book != existing 
                            && book.isbn.equalsIgnoreCase(newIsbn)) { 
                        JOptionPane.showMessageDialog( 
                                dialog, "This ISBN already exists." 
                        ); 
                        return; 
                    } 
                } 
 
                existing.isbn = newIsbn; 
                existing.title = bookTitle.getText().trim(); 
                existing.author = author.getText().trim(); 
                existing.genre = genre.getSelectedItem().toString(); 
                existing.type = type.getSelectedItem().toString(); 
                existing.status = status.getSelectedItem().toString(); 
 
                addLog("Admin edited book: " + existing.title); 
            } 
 
            dialog.dispose(); 
            refreshBooksTable(""); 
            refreshScholarlyTable(); 
        }); 
 
        cancel.addActionListener(e -> dialog.dispose()); 
 
        dialog.add(panel); 
        dialog.pack(); 
        dialog.setResizable(false); 
        dialog.setLocationRelativeTo(this); 
        dialog.setVisible(true); 
    } 
 
    private void styleCombo(JComboBox<String> combo) { 
 
        combo.setFont(new Font("Arial", Font.PLAIN, 15)); 
        combo.setBackground(WHITE); 
        combo.setForeground(BLACK); 
        combo.setPreferredSize(new Dimension(380, 42)); 
    } 
 
    // BOOK ACTIONS 
    private void borrowSelectedBook() { 
 
        int row = booksTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog(this, "Please select a book."); 
            return; 
        } 
 
        String isbn = booksModel.getValueAt( 
                booksTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        borrowBook(isbn); 
    } 
 
    private void borrowSelectedScholarly() { 
 
        int row = scholarlyTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog( 
                    this, "Please select a scholarly work." 
            ); 
            return; 
        } 
 
        String isbn = scholarlyModel.getValueAt( 
                scholarlyTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        borrowBook(isbn); 
    } 
 
    private void borrowBook(String isbn) { 
 
        Book book = findBook(isbn); 
 
        if (book == null) { 
            return; 
        } 
 
        if (!book.status.equalsIgnoreCase("Available")) { 
            JOptionPane.showMessageDialog( 
                    this, "This book is currently unavailable." 
            ); 
            return; 
        } 
 
        long activeBorrowCount = transactions.stream() 
                .filter(t -> t.userId.equals(currentUser.id) 
                        && "Borrowed".equalsIgnoreCase(t.status)) 
                .count(); 
        if (activeBorrowCount >= 3) { 
         
            JOptionPane.showMessageDialog(this, "Students may borrow a maximum of 3 books at a time."); 
            return; 
        } 
 
        LocalDate borrowed = LocalDate.now(); 
        LocalDate due = borrowed.plusDays(7); 
        int confirm = JOptionPane.showConfirmDialog(this, 
                "Borrow: " + book.title + "\nBorrow date: " + borrowed.format(dateFormatter) 
                + "\nDue date: " + due.format(dateFormatter) 
                + "\n\nBorrow this item now?", 
                "Confirm Borrow", JOptionPane.YES_NO_OPTION); 
        if (confirm != JOptionPane.YES_OPTION) return; 
 
        Transaction transaction = new Transaction( 
                currentUser.id, 
                book.isbn, 
                book.title, 
                borrowed, 
                due, 
                null, 
                "Borrowed" 
        ); 
 
        transactions.add(transaction); 
        book.status = "Borrowed"; 
 
        addLog(currentUser.getFullName() + " borrowed " + book.title); 
 
        JOptionPane.showMessageDialog( 
                this, 
                "Book borrowed successfully!\nDue date: " 
                + due.format(dateFormatter) 
        ); 
 
        refreshAllTables(); 
    } 
 
    private void returnSelectedBook() { 
 
        int row = borrowedTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog( 
                    this, "Please select a borrowed book." 
            ); 
            return; 
        } 
 
        String isbn = borrowedModel.getValueAt( 
                borrowedTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        Transaction selected = null; 
 
        for (Transaction t : transactions) { 
            if (t.userId.equals(currentUser.id) 
                    && t.isbn.equals(isbn) 
                    && t.status.equals("Borrowed")) { 
 
                selected = t; 
                break; 
            } 
        } 
 
        if (selected == null) { 
            return; 
        } 
 
        selected.returnedDate = LocalDate.now(); 
        selected.status = "Returned"; 
 
        Book book = findBook(isbn); 
 
        if (book != null) { 
            book.status = "Available"; 
        } 
 
        addLog(currentUser.getFullName() 
                + " returned " + selected.title); 
 
        JOptionPane.showMessageDialog( 
                this, "Book returned successfully!" 
        ); 
 
        refreshAllTables(); 
    } 
 
    private void reserveSelectedBook() { 
 
        int row = booksTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog(this, "Please select a book."); 
            return; 
        } 
 
        String isbn = booksModel.getValueAt( 
                booksTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        Book book = findBook(isbn); 
 
        if (book == null) { 
            return; 
        } 
 
        reservations.add(new Reservation( 
                currentUser.id, 
                book.isbn, 
                book.title, 
                LocalDate.now(), 
                "4:30 PM", 
                "Pending" 
        )); 
 
        addLog(currentUser.getFullName() 
                + " reserved " + book.title); 
 
        JOptionPane.showMessageDialog( 
                this, "Reservation submitted!" 
        ); 
    } 
 
    private void bookmarkSelectedBook() { 
 
        int row = booksTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog(this, "Please select a book."); 
            return; 
        } 
 
        String isbn = booksModel.getValueAt( 
                booksTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        Book book = findBook(isbn); 
 
        if (book == null) { 
            return; 
        } 
 
        if (!currentUser.bookmarks.contains(isbn)) { 
            currentUser.bookmarks.add(isbn); 
 
            JOptionPane.showMessageDialog( 
                    this, "Book added to bookmarks." 
            ); 
 
        } else { 
            JOptionPane.showMessageDialog( 
                    this, "This book is already bookmarked." 
            ); 
        } 
 
        refreshBookmarks(); 
    } 
 
    private void removeBookmark() { 
 
        int row = bookmarkTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog( 
                    this, "Please select a bookmark." 
            ); 
            return; 
        } 
 
        String isbn = bookmarkModel.getValueAt( 
                bookmarkTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        currentUser.bookmarks.remove(isbn); 
 
        refreshBookmarks(); 
    } 
 
    private void editSelectedBook() { 
 
        int row = booksTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog(this, "Please select a book."); 
            return; 
        } 
 
        String isbn = booksModel.getValueAt( 
                booksTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        Book book = findBook(isbn); 
 
        showBookForm(book); 
    } 
 
    private void removeSelectedBook() { 
 
        int row = booksTable.getSelectedRow(); 
 
        if (row < 0) { 
            JOptionPane.showMessageDialog(this, "Please select a book."); 
            return; 
        } 
 
        String isbn = booksModel.getValueAt( 
                booksTable.convertRowIndexToModel(row), 0 
        ).toString(); 
 
        Book book = findBook(isbn); 
 
        if (book == null) { 
            return; 
        } 
 
        int choice = JOptionPane.showConfirmDialog( 
                this, 
                "Remove " + book.title + "?", 
                "Remove Book", 
                JOptionPane.YES_NO_OPTION 
        ); 
 
        if (choice == JOptionPane.YES_OPTION) { 
            books.remove(book); 
 
            for (User user : users) { 
                user.bookmarks.remove(isbn); 
            } 
 
            addLog("Admin removed book: " + book.title); 
            refreshAllTables(); 
        } 
    } 
 
    // PROFILE EDIT 
    private void editProfile() { 
 
        InputField first = new InputField(); 
        first.setText(currentUser.firstName); 
        InputField last = new InputField(); 
        last.setText(currentUser.lastName); 
        InputField email = new InputField(); 
        email.setText(currentUser.email); 
 
        JPanel panel = new JPanel(new GridBagLayout()); 
        panel.setBackground(LIGHT_PINK); 
        panel.setBorder(new EmptyBorder(10, 10, 10, 10)); 
 
        addLabeled(panel, "First Name", first); 
        addLabeled(panel, "Last Name", last); 
        addLabeled(panel, "Email", email); 
 
        int result = JOptionPane.showConfirmDialog( 
                this, 
                panel, 
                "Edit Profile", 
                JOptionPane.OK_CANCEL_OPTION 
        ); 
 
        if (result == JOptionPane.OK_OPTION) { 
 
            if (first.getText().trim().isEmpty() 
                    || last.getText().trim().isEmpty() 
                    || email.getText().trim().isEmpty()) { 
 
                JOptionPane.showMessageDialog( 
                        this, "Please complete all fields." 
                ); 
                return; 
            } 
 
            currentUser.firstName = first.getText().trim(); 
            currentUser.lastName = last.getText().trim(); 
            currentUser.email = email.getText().trim(); 
 
            addLog(currentUser.getFullName() 
                    + " updated their profile."); 
 
            showMainApplication(); 
            showPage("ACCOUNT"); 
        } 
    } 
     
    // REFRESH TABLES 
    private void refreshBooksTable(String query) { 
 
        if (booksModel == null) { 
            return; 
        } 
 
        booksModel.setRowCount(0); 
 
        for (Book book : books) { 
 
            if (!book.type.equalsIgnoreCase("Book")) { 
                continue; 
            } 
 
            String combined = ( 
                    book.isbn + " " 
                    + book.title + " " 
                    + book.author + " " 
                    + book.genre 
            ).toLowerCase(); 
 
            if (query.isEmpty() || combined.contains(query)) { 
                booksModel.addRow(new Object[]{ 
                        book.isbn, 
                        book.title, 
                        book.author, 
                        book.genre, 
                        book.status 
                }); 
            } 
        } 
    } 
 
    private void refreshScholarlyTable() { 
 
        if (scholarlyModel == null) { 
            return; 
        } 
 
        scholarlyModel.setRowCount(0); 
 
        for (Book book : books) { 
 
            if (book.type.equalsIgnoreCase("Scholarly Work")) { 
                scholarlyModel.addRow(new Object[]{ 
                        book.isbn, 
                        book.title, 
                        book.author, 
                        book.genre, 
                        book.status 
                }); 
            } 
        } 
    } 
 
    private void refreshTransactions() { 
 
        if (borrowedModel == null || returnedModel == null) { 
            return; 
        } 
 
        borrowedModel.setRowCount(0); 
        returnedModel.setRowCount(0); 
 
        for (Transaction t : transactions) { 
 
            if (!t.userId.equals(currentUser.id)) { 
                continue; 
            } 
 
            if ("Borrowed".equalsIgnoreCase(t.status)) { 
                borrowedModel.addRow(new Object[]{ 
                        t.isbn, 
                        t.title, 
                        t.borrowedDate.format(dateFormatter), 
                        t.dueDate.format(dateFormatter), 
                        t.status 
                }); 
            } else { 
                LocalDate activityDate = t.returnedDate != null 
                        ? t.returnedDate : t.borrowedDate; 
                String activity = t.returnedDate != null ? "Returned" : t.status; 
 
                returnedModel.addRow(new Object[]{ 
                        t.isbn, 
                        t.title, 
                        activityDate.format(dateFormatter), 
                        activity, 
                        t.status 
                }); 
            } 
        } 
 
        for (Reservation r : reservations) { 
            if (r.userId.equals(currentUser.id)) { 
                returnedModel.addRow(new Object[]{ 
                        r.isbn, 
                        r.title, 
                        r.date.format(dateFormatter) + " " + r.time, 
                        "Reservation", 
                        r.status 
                }); 
            } 
        } 
    } 
 
    private void refreshBookmarks() { 
 
        if (bookmarkModel == null) { 
            return; 
        } 
 
        bookmarkModel.setRowCount(0); 
 
        for (String isbn : currentUser.bookmarks) { 
 
            Book book = findBook(isbn); 
 
            if (book != null) { 
                bookmarkModel.addRow(new Object[]{ 
                        book.isbn, 
                        book.title, 
                        book.author, 
                        book.genre 
                }); 
            } 
        } 
    } 
 
    private void refreshUsers() { 
 
        if (usersModel == null) { 
            return; 
        } 
 
        usersModel.setRowCount(0); 
 
        for (User user : users) { 
            usersModel.addRow(new Object[]{ 
                    user.id, 
                    user.getFullName(), 
                    user.email, 
                    user.username, 
                    user.role 
            }); 
        } 
    } 
 
    private void refreshActivity() { 
 
        if (activityArea == null) { 
            return; 
        } 
 
        activityArea.setText(""); 
 
        for (String log : activityLogs) { 
            activityArea.append(log + "\n\n"); 
        } 
    } 
 
    private void refreshAllTables() { 
 
        refreshBooksTable(""); 
        refreshScholarlyTable(); 
        refreshTransactions(); 
        refreshBookmarks(); 
        refreshUsers(); 
        refreshActivity(); 
    } 
 
    // SEARCH / USER / BOOK METHODS 
    private User findUser(String username, String password) { 
 
        for (User user : users) { 
            if ((user.username.equalsIgnoreCase(username) 
                    || user.email.equalsIgnoreCase(username)) 
                    && user.password.equals(password)) { 
                return user; 
            } 
        } 
 
        return null; 
    } 
 
    private Book findBook(String isbn) { 
 
        for (Book book : books) { 
            if (book.isbn.equals(isbn)) { 
                return book; 
            } 
        } 
 
        return null; 
    } 
 
    private void addLog(String message) { 
 
        String log = "[" + LocalDate.now().format(dateFormatter) 
                + "] " + message; 
 
        activityLogs.add(log); 
 
        if (activityArea != null) { 
            refreshActivity(); 
        } 
    } 
 
    // PAGE NAVIGATION 
    private void showPage(String page) { 
 
        if (pageLayout == null) { 
            return; 
        } 
 
        if (page.equals("BOOKS") || page.equals("SCHOLARLY")) { 
            Component[] existing = pagePanel.getComponents(); 
            for (Component component : existing) { 
                String target = page.equals("BOOKS") ? "BOOKS" : "SCHOLARLY"; 
                if (target.equals(component.getName())) pagePanel.remove(component); 
            } 
            JPanel refreshed = page.equals("BOOKS") ? createBooksPage() : 
createScholarlyWorksPage(); 
            refreshed.setName(page); 
            pagePanel.add(refreshed, page); 
            pagePanel.revalidate(); 
            pagePanel.repaint(); 
        } 
 
        if (page.equals("BOOKS")) { 
            refreshBooksTable(""); 
        } 
 
        if (page.equals("SCHOLARLY")) { 
            refreshScholarlyTable(); 
        } 
 
        if (page.equals("TRANSACTIONS")) { 
            refreshTransactions(); 
        } 
 
        if (page.equals("BOOKMARKS")) { 
            refreshBookmarks(); 
        } 
 
        if (page.equals("HOME") && currentUser != null && currentUser.isAdmin()) { 
            refreshUsers(); 
            refreshActivity(); 
        } 
 
        setNavigationHighlight(page); 
 
        pageLayout.show(pagePanel, page); 
    } 
 
    private void updateWelcome() { 
 
        if (welcomeLabel != null && currentUser != null) { 
            welcomeLabel.setText("Welcome, " + currentUser.firstName + "!"); 
        } 
    } 
 
    // UI HELPERS 
    private AppButton createButton( 
            String text, 
            Color background, 
            Color foreground 
    ) { 
        return new AppButton(text, background, foreground); 
    } 
 
    private JPanel pageHeader(String text) { 
 
        JPanel header = new JPanel(new BorderLayout(0, 8)); 
        header.setOpaque(false); 
        header.setBorder(new EmptyBorder(0, 0, 8, 0)); 
 
        JLabel title = new JLabel(text); 
        title.setFont(new Font("Arial", Font.BOLD, 35)); 
        title.setForeground(DARK_RED); 
        header.add(title, BorderLayout.NORTH); 
 
        JPanel accent = new RoundedPanel(5, CARD); 
        accent.setPreferredSize(new Dimension(64, 5)); 
 
        JPanel accentRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)); 
        accentRow.setOpaque(false); 
        accentRow.add(accent); 
        header.add(accentRow, BorderLayout.CENTER); 
 
        return header; 
    } 
 
    private JPanel tableCard(JComponent content) { 
 
        JScrollPane scroll = new JScrollPane(content); 
        scroll.setBorder(null); 
        scroll.setViewportBorder(null); 
        scroll.getViewport().setBackground(WHITE); 
        scroll.setBackground(WHITE); 
        styleScrollBars(scroll); 
 
        RoundedPanel card = new RoundedPanel(24, WHITE, true); 
        card.setLayout(new BorderLayout()); 
        card.setBorder(new EmptyBorder(10, 10, 16, 16)); 
        card.add(scroll, BorderLayout.CENTER); 
 
        return card; 
    } 
 
    private void styleScrollBars(JScrollPane scroll) { 
 
        scroll.getVerticalScrollBar().setUI(new ScrollUI()); 
        scroll.getHorizontalScrollBar().setUI(new ScrollUI()); 
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(12, 0)); 
        scroll.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 12)); 
        scroll.getVerticalScrollBar().setUnitIncrement(16); 
    } 
 
    private void addTo(JPanel panel, JComponent comp, Insets insets) { 
 
        GridBagConstraints g = new GridBagConstraints(); 
        g.gridx = 0; 
        g.gridy = panel.getComponentCount(); 
        g.weightx = 1; 
        g.fill = GridBagConstraints.HORIZONTAL; 
        g.anchor = GridBagConstraints.NORTHWEST; 
        g.insets = insets; 
 
        panel.add(comp, g); 
    } 
 
    private void addLabeled(JPanel panel, String labelText, JComponent field) { 
 
        JLabel label = new JLabel(labelText); 
        label.setFont(new Font("Arial", Font.BOLD, 15)); 
        label.setForeground(BLACK); 
 
        addTo(panel, label, new Insets(0, 2, 6, 0)); 
        addTo(panel, field, new Insets(0, 0, 16, 0)); 
    } 
 
    private void styleTable(JTable table) { 
 
        table.setFont(new Font("Arial", Font.PLAIN, 14)); 
        table.setForeground(BLACK); 
        table.setBackground(WHITE); 
        table.setRowHeight(46); 
 
        table.setSelectionBackground(LIGHT_PINK); 
        table.setSelectionForeground(DARK_RED); 
 
        table.setGridColor(ROW_LINE); 
        table.setShowVerticalLines(false); 
        table.setShowHorizontalLines(false); 
        table.setIntercellSpacing(new Dimension(0, 0)); 
        table.setFillsViewportHeight(true); 
        table.setFocusable(false); 
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); 
 
        table.setDefaultRenderer(Object.class, new CellRenderer()); 
 
        for (int i = 0; i < table.getColumnCount(); i++) { 
            if (table.getColumnName(i).equals("Status")) { 
                table.getColumnModel().getColumn(i) 
                        .setCellRenderer(new StatusRenderer()); 
            } 
        } 
 
        JTableHeader header = table.getTableHeader(); 
        header.setReorderingAllowed(false); 
        header.setPreferredSize(new Dimension(0, 46)); 
        header.setDefaultRenderer(new HeaderRenderer()); 
    } 
 
    private JTextArea createTextArea() { 
 
        JTextArea area = new JTextArea(); 
        area.setEditable(false); 
        area.setFont(new Font("Arial", Font.PLAIN, 15)); 
        area.setForeground(BLACK); 
        area.setBackground(WHITE); 
        area.setCaretColor(DARK_RED); 
        area.setBorder(new EmptyBorder(14, 16, 14, 16)); 
        area.setLineWrap(true); 
        area.setWrapStyleWord(true); 
 
        return area; 
    } 
 
    private static Color mix(Color a, Color b, double t) { 
 
        return new Color( 
                (int) (a.getRed() + (b.getRed() - a.getRed()) * t), 
                (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t), 
                (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t) 
        ); 
    } 
 
    private static Graphics2D smooth(Graphics g) { 
 
        Graphics2D g2 = (Graphics2D) g.create(); 
        g2.setRenderingHint( 
                RenderingHints.KEY_ANTIALIASING, 
                RenderingHints.VALUE_ANTIALIAS_ON 
        ); 
        g2.setRenderingHint( 
                RenderingHints.KEY_TEXT_ANTIALIASING, 
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON 
        ); 
        return g2; 
    } 
 
    private static void paintFieldBackground(Graphics g, JComponent c) { 
 
        Graphics2D g2 = smooth(g); 
 
        g2.setColor(WHITE); 
        g2.fillRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 18, 18); 
 
        boolean focus = c.hasFocus(); 
        g2.setColor(focus ? DARK_RED : SIDEBAR); 
        g2.setStroke(new BasicStroke(focus ? 2f : 1.2f)); 
        g2.drawRoundRect(1, 1, c.getWidth() - 3, c.getHeight() - 3, 18, 18); 
 
        g2.dispose(); 
    } 
     
    // DATA CLASSES 
    static class User { 
 
        String id; 
        String firstName; 
        String lastName; 
        String email; 
        String username; 
        String password; 
        String role; 
 
        ArrayList<String> bookmarks = new ArrayList<>(); 
        ArrayList<String> notifications = new ArrayList<>(); 
 
        User( 
                String id, 
                String firstName, 
                String lastName, 
                String email, 
                String username, 
                String password, 
                String role 
        ) { 
            this.id = id; 
            this.firstName = firstName; 
            this.lastName = lastName; 
            this.email = email; 
            this.username = username; 
            this.password = password; 
            this.role = role; 
        } 
 
        String getFullName() { 
            return firstName + " " + lastName; 
        } 
 
        boolean isAdmin() { 
            return role.equalsIgnoreCase("Admin"); 
        } 
    } 
 
    static class Book { 
 
        String isbn; 
        String title; 
        String author; 
        String genre; 
        String type; 
        String status; 
 
        Book( 
                String isbn, 
                String title, 
                String author, 
                String genre, 
                String type, 
                String status 
        ) { 
            this.isbn = isbn; 
            this.title = title; 
            this.author = author; 
            this.genre = genre; 
            this.type = type; 
            this.status = status; 
        } 
    } 
 
    static class Transaction { 
 
        String userId; 
        String isbn; 
        String title; 
        LocalDate borrowedDate; 
        LocalDate dueDate; 
        LocalDate returnedDate; 
        String status; 
 
        Transaction( 
                String userId, 
                String isbn, 
                String title, 
                LocalDate borrowedDate, 
                LocalDate dueDate, 
                LocalDate returnedDate, 
                String status 
        ) { 
            this.userId = userId; 
            this.isbn = isbn; 
            this.title = title; 
            this.borrowedDate = borrowedDate; 
            this.dueDate = dueDate; 
            this.returnedDate = returnedDate; 
            this.status = status; 
        } 
    } 
 
    static class Reservation { 
 
        String userId; 
        String isbn; 
        String title; 
        LocalDate date; 
        String time; 
        String status; 
 
        Reservation( 
                String userId, 
                String isbn, 
                String title, 
                LocalDate date, 
                String time, 
                String status 
        ) { 
            this.userId = userId; 
            this.isbn = isbn; 
            this.title = title; 
            this.date = date; 
            this.time = time; 
            this.status = status; 
        } 
    } 
 
    // CUSTOM COMPONENTS 
    static class RoundedPanel extends JPanel { 
 
        private final int radius; 
        private Color backgroundColor; 
        private Color outline; 
        private final boolean shadow; 
 
        RoundedPanel(int radius, Color backgroundColor) { 
            this(radius, backgroundColor, false); 
        } 
 
        RoundedPanel(int radius, Color backgroundColor, boolean shadow) { 
            this.radius = radius; 
            this.backgroundColor = backgroundColor; 
            this.shadow = shadow; 
            setOpaque(false); 
        } 
 
        void setFill(Color c) { 
            backgroundColor = c; 
            repaint(); 
        } 
 
        void setOutline(Color c) { 
            outline = c; 
            repaint(); 
        } 
 
        private int inset() { 
            return shadow ? 6 : 0; 
        } 
 
        private Shape shape() { 
            return new RoundRectangle2D.Float( 
                    0, 0, 
                    getWidth() - inset(), getHeight() - inset(), 
                    radius, radius 
            ); 
        } 
 
        @Override 
        protected void paintComponent(Graphics g) { 
 
            Graphics2D g2 = smooth(g); 
 
            int s = inset(); 
            int w = getWidth() - s; 
            int h = getHeight() - s; 
 
            if (shadow) { 
                for (int i = 0; i < 6; i++) { 
                    g2.setColor(new Color(115, 30, 39, 9)); 
                    float x = i * 0.5f; 
                    float y = i * 0.5f + 0.5f; 
                    g2.fill(new RoundRectangle2D.Float( 
                            x, y, 
                            w + 6 - i * 0.5f - x, 
                            h + 6 - i * 0.5f - y, 
                            radius + 4, radius + 4 
                    )); 
                } 
            } 
 
            g2.setColor(backgroundColor); 
            g2.fill(shape()); 
 
            if (outline != null) { 
                g2.setColor(outline); 
                g2.setStroke(new BasicStroke(1.5f)); 
                g2.draw(new RoundRectangle2D.Float( 
                        0.75f, 0.75f, w - 1.5f, h - 1.5f, radius, radius 
                )); 
            } 
 
            g2.dispose(); 
 
            super.paintComponent(g); 
        } 
 
        @Override 
        protected void paintChildren(Graphics g) { 
 
            Graphics2D g2 = (Graphics2D) g.create(); 
            g2.clip(shape()); 
            super.paintChildren(g2); 
            g2.dispose(); 
        } 
    } 
 
    static class AppButton extends JButton { 
 
        private final Color bg; 
        private final Color fg; 
        private final Color activeBg; 
        private final Color activeFg; 
        private boolean hover; 
        private boolean active; 
        private Color overrideBg; 
 
        AppButton(String text, Color bg, Color fg) { 
            this(text, bg, fg, bg, fg); 
        } 
 
        AppButton(String text, Color bg, Color fg, Color activeBg, Color activeFg) { 
            super(text); 
            this.bg = bg; 
            this.fg = fg; 
            this.activeBg = activeBg; 
            this.activeFg = activeFg; 
 
            setUI(new javax.swing.plaf.basic.BasicButtonUI()); 
            setFont(new Font("Arial", Font.BOLD, 15)); 
            setForeground(fg); 
            setContentAreaFilled(false); 
            setBorderPainted(false); 
            setFocusPainted(false); 
            setOpaque(false); 
            setCursor(new Cursor(Cursor.HAND_CURSOR)); 
            setBorder(new EmptyBorder(11, 24, 11, 24)); 
 
            addMouseListener(new MouseAdapter() { 
                @Override 
                public void mouseEntered(MouseEvent e) { 
                    hover = true; 
                    repaint(); 
                } 
 
                @Override 
                public void mouseExited(MouseEvent e) { 
                    hover = false; 
                    repaint(); 
                } 
            }); 
 
            overrideBg = null; 
        } 
 
        void setActive(boolean value) { 
            active = value; 
            setForeground(value ? activeFg : fg); 
            repaint(); 
        } 
 
        @Override 
        public void setBackground(Color c) { 
            overrideBg = c; 
            super.setBackground(c); 
        } 
 
        @Override 
        protected void paintComponent(Graphics g) { 
 
            Graphics2D g2 = smooth(g); 
 
            Color base = active ? activeBg : (overrideBg != null ? overrideBg : bg); 
 
            double lum = 0.299 * base.getRed() 
                    + 0.587 * base.getGreen() 
                    + 0.114 * base.getBlue(); 
 
            if (getModel().isPressed()) { 
                base = mix(base, Color.BLACK, 0.18); 
            } else if (hover && !active) { 
                base = lum < 140 ? mix(base, Color.WHITE, 0.14) 
                                 : mix(base, Color.BLACK, 0.07); 
            } 
 
            g2.setColor(base); 
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16); 
            g2.dispose(); 
 
            super.paintComponent(g); 
        } 
    } 
 
    static class TabView extends JPanel { 
 
        private final CardLayout cards = new CardLayout(); 
        private final JPanel cardPanel = new JPanel(cards); 
        private final AppButton[] buttons; 
        private final String[] names; 
 
        TabView(String[] names, JComponent[] components) { 
 
            super(new BorderLayout(0, 14)); 
            setOpaque(false); 
 
            this.names = names; 
            this.buttons = new AppButton[names.length]; 
 
            cardPanel.setOpaque(false); 
 
            JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); 
            bar.setOpaque(false); 
 
            for (int i = 0; i < names.length; i++) { 
 
                final int index = i; 
 
                AppButton b = new AppButton( 
                        names[i], CARD, DARK_RED, DARK_RED, WHITE 
                ); 
                b.setFont(new Font("Arial", Font.BOLD, 13)); 
                b.setBorder(new EmptyBorder(9, 24, 9, 24)); 
                b.addActionListener(e -> select(index)); 
 
                buttons[i] = b; 
                bar.add(b); 
                cardPanel.add(components[i], names[i]); 
            } 
 
            add(bar, BorderLayout.NORTH); 
            add(cardPanel, BorderLayout.CENTER); 
 
            select(0); 
        } 
 
        void select(int index) { 
 
            for (int i = 0; i < buttons.length; i++) { 
                buttons[i].setActive(i == index); 
            } 
 
            cards.show(cardPanel, names[index]); 
        } 
    } 
 
    static class InputField extends JTextField { 
 
        InputField() { 
            setOpaque(false); 
            setFont(new Font("Arial", Font.PLAIN, 16)); 
            setForeground(BLACK); 
            setCaretColor(DARK_RED); 
            setBorder(new EmptyBorder(8, 16, 8, 16)); 
            setPreferredSize(new Dimension(300, 46)); 
 
            addFocusListener(new FocusAdapter() { 
                @Override 
                public void focusGained(FocusEvent e) { 
                    repaint(); 
                } 
 
                @Override 
                public void focusLost(FocusEvent e) { 
                    repaint(); 
                } 
            }); 
        } 
 
        @Override 
        protected void paintComponent(Graphics g) { 
            paintFieldBackground(g, this); 
            super.paintComponent(g); 
        } 
    } 
 
    static class InputPassword extends JPasswordField { 
 
        InputPassword() { 
            setOpaque(false); 
            setFont(new Font("Arial", Font.PLAIN, 16)); 
            setForeground(BLACK); 
            setCaretColor(DARK_RED); 
            setBorder(new EmptyBorder(8, 16, 8, 16)); 
            setPreferredSize(new Dimension(300, 46)); 
 
            addFocusListener(new FocusAdapter() { 
                @Override 
                public void focusGained(FocusEvent e) { 
                    repaint(); 
                } 
 
                @Override 
                public void focusLost(FocusEvent e) { 
                    repaint(); 
                } 
            }); 
        } 
 
        @Override 
        protected void paintComponent(Graphics g) { 
            paintFieldBackground(g, this); 
            super.paintComponent(g); 
        } 
    } 
 
    static class Logo extends JComponent { 
 
        private final Color starColor; 
        private final int size; 
 
        Logo(Color starColor, int size) { 
            this.starColor = starColor; 
            this.size = size; 
 
            Dimension d = new Dimension(size + 10, size); 
            setPreferredSize(d); 
            setMinimumSize(d); 
            setMaximumSize(d); 
        } 
 
        @Override 
        protected void paintComponent(Graphics g) { 
 
            Graphics2D g2 = smooth(g); 
 
            g2.setFont(new Font("Arial", Font.BOLD, size)); 
            FontMetrics fm = g2.getFontMetrics(); 
            String star = "★"; 
 
            int x = (getWidth() - fm.stringWidth(star)) / 2; 
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent(); 
 
            g2.setColor(starColor); 
            g2.drawString(star, x, y); 
 
            g2.setFont(new Font("Arial", Font.BOLD, (int) (size * 0.3))); 
            FontMetrics fb = g2.getFontMetrics(); 
            String b = "B"; 
 
            int bx = (getWidth() - fb.stringWidth(b)) / 2; 
            int by = getHeight() / 2 + (int) (fb.getAscent() * 0.38) 
                    + (int) (size * 0.06); 
 
            g2.setColor(DARK_RED); 
            g2.drawString(b, bx, by); 
 
            g2.dispose(); 
        } 
    } 
 
    static class CellRenderer extends DefaultTableCellRenderer { 
 
        @Override 
        public Component getTableCellRendererComponent( 
                JTable table, Object value, boolean isSelected, 
                boolean hasFocus, int row, int column 
        ) { 
            super.getTableCellRendererComponent( 
                    table, value, isSelected, false, row, column 
            ); 
 
            setBorder(new EmptyBorder(0, 16, 0, 16)); 
            setFont(new Font("Arial", Font.PLAIN, 14)); 
 
            if (isSelected) { 
                setBackground(LIGHT_PINK); 
                setForeground(DARK_RED); 
            } else { 
                setBackground(row % 2 == 0 ? WHITE : LIGHT_GRAY); 
                setForeground(BLACK); 
            } 
 
            return this; 
        } 
    } 
 
    static class HeaderRenderer extends DefaultTableCellRenderer { 
 
        @Override 
        public Component getTableCellRendererComponent( 
                JTable table, Object value, boolean isSelected, 
                boolean hasFocus, int row, int column 
        ) { 
            super.getTableCellRendererComponent( 
                    table, value, false, false, row, column 
            ); 
 
            setBackground(LIGHT_PINK); 
            setForeground(DARK_RED); 
            setFont(new Font("Arial", Font.BOLD, 15)); 
            setBorder(BorderFactory.createCompoundBorder( 
                    BorderFactory.createMatteBorder(0, 0, 2, 0, SIDEBAR), 
                    new EmptyBorder(0, 16, 0, 16) 
            )); 
 
            return this; 
        } 
    } 
 
    static class StatusRenderer implements TableCellRenderer { 
 
        private final Pill pill = new Pill(); 
 
        @Override 
        public Component getTableCellRendererComponent( 
                JTable table, Object value, boolean isSelected, 
                boolean hasFocus, int row, int column 
        ) { 
            String text = value == null ? "" : value.toString(); 
 
            pill.text = text; 
            pill.rowColor = isSelected ? LIGHT_PINK 
                    : (row % 2 == 0 ? WHITE : LIGHT_GRAY); 
 
            if (text.equalsIgnoreCase("Available") 
                    || text.equalsIgnoreCase("Returned")) { 
                pill.color = GREEN; 
            } else if (text.equalsIgnoreCase("Borrowed")) { 
                pill.color = RED; 
            } else if (text.equalsIgnoreCase("Unavailable")) { 
                pill.color = DARK_RED; 
            } else { 
                pill.color = SIDEBAR; 
            } 
 
            return pill; 
        } 
 
        static class Pill extends JComponent { 
 
            String text = ""; 
            Color color = GREEN; 
            Color rowColor = WHITE; 
 
            @Override 
            protected void paintComponent(Graphics g) { 
 
                Graphics2D g2 = smooth(g); 
 
                g2.setColor(rowColor); 
                g2.fillRect(0, 0, getWidth(), getHeight()); 
 
                g2.setFont(new Font("Arial", Font.BOLD, 12)); 
                FontMetrics fm = g2.getFontMetrics(); 
 
                int w = fm.stringWidth(text) + 28; 
                int h = 26; 
                int x = 16; 
                int y = (getHeight() - h) / 2; 
 
                g2.setColor(color); 
                g2.fillRoundRect(x, y, w, h, h, h); 
 
                g2.setColor(WHITE); 
                g2.drawString( 
                        text, 
                        x + 14, 
                        y + (h - fm.getHeight()) / 2 + fm.getAscent() 
                ); 
 
                g2.dispose(); 
            } 
        } 
    } 
 
    static class ScrollUI extends BasicScrollBarUI { 
 
        @Override 
        protected JButton createDecreaseButton(int orientation) { 
            return emptyButton(); 
        } 
 
        @Override 
        protected JButton createIncreaseButton(int orientation) { 
            return emptyButton(); 
        } 
 
        private JButton emptyButton() { 
            JButton b = new JButton(); 
            Dimension zero = new Dimension(0, 0); 
            b.setPreferredSize(zero); 
            b.setMinimumSize(zero); 
            b.setMaximumSize(zero); 
            return b; 
        } 
 
        @Override 
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) { 
            g.setColor(c.getParent() != null && c.getParent().getBackground() != null 
                    ? c.getParent().getBackground() : WHITE); 
            g.fillRect(r.x, r.y, r.width, r.height); 
        } 
 
        @Override 
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) { 
 
            if (r.isEmpty()) { 
                return; 
            } 
 
            Graphics2D g2 = smooth(g); 
            g2.setColor(isThumbRollover() ? SIDEBAR : CARD); 
            g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 8, 8); 
            g2.dispose(); 
        } 
    } 
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> { 
 
            try { 
                UIManager.setLookAndFeel( 
                        UIManager.getSystemLookAndFeelClassName() 
                ); 
            } catch (Exception ignored) { 
            } 
 
            LibrarySystemmGUI app = new LibrarySystemmGUI(); 
            app.setVisible(true); 
        }); 
    } 
} 
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

