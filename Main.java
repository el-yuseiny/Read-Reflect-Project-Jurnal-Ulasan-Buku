import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.util.Scanner;


// CLASS JOURNAL
// Menyimpan informasi setiap catatan jurnal

class Journal {
    String journalTitle;
    String bookTitle;
    String author;
    String dateCompleted;
    String summary;
    String interestingIdea;
    String lesson;
    String opinion;
    int rating;

    Journal(String journalTitle, String bookTitle,
            String author, String dateCompleted,
            String summary, String interestingIdea,
            String lesson, String opinion, int rating) {

        this.journalTitle = journalTitle;
        this.bookTitle = bookTitle;
        this.author = author;
        this.dateCompleted = dateCompleted;
        this.summary = summary;
        this.interestingIdea = interestingIdea;
        this.lesson = lesson;
        this.opinion = opinion;
        this.rating = rating;
    }

    void display() {
        System.out.println("------------------------------------------");
        System.out.println("Journal Title   : " + journalTitle);
        System.out.println("Book Title      : " + bookTitle);
        System.out.println("Author          : " + author);
        System.out.println("Date Completed  : " + dateCompleted);
        System.out.println("Rating          : " + rating + "/5");
        System.out.println("Summary         : " + summary);
        System.out.println("Interesting Idea: " + interestingIdea);
        System.out.println("Lesson          : " + lesson);
        System.out.println("Opinion         : " + opinion);
        System.out.println("------------------------------------------");
    }

    String formatDetail() {
        return "Journal Title    : " + journalTitle + "\n"
             + "Book Title       : " + bookTitle + "\n"
             + "Author           : " + author + "\n"
             + "Date Completed   : " + dateCompleted + "\n"
             + "Rating           : " + rating + " / 5\n"
             + "--------------------------------------------------\n"
             + "Summary:\n" + summary + "\n\n"
             + "Interesting Idea:\n" + interestingIdea + "\n\n"
             + "Lesson Learned:\n" + lesson + "\n\n"
             + "Personal Opinion:\n" + opinion;
    }
}

// ==========================================
// CLASS NODE
// Simpul untuk Singly Linked List
// ==========================================
class Node {
    Journal data;
    Node next;

    Node(Journal data) {
        this.data = data;
        this.next = null;
    }
}

// ==========================================
// CLASS LINKED LIST
// Mengelola penyimpanan, sorting & file I/O
// ==========================================
class JournalLinkedList {
    Node head;

    boolean isTitleExist(String title) {
        Node current = head;

        while (current != null) {
            if (current.data.journalTitle.equalsIgnoreCase(title)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    Journal findJournal(String title) {
        Node current = head;

        while (current != null) {
            if (current.data.journalTitle.equalsIgnoreCase(title)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    boolean insertSilent(Journal journal) {
        if (isTitleExist(journal.journalTitle)) {
            return false;
        }

        Node newNode = new Node(journal);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        return true;
    }

    void insert(Journal journal) {
        if (insertSilent(journal)) {
            System.out.println("Journal successfully added!");
        } else {
            System.out.println("Journal title already exists!");
        }
    }

    boolean delete(String title) {
        if (head == null) {
            return false;
        }

        if (head.data.journalTitle.equalsIgnoreCase(title)) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.data.journalTitle.equalsIgnoreCase(title)) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    void displayAll() {
        if (head == null) {
            System.out.println("No journal available.");
            return;
        }

        Node current = head;
        int number = 1;

        while (current != null) {
            System.out.println("\nJournal #" + number);
            current.data.display();
            current = current.next;
            number++;
        }
    }

    // Insertion Sort berdasarkan rating (tertinggi ke terendah)
    void sortByRating() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Journal key = current.data;
            Node position = head;

            while (position != current && position.data.rating >= key.rating) {
                position = position.next;
            }

            if (position != current) {
                Node target = current;

                while (target != position) {
                    Node before = position;
                    while (before.next != target) {
                        before = before.next;
                    }
                    target.data = before.data;
                    target = before;
                }

                position.data = key;
            }

            current = current.next;
        }
    }

    // Insertion Sort berdasarkan tanggal selesai (terlama ke terbaru, format YYYY-MM-DD)
    void sortByDate() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Journal key = current.data;
            Node position = head;

            while (position != current &&
                   position.data.dateCompleted.compareTo(key.dateCompleted) <= 0) {
                position = position.next;
            }

            if (position != current) {
                Node target = current;

                while (target != position) {
                    Node before = position;
                    while (before.next != target) {
                        before = before.next;
                    }
                    target.data = before.data;
                    target = before;
                }

                position.data = key;
            }

            current = current.next;
        }
    }

    // Menyimpan seluruh node pada Linked List ke file teks
    void saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            Node current = head;
            while (current != null) {
                Journal j = current.data;
                writer.println("===JOURNAL===");
                writer.println("TITLE:" + escapeText(j.journalTitle));
                writer.println("BOOK:" + escapeText(j.bookTitle));
                writer.println("AUTHOR:" + escapeText(j.author));
                writer.println("DATE:" + escapeText(j.dateCompleted));
                writer.println("RATING:" + j.rating);
                writer.println("SUMMARY:" + escapeText(j.summary));
                writer.println("IDEA:" + escapeText(j.interestingIdea));
                writer.println("LESSON:" + escapeText(j.lesson));
                writer.println("OPINION:" + escapeText(j.opinion));
                writer.println("===END_JOURNAL===");
                current = current.next;
            }
        } catch (IOException e) {
            System.out.println("Failed to save journals: " + e.getMessage());
        }
    }

    // Memuat jurnal dari file ke Linked List dan BST
    int loadFromFile(String fileName, JournalBST bst) {
        File file = new File(fileName);
        if (!file.exists()) {
            return 0;
        }

        int loadedCount = 0;
        String title = "", book = "", author = "", date = "";
        String summary = "", idea = "", lesson = "", opinion = "";
        int rating = 3;
        boolean inRecord = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals("===JOURNAL===")) {
                    inRecord = true;
                    title = ""; book = ""; author = ""; date = "";
                    summary = ""; idea = ""; lesson = ""; opinion = "";
                    rating = 3;
                } else if (line.equals("===END_JOURNAL===")) {
                    if (inRecord && !title.isEmpty() && !isTitleExist(title)) {
                        Journal j = new Journal(
                            title, book, author, date,
                            summary, idea, lesson, opinion, rating
                        );
                        insertSilent(j);
                        bst.insert(j);
                        loadedCount++;
                    }
                    inRecord = false;
                } else if (inRecord) {
                    if (line.startsWith("TITLE:")) {
                        title = unescapeText(line.substring(6));
                    } else if (line.startsWith("BOOK:")) {
                        book = unescapeText(line.substring(5));
                    } else if (line.startsWith("AUTHOR:")) {
                        author = unescapeText(line.substring(7));
                    } else if (line.startsWith("DATE:")) {
                        date = unescapeText(line.substring(5));
                    } else if (line.startsWith("RATING:")) {
                        try {
                            rating = Integer.parseInt(line.substring(7).trim());
                            if (rating < 1 || rating > 5) rating = 3;
                        } catch (NumberFormatException ignored) {
                            rating = 3;
                        }
                    } else if (line.startsWith("SUMMARY:")) {
                        summary = unescapeText(line.substring(8));
                    } else if (line.startsWith("IDEA:")) {
                        idea = unescapeText(line.substring(5));
                    } else if (line.startsWith("LESSON:")) {
                        lesson = unescapeText(line.substring(7));
                    } else if (line.startsWith("OPINION:")) {
                        opinion = unescapeText(line.substring(8));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load journals: " + e.getMessage());
        }

        return loadedCount;
    }

    private String escapeText(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "");
    }

    private String unescapeText(String text) {
        if (text == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\\' && i + 1 < text.length()) {
                char next = text.charAt(++i);
                if (next == 'n') sb.append('\n');
                else if (next == '\\') sb.append('\\');
                else sb.append(next);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}

// ==========================================
// CLASS BSTNODE & JOURNALBST
// Indeks pencarian cepat berdasarkan judul
// ==========================================
class BSTNode {
    Journal data;
    BSTNode left;
    BSTNode right;

    BSTNode(Journal data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class JournalBST {
    BSTNode root;

    void insert(Journal journal) {
        root = insertRecursive(root, journal);
    }

    BSTNode insertRecursive(BSTNode current, Journal journal) {
        if (current == null) {
            return new BSTNode(journal);
        }

        int comparison = journal.journalTitle.compareToIgnoreCase(
            current.data.journalTitle
        );

        if (comparison < 0) {
            current.left = insertRecursive(current.left, journal);
        } else if (comparison > 0) {
            current.right = insertRecursive(current.right, journal);
        }

        return current;
    }

    Journal search(String title) {
        BSTNode result = searchRecursive(root, title);
        return (result != null) ? result.data : null;
    }

    BSTNode searchRecursive(BSTNode current, String title) {
        if (current == null) {
            return null;
        }

        int comparison = title.compareToIgnoreCase(
            current.data.journalTitle
        );

        if (comparison == 0) {
            return current;
        } else if (comparison < 0) {
            return searchRecursive(current.left, title);
        } else {
            return searchRecursive(current.right, title);
        }
    }

    void delete(String title) {
        root = deleteRecursive(root, title);
    }

    BSTNode deleteRecursive(BSTNode current, String title) {
        if (current == null) {
            return null;
        }

        int comparison = title.compareToIgnoreCase(
            current.data.journalTitle
        );

        if (comparison < 0) {
            current.left = deleteRecursive(current.left, title);
        } else if (comparison > 0) {
            current.right = deleteRecursive(current.right, title);
        } else {
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            BSTNode successor = findMinimum(current.right);
            current.data = successor.data;
            current.right = deleteRecursive(
                current.right,
                successor.data.journalTitle
            );
        }

        return current;
    }

    BSTNode findMinimum(BSTNode current) {
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
}

// ==========================================
// GUI SWING: READ & REFLECT
// ==========================================
class ReadReflectGUI extends JFrame {
    private final JournalLinkedList journals;
    private final JournalBST bst;
    private final String dataFilePath;

    private JTabbedPane tabbedPane;

    // Komponen Tab 1: Daftar & Sort
    private DefaultTableModel tableModel;
    private JTable journalTable;
    private JTextArea detailArea;
    private JLabel statusLabel;

    // Komponen Tab 2: Add / Edit Form
    private String editingOriginalTitle = null;
    private JLabel formModeLabel;
    private JTextField txtJournalTitle;
    private JTextField txtBookTitle;
    private JTextField txtAuthor;
    private JTextField txtDateCompleted;
    private JComboBox<Integer> cmbRating;
    private JTextArea txtSummary;
    private JTextArea txtInterestingIdea;
    private JTextArea txtLesson;
    private JTextArea txtOpinion;

    // Komponen Tab 3: Search (BST)
    private JTextField txtSearchTitle;
    private JTextArea searchResultArea;

    ReadReflectGUI(JournalLinkedList journals, JournalBST bst, String dataFilePath, int loadedCount) {
        this.journals = journals;
        this.bst = bst;
        this.dataFilePath = dataFilePath;

        setTitle("Read & Reflect — Personal Reading Journal");
        setSize(980, 640);
        setMinimumSize(new Dimension(820, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Pastikan file tersimpan juga ketika jendela GUI disilang (X)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                journals.saveToFile(dataFilePath);
            }
        });

        initComponents();

        if (loadedCount > 0) {
            refreshTable("Loaded " + loadedCount + " journal(s) from " + new File(dataFilePath).getName());
        } else {
            refreshTable(null);
        }
    }

    private void initComponents() {
        JPanel rootPanel = new JPanel(new BorderLayout(0, 10));
        rootPanel.setBorder(new EmptyBorder(12, 14, 12, 14));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("READ & REFLECT");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel subtitleLabel = new JLabel("Personal Reading Journal • Linked List, BST, Insertion Sort & Auto-Save");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(90, 90, 90));

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);
        rootPanel.add(headerPanel, BorderLayout.NORTH);

        // Tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Journals & Sort", buildListAndSortPanel());
        tabbedPane.addTab("Add / Edit Journal", buildFormPanel());
        tabbedPane.addTab("Search (BST)", buildSearchPanel());

        rootPanel.add(tabbedPane, BorderLayout.CENTER);

        // Footer status
        statusLabel = new JLabel("Ready.");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        rootPanel.add(statusLabel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
    }

    private JPanel buildListAndSortPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 8, 8, 8));

        // Toolbar Sort & CRUD
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnSortRating = new JButton("Sort by Rating (High -> Low)");
        JButton btnSortDate = new JButton("Sort by Date (Oldest -> Newest)");
        JButton btnEdit = new JButton("Edit Selected");
        JButton btnDelete = new JButton("Delete Selected");

        btnSortRating.addActionListener(e -> {
            journals.sortByRating();
            journals.saveToFile(dataFilePath);
            refreshTable("Sorted by Rating (Highest to Lowest) & saved.");
        });

        btnSortDate.addActionListener(e -> {
            journals.sortByDate();
            journals.saveToFile(dataFilePath);
            refreshTable("Sorted by Completion Date (Oldest to Newest) & saved.");
        });

        btnEdit.addActionListener(e -> loadSelectedJournalForEdit());
        btnDelete.addActionListener(e -> deleteSelectedJournal());

        topBar.add(btnSortRating);
        topBar.add(btnSortDate);
        topBar.add(new JSeparator(SwingConstants.VERTICAL));
        topBar.add(btnEdit);
        topBar.add(btnDelete);

        panel.add(topBar, BorderLayout.NORTH);

        // Split Pane: Tabel di atas, Detail review di bawah
        String[] columns = {"#", "Journal Title", "Book Title", "Author", "Date Completed", "Rating"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        journalTable = new JTable(tableModel);
        journalTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        journalTable.setRowHeight(24);
        journalTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedJournalDetail();
            }
        });

        JScrollPane tableScroll = new JScrollPane(journalTable);
        tableScroll.setPreferredSize(new Dimension(560, 260));

        detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setLineWrap(true);
        detailArea.setWrapStyleWord(true);
        detailArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        detailArea.setBorder(new EmptyBorder(8, 10, 8, 10));

        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailScroll.setBorder(BorderFactory.createTitledBorder("Journal Detail"));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tableScroll, detailScroll);
        splitPane.setDividerLocation(250);
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        formModeLabel = new JLabel("Mode: Add New Journal");
        formModeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(formModeLabel, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtJournalTitle = new JTextField();
        txtBookTitle = new JTextField();
        txtAuthor = new JTextField();
        txtDateCompleted = new JTextField();
        txtDateCompleted.setToolTipText("Format: YYYY-MM-DD");
        cmbRating = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});

        txtSummary = createFormTextArea(3);
        txtInterestingIdea = createFormTextArea(2);
        txtLesson = createFormTextArea(2);
        txtOpinion = createFormTextArea(2);

        int row = 0;
        addFieldRow(fieldsPanel, gbc, row++, "Journal Title *", txtJournalTitle, false);
        addFieldRow(fieldsPanel, gbc, row++, "Book Title *", txtBookTitle, false);
        addFieldRow(fieldsPanel, gbc, row++, "Author *", txtAuthor, false);
        addFieldRow(fieldsPanel, gbc, row++, "Date Completed (YYYY-MM-DD) *", txtDateCompleted, false);
        addFieldRow(fieldsPanel, gbc, row++, "Rating (1-5) *", cmbRating, false);
        addFieldRow(fieldsPanel, gbc, row++, "Book Summary", new JScrollPane(txtSummary), true);
        addFieldRow(fieldsPanel, gbc, row++, "Interesting Idea", new JScrollPane(txtInterestingIdea), true);
        addFieldRow(fieldsPanel, gbc, row++, "Lesson Learned", new JScrollPane(txtLesson), true);
        addFieldRow(fieldsPanel, gbc, row++, "Personal Opinion", new JScrollPane(txtOpinion), true);

        panel.add(new JScrollPane(fieldsPanel), BorderLayout.CENTER);

        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnClear = new JButton("Reset / Cancel Edit");
        JButton btnSave = new JButton("Save Journal");

        btnClear.addActionListener(e -> resetForm());
        btnSave.addActionListener(e -> saveJournalFromForm());

        buttonBar.add(btnClear);
        buttonBar.add(btnSave);
        panel.add(buttonBar, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel buildSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topPanel = new JPanel(new BorderLayout(8, 0));
        JLabel lblSearch = new JLabel("Journal Title:");
        txtSearchTitle = new JTextField();
        JButton btnSearch = new JButton("Search in BST");

        btnSearch.addActionListener(e -> performSearch());
        txtSearchTitle.addActionListener(e -> performSearch());

        topPanel.add(lblSearch, BorderLayout.WEST);
        topPanel.add(txtSearchTitle, BorderLayout.CENTER);
        topPanel.add(btnSearch, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        searchResultArea = new JTextArea();
        searchResultArea.setEditable(false);
        searchResultArea.setLineWrap(true);
        searchResultArea.setWrapStyleWord(true);
        searchResultArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchResultArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(searchResultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Search Result"));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JTextArea createFormTextArea(int rows) {
        JTextArea area = new JTextArea(rows, 25);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private void addFieldRow(JPanel panel, GridBagConstraints gbc, int row,
                             String labelText, Component comp, boolean tall) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.weighty = tall ? 0.3 : 0.0;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(comp, gbc);
    }

    private void refreshTable(String customStatus) {
        tableModel.setRowCount(0);
        Node current = journals.head;
        int num = 1;

        while (current != null) {
            Journal j = current.data;
            tableModel.addRow(new Object[]{
                num++,
                j.journalTitle,
                j.bookTitle,
                j.author,
                j.dateCompleted,
                j.rating + "/5"
            });
            current = current.next;
        }

        if (tableModel.getRowCount() > 0) {
            journalTable.setRowSelectionInterval(0, 0);
            showSelectedJournalDetail();
        } else {
            detailArea.setText("No journal available. Add a new journal in the 'Add / Edit Journal' tab.");
        }

        if (customStatus != null) {
            statusLabel.setText(customStatus);
        } else {
            statusLabel.setText("Total journals in Linked List: " + (num - 1));
        }
    }

    private void showSelectedJournalDetail() {
        int selectedRow = journalTable.getSelectedRow();
        if (selectedRow < 0) {
            detailArea.setText("");
            return;
        }

        String title = tableModel.getValueAt(selectedRow, 1).toString();
        Journal found = journals.findJournal(title);
        if (found != null) {
            detailArea.setText(found.formatDetail());
            detailArea.setCaretPosition(0);
        }
    }

    private void loadSelectedJournalForEdit() {
        int selectedRow = journalTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a journal to edit.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String title = tableModel.getValueAt(selectedRow, 1).toString();
        Journal target = journals.findJournal(title);
        if (target == null) {
            JOptionPane.showMessageDialog(this, "Journal not found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        editingOriginalTitle = target.journalTitle;
        formModeLabel.setText("Mode: Edit Journal (" + editingOriginalTitle + ")");
        txtJournalTitle.setText(target.journalTitle);
        txtBookTitle.setText(target.bookTitle);
        txtAuthor.setText(target.author);
        txtDateCompleted.setText(target.dateCompleted);
        cmbRating.setSelectedItem(target.rating);
        txtSummary.setText(target.summary);
        txtInterestingIdea.setText(target.interestingIdea);
        txtLesson.setText(target.lesson);
        txtOpinion.setText(target.opinion);

        tabbedPane.setSelectedIndex(1);
    }

    private void deleteSelectedJournal() {
        int selectedRow = journalTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a journal to delete.",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String title = tableModel.getValueAt(selectedRow, 1).toString();
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Delete journal \"" + title + "\"?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            journals.delete(title);
            bst.delete(title);
            journals.saveToFile(dataFilePath);

            if (title.equalsIgnoreCase(editingOriginalTitle)) {
                resetForm();
            }
            refreshTable("Deleted journal \"" + title + "\" & updated file.");
        }
    }

    private void saveJournalFromForm() {
        String newTitle = txtJournalTitle.getText().trim();
        String bookTitle = txtBookTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String dateCompleted = txtDateCompleted.getText().trim();
        Integer ratingObj = (Integer) cmbRating.getSelectedItem();
        int rating = (ratingObj != null) ? ratingObj : 3;

        String summary = txtSummary.getText().trim();
        String idea = txtInterestingIdea.getText().trim();
        String lesson = txtLesson.getText().trim();
        String opinion = txtOpinion.getText().trim();

        if (newTitle.isEmpty() || bookTitle.isEmpty() || author.isEmpty() || dateCompleted.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Journal Title, Book Title, Author, and Date Completed are required.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (rating < 1 || rating > 5) {
            JOptionPane.showMessageDialog(this,
                    "Rating must be between 1 and 5.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (editingOriginalTitle == null) {
            if (journals.isTitleExist(newTitle)) {
                JOptionPane.showMessageDialog(this,
                        "Journal title already exists!",
                        "Duplicate Title", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Journal created = new Journal(
                newTitle, bookTitle, author, dateCompleted,
                summary, idea, lesson, opinion, rating
            );
            journals.insertSilent(created);
            bst.insert(created);
            journals.saveToFile(dataFilePath);

            resetForm();
            refreshTable("Added & saved journal \"" + newTitle + "\".");
            tabbedPane.setSelectedIndex(0);
        } else {
            if (!editingOriginalTitle.equalsIgnoreCase(newTitle) && journals.isTitleExist(newTitle)) {
                JOptionPane.showMessageDialog(this,
                        "New journal title already exists!",
                        "Duplicate Title", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Journal target = journals.findJournal(editingOriginalTitle);
            if (target == null) {
                JOptionPane.showMessageDialog(this,
                        "Original journal not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            bst.delete(editingOriginalTitle);
            target.journalTitle = newTitle;
            target.bookTitle = bookTitle;
            target.author = author;
            target.dateCompleted = dateCompleted;
            target.summary = summary;
            target.interestingIdea = idea;
            target.lesson = lesson;
            target.opinion = opinion;
            target.rating = rating;
            bst.insert(target);
            journals.saveToFile(dataFilePath);

            resetForm();
            refreshTable("Updated & saved journal \"" + newTitle + "\".");
            tabbedPane.setSelectedIndex(0);
        }
    }

    private void resetForm() {
        editingOriginalTitle = null;
        formModeLabel.setText("Mode: Add New Journal");
        txtJournalTitle.setText("");
        txtBookTitle.setText("");
        txtAuthor.setText("");
        txtDateCompleted.setText("");
        cmbRating.setSelectedItem(5);
        txtSummary.setText("");
        txtInterestingIdea.setText("");
        txtLesson.setText("");
        txtOpinion.setText("");
    }

    private void performSearch() {
        String query = txtSearchTitle.getText().trim();
        if (query.isEmpty()) {
            searchResultArea.setText("Please enter a journal title to search.");
            return;
        }

        Journal result = bst.search(query);
        if (result != null) {
            searchResultArea.setText("Journal Found in BST:\n\n" + result.formatDetail());
            searchResultArea.setCaretPosition(0);
            statusLabel.setText("BST search found: " + result.journalTitle);
        } else {
            searchResultArea.setText("Journal with title \"" + query + "\" was not found in BST.");
            statusLabel.setText("BST search: not found.");
        }
    }
}

// ==========================================
// MAIN PROGRAM (GUI DEFAULT + FALLBACK CONSOLE)
// ==========================================
public class Main {
    static final String DATA_FILE = "journals_data.txt";
    static Scanner input = new Scanner(System.in);
    static JournalLinkedList journals = new JournalLinkedList();
    static JournalBST bst = new JournalBST();

    public static void main(String[] args) {
        int loadedCount = journals.loadFromFile(DATA_FILE, bst);

        if (!GraphicsEnvironment.isHeadless()) {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception ignored) {
                }
                new ReadReflectGUI(journals, bst, DATA_FILE, loadedCount).setVisible(true);
            });
        } else {
            if (loadedCount > 0) {
                System.out.println("Loaded " + loadedCount + " journal(s) from " + DATA_FILE);
            }
            runConsoleApp();
        }
    }

    static void runConsoleApp() {
        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("             READ & REFLECT");
            System.out.println("        PERSONAL READING JOURNAL");
            System.out.println("======================================");
            System.out.println("1. Add New Journal");
            System.out.println("2. View All Journals");
            System.out.println("3. Search Journal");
            System.out.println("4. Edit Journal");
            System.out.println("5. Delete Journal");
            System.out.println("6. Sort Journals");
            System.out.println("7. Exit");
            System.out.println("--------------------------------------");

            choice = readInt("Choose Menu: ");

            switch (choice) {
                case 1:
                    addJournal();
                    break;
                case 2:
                    journals.displayAll();
                    break;
                case 3:
                    searchJournal();
                    break;
                case 4:
                    editJournal();
                    break;
                case 5:
                    deleteJournal();
                    break;
                case 6:
                    sortJournals();
                    break;
                case 7:
                    journals.saveToFile(DATA_FILE);
                    System.out.println("Thank you for using Read & Reflect!");
                    break;
                default:
                    System.out.println("Invalid menu choice!");
            }

        } while (choice != 7);
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static void addJournal() {
        System.out.println("\n========== ADD NEW JOURNAL ==========");

        System.out.print("Journal Title: ");
        String journalTitle = input.nextLine().trim();

        if (journalTitle.isEmpty()) {
            System.out.println("Journal title cannot be empty!");
            return;
        }

        if (journals.isTitleExist(journalTitle)) {
            System.out.println("Journal title already exists!");
            return;
        }

        System.out.print("Book Title: ");
        String bookTitle = input.nextLine();

        System.out.print("Author: ");
        String author = input.nextLine();

        System.out.print("Date Completed (YYYY-MM-DD): ");
        String dateCompleted = input.nextLine();

        System.out.print("Book Summary: ");
        String summary = input.nextLine();

        System.out.print("Interesting Idea: ");
        String interestingIdea = input.nextLine();

        System.out.print("Lesson Learned: ");
        String lesson = input.nextLine();

        System.out.print("Personal Opinion: ");
        String opinion = input.nextLine();

        int rating = readInt("Rating (1-5): ");
        if (rating < 1 || rating > 5) {
            System.out.println("Rating must be between 1 and 5!");
            return;
        }

        Journal journal = new Journal(
            journalTitle, bookTitle, author, dateCompleted,
            summary, interestingIdea, lesson, opinion, rating
        );

        journals.insert(journal);
        bst.insert(journal);
        journals.saveToFile(DATA_FILE);
    }

    static void searchJournal() {
        System.out.println("\n========== SEARCH JOURNAL ==========");
        System.out.print("Enter Journal Title: ");
        String title = input.nextLine().trim();

        Journal result = bst.search(title);

        if (result != null) {
            System.out.println("\nJournal Found!");
            result.display();
        } else {
            System.out.println("\nJournal not found!");
        }
    }

    static void editJournal() {
        System.out.println("\n========== EDIT JOURNAL ==========");
        System.out.print("Enter Current Journal Title: ");
        String oldTitle = input.nextLine().trim();

        Journal journal = journals.findJournal(oldTitle);

        if (journal == null) {
            System.out.println("Journal not found!");
            return;
        }

        System.out.println("\nJournal Found!");
        journal.display();

        System.out.println("\nEnter New Journal Information");

        System.out.print("New Journal Title: ");
        String newTitle = input.nextLine().trim();

        if (newTitle.isEmpty()) {
            System.out.println("Journal title cannot be empty! Edit cancelled.");
            return;
        }

        if (!oldTitle.equalsIgnoreCase(newTitle) && journals.isTitleExist(newTitle)) {
            System.out.println("Journal title already exists! Edit cancelled.");
            return;
        }

        System.out.print("New Book Title: ");
        String newBookTitle = input.nextLine();

        System.out.print("New Author: ");
        String newAuthor = input.nextLine();

        System.out.print("New Date Completed (YYYY-MM-DD): ");
        String newDate = input.nextLine();

        System.out.print("New Summary: ");
        String newSummary = input.nextLine();

        System.out.print("New Interesting Idea: ");
        String newIdea = input.nextLine();

        System.out.print("New Lesson: ");
        String newLesson = input.nextLine();

        System.out.print("New Opinion: ");
        String newOpinion = input.nextLine();

        int newRating = readInt("New Rating (1-5): ");
        if (newRating < 1 || newRating > 5) {
            System.out.println("Invalid rating. Edit cancelled.");
            return;
        }

        bst.delete(oldTitle);

        journal.journalTitle = newTitle;
        journal.bookTitle = newBookTitle;
        journal.author = newAuthor;
        journal.dateCompleted = newDate;
        journal.summary = newSummary;
        journal.interestingIdea = newIdea;
        journal.lesson = newLesson;
        journal.opinion = newOpinion;
        journal.rating = newRating;

        bst.insert(journal);
        journals.saveToFile(DATA_FILE);

        System.out.println("Journal successfully updated!");
    }

    static void deleteJournal() {
        System.out.println("\n========== DELETE JOURNAL ==========");
        System.out.print("Enter Journal Title: ");
        String title = input.nextLine().trim();

        Journal journal = journals.findJournal(title);

        if (journal == null) {
            System.out.println("Journal not found!");
            return;
        }

        System.out.println("\nJournal to be deleted:");
        journal.display();

        System.out.print("Are you sure? (Y/N): ");
        String confirmation = input.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            journals.delete(title);
            bst.delete(title);
            journals.saveToFile(DATA_FILE);
            System.out.println("Journal successfully deleted!");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    static void sortJournals() {
        int choice;

        do {
            System.out.println("\n========== SORT JOURNALS ==========");
            System.out.println("1. Sort by Rating (Highest to Lowest)");
            System.out.println("2. Sort by Completion Date (Oldest to Newest)");
            System.out.println("3. Back to Main Menu");

            choice = readInt("Choose Menu: ");

            switch (choice) {
                case 1:
                    journals.sortByRating();
                    journals.saveToFile(DATA_FILE);
                    System.out.println("\nJournals sorted by highest rating!");
                    journals.displayAll();
                    break;
                case 2:
                    journals.sortByDate();
                    journals.saveToFile(DATA_FILE);
                    System.out.println("\nJournals sorted by oldest date!");
                    journals.displayAll();
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid menu choice!");
            }

        } while (choice != 3);
    }
}