import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * College Event Management System - merged single-file source.
 */

// === Merged from AboutPage.java ===
/**
 * Screen G: About Us / Contact Page
 * College history, system architecture information, contact helpline,
 * and an interactive feedback form with star ratings and validation.
 */
class AboutPage extends JPanel {
    private MainFrame mainFrame;

    private UIComponents.ModernTextField txtName;
    private UIComponents.ModernTextField txtEmail;
    private JComboBox<String> comboCategory;
    private UIComponents.ModernTextArea txtMessage;
    private int selectedRating = 5;
    private JPanel starsPanel;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public AboutPage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        buildUI();
    }

    private void buildUI() {
        UIComponents.ScrollablePanel scrollContent = new UIComponents.ScrollablePanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(UIComponents.COLOR_BG);
        scrollContent.setBorder(new EmptyBorder(26, 32, 32, 32));

        // 1. Header
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 2));
        titlePanel.setOpaque(false);
        titlePanel.setMaximumSize(new Dimension(2000, 50));

        JLabel lblTitle = new JLabel("About Us & Campus Contact");
        lblTitle.setFont(UIComponents.fontHero());
        lblTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblSub = new JLabel("Connect with the College Student Council and Event Coordination Committee.");
        lblSub.setFont(UIComponents.fontBody());
        lblSub.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        titlePanel.add(lblTitle);
        titlePanel.add(lblSub);

        // 2. Main Two Column Layout (Left: Info & Helpline, Right: Interactive Feedback
        // Form)
        JPanel contentRow = new JPanel(new GridLayout(1, 2, 24, 0));
        contentRow.setOpaque(false);

        // --- Left: College & System Info Card ---
        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.setOpaque(false);

        // College Card
        UIComponents.ModernCard collegeCard = new UIComponents.ModernCard(22);
        collegeCard.setLayout(new BorderLayout(16, 12));
        collegeCard.setMaximumSize(new Dimension(2000, 240));

        UIComponents.CollegeCrest crest = new UIComponents.CollegeCrest(64);
        JPanel textP = new JPanel();
        textP.setLayout(new BoxLayout(textP, BoxLayout.Y_AXIS));
        textP.setOpaque(false);

        JLabel lblCollege = new JLabel("AMC COLLEGE OF ENGINEERING AND MANAGEMENT");
        lblCollege.setFont(UIComponents.fontSubtitle());
        lblCollege.setForeground(UIComponents.COLOR_DEEP_PURPLE);

        JLabel lblAffil = new JLabel("Autonomous NAAC 'A++' Accredited Institution");
        lblAffil.setFont(UIComponents.fontSmallBold());
        lblAffil.setForeground(UIComponents.COLOR_GOLD);

        JLabel lblBio = new JLabel("<html><body style='width: 380px; line-height: 1.4; color: #554F66;'>"
                + "Established with a vision for innovation, research, and holistic student development. "
                + "AMC College hosts over 50 premier inter-collegiate fests, robotics arena championships, "
                + "cultural spectacles, and sports meets annually."
                + "</body></html>");
        lblBio.setFont(UIComponents.fontBody());

        textP.add(lblCollege);
        textP.add(Box.createVerticalStrut(4));
        textP.add(lblAffil);
        textP.add(Box.createVerticalStrut(10));
        textP.add(lblBio);

        collegeCard.add(crest, BorderLayout.WEST);
        collegeCard.add(textP, BorderLayout.CENTER);

        // Contact & Help Desk Card
        UIComponents.ModernCard contactCard = new UIComponents.ModernCard(20);
        contactCard.setLayout(new BoxLayout(contactCard, BoxLayout.Y_AXIS));
        contactCard.setMaximumSize(new Dimension(2000, 210));

        JLabel lblContactHead = new JLabel("Campus Event Helpdesk");
        lblContactHead.setFont(UIComponents.fontSubtitle());
        lblContactHead.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        contactCard.add(lblContactHead);
        contactCard.add(Box.createVerticalStrut(12));
        contactCard
                .add(createContactItem("Campus Address",
                        "ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â 16th km Bannerghatta Road, Bengaluru, Karnataka 560083"));
        contactCard.add(Box.createVerticalStrut(6));
        contactCard.add(createContactItem("Helpline Phone", "ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã…Â¾ +91 (020) 2894-3300 / +91 98223-00112"));
        contactCard.add(Box.createVerticalStrut(6));
        contactCard.add(createContactItem("Official Email", "ÃƒÂ¢Ã…â€œÃ¢â‚¬Â° eventscouncil@amceducation.in"));
        contactCard.add(Box.createVerticalStrut(6));
        contactCard
                .add(createContactItem("Operating Hours", "ÃƒÂ¢Ã‚ÂÃ‚Â° Monday ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ Friday: 08:30 AM ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ 04:30 PM"));

        // System Specs Card
        UIComponents.ModernCard techCard = new UIComponents.ModernCard(16);
        techCard.setLayout(new BorderLayout(10, 0));
        techCard.setCardBackground(UIComponents.COLOR_SURFACE_ALT);
        techCard.setMaximumSize(new Dimension(2000, 70));

        JLabel lblArch = new JLabel("<html><b>Pure Java Swing & AWT Architecture</b><br>"
                + "<font color='#6E6782'>No external databases ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ In-memory ArrayLists ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Custom Graphics2D rendering</font></html>");
        lblArch.setFont(UIComponents.fontSmall());

        techCard.add(lblArch, BorderLayout.CENTER);

        leftCol.add(collegeCard);
        leftCol.add(Box.createVerticalStrut(16));
        leftCol.add(contactCard);
        leftCol.add(Box.createVerticalStrut(16));
        leftCol.add(techCard);

        // --- Right: Interactive Feedback Form ---
        UIComponents.ModernCard feedbackCard = new UIComponents.ModernCard(24);
        feedbackCard.setLayout(new BoxLayout(feedbackCard, BoxLayout.Y_AXIS));
        feedbackCard.setBackground(Color.WHITE);

        JLabel lblFeedHead = new JLabel("Share Your Feedback & Inquiries");
        lblFeedHead.setFont(UIComponents.fontSubtitle());
        lblFeedHead.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblFeedSub = new JLabel("Help us improve college fests, workshops, and facilities.");
        lblFeedSub.setFont(UIComponents.fontBody());
        lblFeedSub.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        txtName = new UIComponents.ModernTextField("Your full name");
        txtEmail = new UIComponents.ModernTextField("Your college email address");

        String[] catTypes = { "General Feedback", "Event Suggestion", "Facility Request",
                "Bug Report / Technical Issue" };
        comboCategory = new JComboBox<>(catTypes);
        comboCategory.setFont(UIComponents.fontBody());
        comboCategory.setBackground(Color.WHITE);
        comboCategory.setPreferredSize(new Dimension(comboCategory.getPreferredSize().width, 38));

        // Interactive Star Rating Selector
        starsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        starsPanel.setOpaque(false);
        rebuildStarRating();

        txtMessage = new UIComponents.ModernTextArea(4, 20, "Write your message, suggestions, or queries here...");
        JScrollPane scrollMsg = new JScrollPane(txtMessage);
        scrollMsg.setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));
        // scrollMsg's wheel events link to outer after outer is created (see below)

        // Action Buttons Row
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setMaximumSize(new Dimension(2000, 42));

        UIComponents.OutlineButton btnClear = new UIComponents.OutlineButton("Clear", UIComponents.COLOR_TEXT_MUTED);
        btnClear.addActionListener(e -> resetForm());

        UIComponents.GradientButton btnSubmit = new UIComponents.GradientButton("Submit Feedback",
                UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnSubmit.addActionListener(e -> submitFeedback());

        btnRow.add(btnClear);
        btnRow.add(btnSubmit);

        // Assemble Form
        feedbackCard.add(lblFeedHead);
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(lblFeedSub);
        feedbackCard.add(Box.createVerticalStrut(14));

        feedbackCard.add(createFieldLabel("Your Name *"));
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(txtName);
        feedbackCard.add(Box.createVerticalStrut(10));

        feedbackCard.add(createFieldLabel("College Email *"));
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(txtEmail);
        feedbackCard.add(Box.createVerticalStrut(10));

        feedbackCard.add(createFieldLabel("Feedback Category *"));
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(comboCategory);
        feedbackCard.add(Box.createVerticalStrut(10));

        feedbackCard.add(createFieldLabel("Overall Experience Rating *"));
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(starsPanel);
        feedbackCard.add(Box.createVerticalStrut(10));

        feedbackCard.add(createFieldLabel("Message / Details *"));
        feedbackCard.add(Box.createVerticalStrut(4));
        feedbackCard.add(scrollMsg);
        feedbackCard.add(Box.createVerticalStrut(18));
        feedbackCard.add(btnRow);

        contentRow.add(leftCol);
        contentRow.add(feedbackCard);

        scrollContent.add(titlePanel);
        scrollContent.add(Box.createVerticalStrut(20));
        scrollContent.add(contentRow);
        scrollContent.add(Box.createVerticalStrut(24));

        // 3. Campus Annual Event Timeline Section
        JLabel lblTimelineHead = new JLabel("AMC College Annual Event Milestone Calendar");
        lblTimelineHead.setFont(UIComponents.fontSubtitle());
        lblTimelineHead.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        scrollContent.add(lblTimelineHead);
        scrollContent.add(Box.createVerticalStrut(12));
        scrollContent.add(createCalendarTimelineCard());
        scrollContent.add(Box.createVerticalStrut(24));

        // 4. Frequently Asked Questions (FAQ) Section
        JLabel lblFaqHead = new JLabel("Frequently Asked Questions (Campus Event Guidelines)");
        lblFaqHead.setFont(UIComponents.fontSubtitle());
        lblFaqHead.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        scrollContent.add(lblFaqHead);
        scrollContent.add(Box.createVerticalStrut(12));
        scrollContent.add(createFaqCard());
        scrollContent.add(Box.createVerticalStrut(36));

        JScrollPane scrollPane = UIComponents.createModernScrollPane(scrollContent);
        UIComponents.linkInnerScrollPane(scrollMsg, scrollPane);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createCalendarTimelineCard() {
        UIComponents.ModernCard card = new UIComponents.ModernCard(18);
        card.setLayout(new GridLayout(1, 4, 14, 0));
        card.setMaximumSize(new Dimension(2000, 130));

        card.add(createTimelineItem("OCT ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ NOV", "Cultural Odyssey",
                "Music, drama, and fresher induction nights.",
                UIComponents.COLOR_PINK));
        card.add(createTimelineItem("DEC ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ JAN", "TechNova Hackfest",
                "24-hr code sprints and combat robotics clash.",
                UIComponents.COLOR_TURQUOISE));
        card.add(createTimelineItem("JAN ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ FEB", "Sports Olympiad",
                "Knockout cricket, basketball, and athletics.",
                UIComponents.COLOR_GOLD));
        card.add(
                createTimelineItem("FEB ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Å“ MAR", "Spring Mega Fest", "Celebrity concerts, art expos, and awards.",
                        UIComponents.COLOR_VIOLET));

        return card;
    }

    private JPanel createTimelineItem(String period, String title, String desc, Color color) {
        JPanel p = new JPanel(new GridLayout(3, 1, 0, 4));
        p.setOpaque(false);

        JLabel lPeriod = new JLabel(period);
        lPeriod.setFont(UIComponents.fontSmallBold());
        lPeriod.setForeground(color);

        JLabel lTitle = new JLabel(title);
        lTitle.setFont(UIComponents.fontBodyBold());
        lTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lDesc = new JLabel(
                "<html><body style='width: 180px; font-size: 11px; color: #6E6782;'>" + desc + "</body></html>");

        p.add(lPeriod);
        p.add(lTitle);
        p.add(lDesc);
        return p;
    }

    private JPanel createFaqCard() {
        UIComponents.ModernCard card = new UIComponents.ModernCard(20);
        card.setLayout(new GridLayout(3, 1, 0, 14));
        card.setMaximumSize(new Dimension(2000, 220));

        card.add(createFaqItem(
                "Q: How do I receive my official college participation certificate?",
                "A: Certificates with verifiable QR verification are automatically issued to your student email within 48 hours of event completion."));
        card.add(createFaqItem(
                "Q: Can I register for multiple events across different categories?",
                "A: Yes! Students can enroll in as many events as desired, provided their scheduled time slots do not overlap."));
        card.add(createFaqItem(
                "Q: What is the cancellation policy if I can no longer attend?",
                "A: You can cancel your pass anytime from 'My Registrations'. Your seat will immediately be returned to other students."));

        return card;
    }

    private JPanel createFaqItem(String question, String answer) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 3));
        p.setOpaque(false);

        JLabel qLbl = new JLabel(question);
        qLbl.setFont(UIComponents.fontBodyBold());
        qLbl.setForeground(UIComponents.COLOR_DEEP_PURPLE);

        JLabel aLbl = new JLabel("<html><body style='width: 780px; color: #554F66; font-size: 12px; line-height: 1.3;'>"
                + answer + "</body></html>");

        p.add(qLbl);
        p.add(aLbl);
        return p;
    }

    private void rebuildStarRating() {
        starsPanel.removeAll();
        for (int i = 1; i <= 5; i++) {
            final int starVal = i;
            JButton starBtn = new JButton(i <= selectedRating ? "ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦" : "ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â ");
            starBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
            starBtn.setForeground(i <= selectedRating ? UIComponents.COLOR_GOLD : UIComponents.COLOR_BORDER);
            starBtn.setContentAreaFilled(false);
            starBtn.setBorderPainted(false);
            starBtn.setFocusPainted(false);
            starBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            starBtn.setBorder(new EmptyBorder(0, 2, 0, 2));

            starBtn.addActionListener(e -> {
                selectedRating = starVal;
                rebuildStarRating();
            });

            starsPanel.add(starBtn);
        }
        JLabel scoreLbl = new JLabel(" (" + selectedRating + " / 5 Stars)");
        scoreLbl.setFont(UIComponents.fontSmallBold());
        scoreLbl.setForeground(UIComponents.COLOR_TEXT_SECONDARY);
        starsPanel.add(scoreLbl);

        starsPanel.revalidate();
        starsPanel.repaint();
    }

    private JPanel createContactItem(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 1));
        p.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(UIComponents.fontSmall());
        l.setForeground(UIComponents.COLOR_TEXT_MUTED);

        JLabel v = new JLabel(value);
        v.setFont(UIComponents.fontBodyBold());
        v.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        p.add(l);
        p.add(v);
        return p;
    }

    private JLabel createFieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIComponents.fontSmallBold());
        l.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        return l;
    }

    private void submitFeedback() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String category = (String) comboCategory.getSelectedItem();
        String message = txtMessage.getText().trim();

        if (name.isEmpty()) {
            UIComponents.ModernDialog.showError(this, "Validation Error", "Please provide your name.");
            txtName.requestFocus();
            return;
        }

        if (email.isEmpty() || !EMAIL_PATTERN.matcher(email).matches()) {
            UIComponents.ModernDialog.showError(this, "Validation Error",
                    "Please provide a valid college email address.");
            txtEmail.requestFocus();
            return;
        }

        if (message.isEmpty()) {
            UIComponents.ModernDialog.showError(this, "Validation Error",
                    "Please write a message or description for your feedback.");
            txtMessage.requestFocus();
            return;
        }

        String fbId = "FB-" + (10 + EventManager.getInstance().getAllFeedbacks().size() + 1);
        Feedback fb = new Feedback(fbId, name, email, category, selectedRating, message);
        EventManager.getInstance().addFeedback(fb);

        UIComponents.ModernDialog.showSuccess(this, "Thank You! ÃƒÂ°Ã…Â¸Ã…Â½Ã¢â‚¬Â°",
                "Your feedback has been received and routed to the Event Council.\nReference Ticket ID: " + fbId);

        resetForm();
    }

    private void resetForm() {
        txtName.setText("");
        txtEmail.setText("");
        txtMessage.setText("");
        comboCategory.setSelectedIndex(0);
        selectedRating = 5;
        rebuildStarRating();
    }
}

// === Merged from AdminDashboard.java ===
/**
 * Screen F: Admin Dashboard
 * Comprehensive administration panel with dynamic KPI stat cards,
 * Event CRUD (Add/Edit/Delete), Registration management (Filter/Search/Cancel),
 * and custom Graphics2D analytics charts (Category Bar Chart & Department Distribution).
 */
class AdminDashboard extends JPanel implements EventManager.DataChangeListener {
    private MainFrame mainFrame;    

    // Stat Cards
    private UIComponents.StatCard cardTotalEvents;
    private UIComponents.StatCard cardTotalRegistrations;
    private UIComponents.StatCard cardAvailableSeats;
    private UIComponents.StatCard cardTopCategory;

    // Tabbed Pane
    private JTabbedPane tabbedPane;

    // Events Table Components
    private JTable tableEvents;
    private DefaultTableModel modelEvents;
    private UIComponents.ModernTextField txtSearchEvents;

    // Registrations Table Components
    private JTable tableRegistrations;
    private DefaultTableModel modelRegistrations;
    private UIComponents.ModernTextField txtSearchReg;
    private JComboBox<String> comboFilterEvent;

    // Analytics Chart Panel
    private AnalyticsChartPanel analyticsPanel;

    // Outer scroll pane reference ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Â used to link inner table scroll panes
    private JScrollPane outerScrollPane;

    public AdminDashboard(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        EventManager.getInstance().addListener(this);

        buildUI();
        refreshAllData();
    }

    private void buildUI() {
        UIComponents.ScrollablePanel mainWrapper = new UIComponents.ScrollablePanel(new BorderLayout(0, 18));
        mainWrapper.setBackground(UIComponents.COLOR_BG);
        mainWrapper.setBorder(new EmptyBorder(22, 28, 24, 28));
        mainWrapper.setPreferredSize(new Dimension(950, 760));

        // 1. Header Title
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);

        JLabel lblTitle = new JLabel("Admin Control Center");
        lblTitle.setFont(UIComponents.fontHero());
        lblTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblSub = new JLabel("Manage college fests, registrations, and review campus participation analytics.");
        lblSub.setFont(UIComponents.fontBody());
        lblSub.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        titleBox.add(lblTitle);
        titleBox.add(lblSub);

        UIComponents.GradientButton btnQuickAdd = new UIComponents.GradientButton("+ Add New Event", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnQuickAdd.addActionListener(e -> showAddEventDialog(null));

        header.add(titleBox, BorderLayout.WEST);
        header.add(btnQuickAdd, BorderLayout.EAST);

        // 2. Stats Row (4 Cards)
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 16, 0));
        statsGrid.setOpaque(false);
        statsGrid.setPreferredSize(new Dimension(1000, 95));

        cardTotalEvents         = new UIComponents.StatCard("TOTAL EVENTS", "0", "Managed events", UIComponents.COLOR_DEEP_PURPLE, "calendar");
        cardTotalRegistrations  = new UIComponents.StatCard("REGISTRATIONS", "0", "Active enrollments", UIComponents.COLOR_VIOLET, "ticket");
        cardAvailableSeats      = new UIComponents.StatCard("OPEN CAPACITY", "0", "Total spots open", UIComponents.COLOR_TURQUOISE, "users");
        cardTopCategory         = new UIComponents.StatCard("TOP CATEGORY", "None", "Most participants", UIComponents.COLOR_GOLD, "trophy");

        statsGrid.add(cardTotalEvents);
        statsGrid.add(cardTotalRegistrations);
        statsGrid.add(cardAvailableSeats);
        statsGrid.add(cardTopCategory);

        // 3. Tabbed Workspace
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIComponents.fontBodyBold());
        tabbedPane.setBackground(UIComponents.COLOR_BG);
        tabbedPane.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        tabbedPane.addTab("Events Management", createEventsTab());
        tabbedPane.addTab("Student Registrations", createRegistrationsTab());
        tabbedPane.addTab("Analytics & Reports", createAnalyticsTab());

        JPanel centerPanel = new JPanel(new BorderLayout(0, 16));
        centerPanel.setOpaque(false);
        centerPanel.add(statsGrid, BorderLayout.NORTH);
        centerPanel.add(tabbedPane, BorderLayout.CENTER);

        mainWrapper.add(header, BorderLayout.NORTH);
        mainWrapper.add(centerPanel, BorderLayout.CENTER);

        JScrollPane scrollPane = UIComponents.createModernScrollPane(mainWrapper);
        outerScrollPane = scrollPane;
        add(scrollPane, BorderLayout.CENTER);
    }

    // --- Tab 1: Event Management ---
    private JPanel createEventsTab() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Toolbar
        JPanel toolbar = new JPanel(new BorderLayout(12, 0));
        toolbar.setOpaque(false);

        txtSearchEvents = new UIComponents.ModernTextField("Search events by title or venue...");
        txtSearchEvents.setPreferredSize(new Dimension(320, 38));
        txtSearchEvents.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                refreshEventsTable();
            }
        });

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnBar.setOpaque(false);

        UIComponents.OutlineButton btnEdit = new UIComponents.OutlineButton("Edit Selected", UIComponents.COLOR_VIOLET);
        btnEdit.addActionListener(e -> {
            int row = tableEvents.getSelectedRow();
            if (row < 0) {
                UIComponents.ModernDialog.showInfo(this, "Select Event", "Please select an event row from the table to edit.");
                return;
            }
            int modelRow = tableEvents.convertRowIndexToModel(row);
            String eventId = (String) modelEvents.getValueAt(modelRow, 0);
            Event ev = EventManager.getInstance().getEventById(eventId);
            if (ev != null) {
                showAddEventDialog(ev);
            }
        });

        UIComponents.OutlineButton btnDelete = new UIComponents.OutlineButton("Delete Selected", UIComponents.COLOR_DANGER);
        btnDelete.addActionListener(e -> {
            int row = tableEvents.getSelectedRow();
            if (row < 0) {
                UIComponents.ModernDialog.showInfo(this, "Select Event", "Please select an event to delete.");
                return;
            }
            int modelRow = tableEvents.convertRowIndexToModel(row);
            String eventId = (String) modelEvents.getValueAt(modelRow, 0);
            String title = (String) modelEvents.getValueAt(modelRow, 1);
            boolean confirm = UIComponents.ModernDialog.showConfirm(this, "Delete Event",
                    "Are you sure you want to permanently delete:\n\"" + title + "\" (" + eventId + ")?\nAll associated registrations will also be removed.");
            if (confirm) {
                EventManager.getInstance().deleteEvent(eventId);
                UIComponents.ModernDialog.showSuccess(this, "Deleted", "Event deleted successfully.");
            }
        });

        btnBar.add(btnEdit);
        btnBar.add(btnDelete);

        toolbar.add(txtSearchEvents, BorderLayout.WEST);
        toolbar.add(btnBar, BorderLayout.EAST);

        // Events Table
        String[] columns = {"Event ID", "Title", "Category", "Date", "Venue", "Capacity", "Booked", "Seats Left"};
        modelEvents = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tableEvents = new JTable(modelEvents);
        styleTable(tableEvents);

        JScrollPane scrollTable = new JScrollPane(tableEvents);
        scrollTable.setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));
        scrollTable.getVerticalScrollBar().setUI(new UIComponents.ModernScrollBarUI());
        // Forward wheel events to the outer scroll pane when at table boundary
        SwingUtilities.invokeLater(() -> { if (outerScrollPane != null) UIComponents.linkInnerScrollPane(scrollTable, outerScrollPane); });

        p.add(toolbar, BorderLayout.NORTH);
        p.add(scrollTable, BorderLayout.CENTER);

        return p;
    }

    // --- Tab 2: Registrations Management ---
    private JPanel createRegistrationsTab() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Toolbar
        JPanel toolbar = new JPanel(new BorderLayout(12, 0));
        toolbar.setOpaque(false);

        JPanel leftFilters = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftFilters.setOpaque(false);

        txtSearchReg = new UIComponents.ModernTextField("Search by student or pass ID...");
        txtSearchReg.setPreferredSize(new Dimension(280, 38));
        txtSearchReg.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                refreshRegistrationsTable();
            }
        });

        comboFilterEvent = new JComboBox<>();
        comboFilterEvent.setFont(UIComponents.fontBody());
        comboFilterEvent.setPreferredSize(new Dimension(240, 38));
        comboFilterEvent.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                refreshRegistrationsTable();
            }
        });

        leftFilters.add(txtSearchReg);
        leftFilters.add(comboFilterEvent);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightActions.setOpaque(false);

        UIComponents.OutlineButton btnCancelReg = new UIComponents.OutlineButton("Cancel Pass", UIComponents.COLOR_DANGER);
        btnCancelReg.addActionListener(e -> {
            int row = tableRegistrations.getSelectedRow();
            if (row < 0) {
                UIComponents.ModernDialog.showInfo(this, "Select Registration", "Please select a registration row to cancel.");
                return;
            }
            int modelRow = tableRegistrations.convertRowIndexToModel(row);
            String regId = (String) modelRegistrations.getValueAt(modelRow, 0);
            String name = (String) modelRegistrations.getValueAt(modelRow, 1);
            boolean confirm = UIComponents.ModernDialog.showConfirm(this, "Cancel Registration",
                    "Cancel registration pass " + regId + " for " + name + "?");
            if (confirm) {
                EventManager.getInstance().cancelRegistration(regId);
                UIComponents.ModernDialog.showSuccess(this, "Cancelled", "Registration cancelled and seat restored.");
            }
        });

        UIComponents.GradientButton btnExport = new UIComponents.GradientButton("Export Report", UIComponents.COLOR_VIOLET, UIComponents.COLOR_TURQUOISE);
        btnExport.addActionListener(e -> showExportSummaryModal());

        rightActions.add(btnCancelReg);
        rightActions.add(btnExport);

        toolbar.add(leftFilters, BorderLayout.WEST);
        toolbar.add(rightActions, BorderLayout.EAST);

        // Registrations Table
        String[] regCols = {"Pass ID", "Student Name", "Student ID", "Department", "Year", "Event", "Contact", "Status"};
        modelRegistrations = new DefaultTableModel(regCols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tableRegistrations = new JTable(modelRegistrations);
        styleTable(tableRegistrations);

        JScrollPane scrollTable = new JScrollPane(tableRegistrations);
        scrollTable.setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));
        scrollTable.getVerticalScrollBar().setUI(new UIComponents.ModernScrollBarUI());
        // Forward wheel events to the outer scroll pane when at table boundary
        SwingUtilities.invokeLater(() -> { if (outerScrollPane != null) UIComponents.linkInnerScrollPane(scrollTable, outerScrollPane); });

        p.add(toolbar, BorderLayout.NORTH);
        p.add(scrollTable, BorderLayout.CENTER);

        return p;
    }

    // --- Tab 3: Analytics & Visual Charts ---
    private JPanel createAnalyticsTab() {
        analyticsPanel = new AnalyticsChartPanel();
        return analyticsPanel;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(34);
        table.setFont(UIComponents.fontBody());
        table.setSelectionBackground(new Color(0x71, 0x38, 0xC8, 40));
        table.setSelectionForeground(UIComponents.COLOR_TEXT_PRIMARY);
        table.setGridColor(UIComponents.COLOR_BORDER);
        table.setShowGrid(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(UIComponents.fontBodyBold());
        header.setBackground(UIComponents.COLOR_SURFACE_ALT);
        header.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        header.setPreferredSize(new Dimension(header.getWidth(), 38));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.setDefaultRenderer(Object.class, new ModernTableCellRenderer());
    }

    private static class ModernTableCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int col) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
            setBorder(new EmptyBorder(0, 10, 0, 10));

            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(0xFB, 0xFA, 0xFE));
            }

            if (value != null && "Confirmed".equalsIgnoreCase(value.toString())) {
                setForeground(UIComponents.COLOR_SUCCESS);
                setFont(UIComponents.fontBodyBold());
            } else if (value != null && "Cancelled".equalsIgnoreCase(value.toString())) {
                setForeground(UIComponents.COLOR_DANGER);
                setFont(UIComponents.fontBodyBold());
            } else {
                setForeground(UIComponents.COLOR_TEXT_PRIMARY);
                setFont(UIComponents.fontBody());
            }

            return c;
        }
    }

    private void refreshEventsTable() {
        String kw = txtSearchEvents != null ? txtSearchEvents.getText().trim().toLowerCase() : "";
        modelEvents.setRowCount(0);

        List<Event> events = EventManager.getInstance().getAllEvents();
        for (Event e : events) {
            if (kw.isEmpty() || e.getTitle().toLowerCase().contains(kw) || e.getVenue().toLowerCase().contains(kw) || e.getId().toLowerCase().contains(kw)) {
                modelEvents.addRow(new Object[]{
                        e.getId(), e.getTitle(), e.getCategory(), e.getDate(),
                        e.getVenue(), e.getCapacity(), e.getRegisteredCount(), e.getSeatsRemaining()
                });
            }
        }
    }

    private void refreshRegistrationsTable() {
        String kw = txtSearchReg != null ? txtSearchReg.getText().trim().toLowerCase() : "";
        String selectedFilter = (String) (comboFilterEvent != null ? comboFilterEvent.getSelectedItem() : "All Events");

        modelRegistrations.setRowCount(0);
        List<Registration> list = EventManager.getInstance().getAllRegistrations();

        for (Registration r : list) {
            boolean matchesEvent = (selectedFilter == null || selectedFilter.equals("All Events") || r.getEventTitle().equalsIgnoreCase(selectedFilter));
            boolean matchesKw = kw.isEmpty() ||
                    r.getStudentName().toLowerCase().contains(kw) ||
                    r.getStudentId().toLowerCase().contains(kw) ||
                    r.getRegistrationId().toLowerCase().contains(kw) ||
                    r.getDepartment().toLowerCase().contains(kw);

            if (matchesEvent && matchesKw) {
                modelRegistrations.addRow(new Object[]{
                        r.getRegistrationId(), r.getStudentName(), r.getStudentId(),
                        r.getDepartment(), r.getYear(), r.getEventTitle(),
                        r.getStudentEmail() + " | " + r.getStudentPhone(), r.getStatus()
                });
            }
        }
    }

    public void refreshAllData() {
        EventManager em = EventManager.getInstance();

        cardTotalEvents.setValue(String.valueOf(em.getTotalEventsCount()));
        cardTotalRegistrations.setValue(String.valueOf(em.getTotalRegistrationsCount()));
        cardAvailableSeats.setValue(String.valueOf(em.getAvailableSeatsCount()));

        Map<String, Integer> catMap = em.getRegistrationsByCategory();
        String topCat = "None";
        int max = -1;
        for (Map.Entry<String, Integer> entry : catMap.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                topCat = entry.getKey() + " (" + max + ")";
            }
        }
        cardTopCategory.setValue(topCat);

        // Update combo filter
        if (comboFilterEvent != null) {
            String current = (String) comboFilterEvent.getSelectedItem();
            comboFilterEvent.removeAllItems();
            comboFilterEvent.addItem("All Events");
            for (Event e : em.getAllEvents()) {
                comboFilterEvent.addItem(e.getTitle());
            }
            if (current != null) comboFilterEvent.setSelectedItem(current);
        }

        refreshEventsTable();
        refreshRegistrationsTable();
        if (analyticsPanel != null) {
            analyticsPanel.repaint();
        }
    }

    // --- Add / Edit Event Dialog ---
    private void showAddEventDialog(Event existingEvent) {
        boolean isEdit = (existingEvent != null);
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), isEdit ? "Edit Event" : "Create New Event", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        UIComponents.ModernCard content = new UIComponents.ModernCard(24);
        content.setLayout(new BorderLayout(0, 16));
        content.setPreferredSize(new Dimension(540, 560));
        content.setBackground(Color.WHITE);

        // Title
        JLabel lblHeading = new JLabel(isEdit ? "ÃƒÂ¢Ã…â€œÃ‚ÂÃƒÂ¯Ã‚Â¸Ã‚Â Edit Event Details" : "ÃƒÂ¢Ã…â€œÃ‚Â¨ Create New College Event");
        lblHeading.setFont(UIComponents.fontTitle());
        lblHeading.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JPanel formBody = new JPanel(new GridLayout(7, 2, 12, 10));
        formBody.setOpaque(false);

        UIComponents.ModernTextField txtTitle = new UIComponents.ModernTextField(isEdit ? existingEvent.getTitle() : "", "e.g. CodeStorm 2026");
        String[] cats = {"Technical", "Cultural", "Sports", "Workshop", "Academic"};
        JComboBox<String> cmbCat = new JComboBox<>(cats);
        if (isEdit) cmbCat.setSelectedItem(existingEvent.getCategory());

        UIComponents.ModernTextField txtDate = new UIComponents.ModernTextField(isEdit ? existingEvent.getDate() : "", "e.g. Dec 22, 2026");
        UIComponents.ModernTextField txtTime = new UIComponents.ModernTextField(isEdit ? existingEvent.getTime() : "", "e.g. 10:00 AM - 04:00 PM");
        UIComponents.ModernTextField txtVenue = new UIComponents.ModernTextField(isEdit ? existingEvent.getVenue() : "", "e.g. Main Auditorium");
        UIComponents.ModernTextField txtCapacity = new UIComponents.ModernTextField(isEdit ? String.valueOf(existingEvent.getCapacity()) : "100", "Capacity number");
        UIComponents.ModernTextField txtCoord = new UIComponents.ModernTextField(isEdit ? existingEvent.getCoordinatorName() : "", "Faculty Coordinator Name");
        UIComponents.ModernTextField txtPhone = new UIComponents.ModernTextField(isEdit ? existingEvent.getCoordinatorContact() : "", "Coordinator Phone");
        UIComponents.ModernTextField txtDesc = new UIComponents.ModernTextField(isEdit ? existingEvent.getDescription() : "", "Brief Description");
        JCheckBox chkFeatured = new JCheckBox("Highlight as Featured Fest", isEdit && existingEvent.isFeatured());
        chkFeatured.setOpaque(false);
        chkFeatured.setFont(UIComponents.fontBodyBold());
        chkFeatured.setForeground(UIComponents.COLOR_VIOLET);

        formBody.add(createLabel("Event Title *"));
        formBody.add(txtTitle);
        formBody.add(createLabel("Category *"));
        formBody.add(cmbCat);
        formBody.add(createLabel("Date (e.g. Dec 25, 2026) *"));
        formBody.add(txtDate);
        formBody.add(createLabel("Time Range *"));
        formBody.add(txtTime);
        formBody.add(createLabel("Venue / Hall *"));
        formBody.add(txtVenue);
        formBody.add(createLabel("Seat Capacity *"));
        formBody.add(txtCapacity);
        formBody.add(createLabel("Coordinator Name & Contact *"));
        JPanel coordRow = new JPanel(new GridLayout(1, 2, 4, 0));
        coordRow.setOpaque(false);
        coordRow.add(txtCoord);
        coordRow.add(txtPhone);
        formBody.add(coordRow);

        JPanel bottomRow = new JPanel(new BorderLayout());
        bottomRow.setOpaque(false);

        JPanel descRow = new JPanel(new BorderLayout(0, 4));
        descRow.setOpaque(false);
        descRow.add(createLabel("Event Description *"), BorderLayout.NORTH);
        descRow.add(txtDesc, BorderLayout.CENTER);
        descRow.add(chkFeatured, BorderLayout.SOUTH);

        // Buttons
        JPanel btnActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnActions.setOpaque(false);

        UIComponents.OutlineButton btnCancel = new UIComponents.OutlineButton("Cancel", UIComponents.COLOR_TEXT_MUTED);
        btnCancel.addActionListener(e -> dialog.dispose());

        UIComponents.GradientButton btnSave = new UIComponents.GradientButton(isEdit ? "Update Event" : "Save Event", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnSave.addActionListener(e -> {
            String title = txtTitle.getText().trim();
            String cat = (String) cmbCat.getSelectedItem();
            String date = txtDate.getText().trim();
            String time = txtTime.getText().trim();
            String venue = txtVenue.getText().trim();
            String capStr = txtCapacity.getText().trim();
            String coord = txtCoord.getText().trim();
            String phone = txtPhone.getText().trim();
            String desc = txtDesc.getText().trim();
            boolean featured = chkFeatured.isSelected();

            if (title.isEmpty() || date.isEmpty() || venue.isEmpty() || desc.isEmpty()) {
                UIComponents.ModernDialog.showError(dialog, "Validation Error", "Please fill in all mandatory fields.");
                return;
            }

            int cap;
            try {
                cap = Integer.parseInt(capStr);
                if (cap <= 0) throw new Exception();
            } catch (Exception ex) {
                UIComponents.ModernDialog.showError(dialog, "Validation Error", "Capacity must be a positive integer.");
                return;
            }

            if (isEdit) {
                existingEvent.setTitle(title);
                existingEvent.setCategory(cat);
                existingEvent.setDate(date);
                existingEvent.setTime(time);
                existingEvent.setVenue(venue);
                existingEvent.setCapacity(cap);
                existingEvent.setCoordinatorName(coord);
                existingEvent.setCoordinatorContact(phone);
                existingEvent.setDescription(desc);
                existingEvent.setFeatured(featured);
                EventManager.getInstance().updateEvent(existingEvent);
                UIComponents.ModernDialog.showSuccess(this, "Success", "Event updated successfully!");
            } else {
                String id = "EVT-" + (100 + EventManager.getInstance().getAllEvents().size() + 1);
                Event newEvent = new Event(id, title, cat, date, time, venue, desc, cap, 0, coord, phone, featured);
                EventManager.getInstance().addEvent(newEvent);
                UIComponents.ModernDialog.showSuccess(this, "Success", "Event created successfully!");
            }

            dialog.dispose();
            refreshAllData();
        });

        btnActions.add(btnCancel);
        btnActions.add(btnSave);

        JPanel centerContainer = new JPanel(new BorderLayout(0, 12));
        centerContainer.setOpaque(false);
        centerContainer.add(formBody, BorderLayout.NORTH);
        centerContainer.add(descRow, BorderLayout.CENTER);

        content.add(lblHeading, BorderLayout.NORTH);
        content.add(centerContainer, BorderLayout.CENTER);
        content.add(btnActions, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIComponents.fontSmallBold());
        l.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        return l;
    }

    // --- Export Summary Report Modal ---
    private void showExportSummaryModal() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Participant Report Preview", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        UIComponents.ModernCard content = new UIComponents.ModernCard(24);
        content.setLayout(new BorderLayout(0, 14));
        content.setPreferredSize(new Dimension(600, 480));
        content.setBackground(Color.WHITE);

        JLabel lbl = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Å¾ College Event Participation Summary");
        lbl.setFont(UIComponents.fontTitle());
        lbl.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        StringBuilder sb = new StringBuilder();
        sb.append("========================================================================\n");
        sb.append("                            AMC COLLEGE\n");
        sb.append("                   CAMPUS EVENT MANAGEMENT SYSTEM\n");
        sb.append("                    OFFICIAL REGISTRATION REPORT\n");
        sb.append("========================================================================\n\n");
        sb.append("Total Events Active: ").append(EventManager.getInstance().getTotalEventsCount()).append("\n");
        sb.append("Total Confirmed Registrations: ").append(EventManager.getInstance().getTotalRegistrationsCount()).append("\n");
        sb.append("Open Capacity Remaining: ").append(EventManager.getInstance().getAvailableSeatsCount()).append("\n\n");
        sb.append(String.format("%-14s | %-16s | %-12s | %-16s | %-12s\n", "PASS ID", "STUDENT", "ID", "EVENT", "STATUS"));
        sb.append("------------------------------------------------------------------------\n");

        for (Registration r : EventManager.getInstance().getAllRegistrations()) {
            sb.append(String.format("%-14s | %-16s | %-12s | %-16s | %-12s\n",
                    r.getRegistrationId(),
                    r.getStudentName().length() > 16 ? r.getStudentName().substring(0, 13) + "..." : r.getStudentName(),
                    r.getStudentId(),
                    r.getEventTitle().length() > 16 ? r.getEventTitle().substring(0, 13) + "..." : r.getEventTitle(),
                    r.getStatus()));
        }
        sb.append("========================================================================\n");
        sb.append("Report generated for college records and attendance verification.\n");

        JTextArea txtReport = new JTextArea(sb.toString());
        txtReport.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtReport.setEditable(false);
        txtReport.setBackground(new Color(0xF8, 0xF9, 0xFD));
        txtReport.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(txtReport);
        scroll.setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);

        UIComponents.OutlineButton btnClose = new UIComponents.OutlineButton("Close", UIComponents.COLOR_TEXT_MUTED);
        btnClose.addActionListener(e -> dialog.dispose());

        UIComponents.GradientButton btnCopy = new UIComponents.GradientButton("Copy to Clipboard", UIComponents.COLOR_VIOLET, UIComponents.COLOR_TURQUOISE);
        btnCopy.addActionListener(e -> {
            java.awt.datatransfer.StringSelection selection = new java.awt.datatransfer.StringSelection(txtReport.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, selection);
            UIComponents.ModernDialog.showSuccess(dialog, "Copied", "Report copied to system clipboard!");
        });

        footer.add(btnClose);
        footer.add(btnCopy);

        content.add(lbl, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    @Override
    public void onDataChanged() {
        refreshAllData();
    }

    // === Custom Analytics Chart Panel (Pure Graphics2D) ===
    private static class AnalyticsChartPanel extends JPanel {
        public AnalyticsChartPanel() {
            setBackground(Color.WHITE);
            setBorder(new EmptyBorder(18, 20, 18, 20));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            UIComponents.applyQualityHints(g2);

            int w = getWidth();
            int h = getHeight();

            EventManager em = EventManager.getInstance();
            Map<String, Integer> catCounts = em.getRegistrationsByCategory();
            Map<String, Integer> deptCounts = em.getRegistrationsByDepartment();

            // Split into Left: Category Bar Chart, Right: Department Distribution
            int splitX = w / 2;

            // --- Left: Bar Chart (Registrations by Category) ---
            g2.setColor(UIComponents.COLOR_TEXT_PRIMARY);
            g2.setFont(UIComponents.fontSubtitle());
            g2.drawString("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã…Â  Registrations by Event Category", 20, 28);

            int chartX = 30;
            int chartY = 60;
            int chartW = splitX - 60;
            int chartH = h - 100;

            // Find maximum count for scale
            int maxVal = 1;
            for (int v : catCounts.values()) {
                if (v > maxVal) maxVal = v;
            }

            int numBars = catCounts.size();
            if (numBars > 0) {
                int barWidth = Math.max(26, (chartW - (numBars * 16)) / numBars);
                int curX = chartX + 20;

                for (Map.Entry<String, Integer> entry : catCounts.entrySet()) {
                    String cat = entry.getKey();
                    int val = entry.getValue();
                    Color color = UIComponents.getCategoryColor(cat);

                    int barHeight = (int) (((double) val / maxVal) * (chartH - 60));
                    int barY = chartY + chartH - 40 - barHeight;

                    // Bar shadow & gradient
                    GradientPaint gp = new GradientPaint(curX, barY, color, curX + barWidth, barY + barHeight, color.darker());
                    g2.setPaint(gp);
                    g2.fillRoundRect(curX, barY, barWidth, Math.max(4, barHeight), 8, 8);

                    // Value label on top of bar
                    g2.setColor(UIComponents.COLOR_TEXT_PRIMARY);
                    g2.setFont(UIComponents.fontSmallBold());
                    g2.drawString(String.valueOf(val), curX + (barWidth / 4), barY - 6);

                    // Category text below bar
                    g2.setColor(UIComponents.COLOR_TEXT_SECONDARY);
                    g2.setFont(UIComponents.fontSmall());
                    String label = cat.length() > 6 ? cat.substring(0, 5) + "." : cat;
                    g2.drawString(label, curX, chartY + chartH - 22);

                    curX += barWidth + 18;
                }
            }

            // --- Divider Line ---
            g2.setColor(UIComponents.COLOR_BORDER);
            g2.drawLine(splitX, 20, splitX, h - 20);

            // --- Right: Department Breakdown Bars ---
            g2.setColor(UIComponents.COLOR_TEXT_PRIMARY);
            g2.setFont(UIComponents.fontSubtitle());
            g2.drawString("ÃƒÂ°Ã…Â¸Ã‚ÂÃ¢â‚¬ÂºÃƒÂ¯Ã‚Â¸Ã‚Â Participation by Department", splitX + 20, 28);

            int deptY = 70;
            int rightW = w - splitX - 50;

            int deptMax = 1;
            for (int v : deptCounts.values()) {
                if (v > deptMax) deptMax = v;
            }

            for (Map.Entry<String, Integer> entry : deptCounts.entrySet()) {
                String dept = entry.getKey();
                int count = entry.getValue();

                // Dept Name and count
                g2.setColor(UIComponents.COLOR_TEXT_PRIMARY);
                g2.setFont(UIComponents.fontBodyBold());
                g2.drawString(dept, splitX + 24, deptY);

                g2.setFont(UIComponents.fontSmallBold());
                g2.setColor(UIComponents.COLOR_VIOLET);
                g2.drawString(count + " registered", splitX + rightW - 50, deptY);

                // Progress Bar Background
                g2.setColor(UIComponents.COLOR_SURFACE_ALT);
                g2.fillRoundRect(splitX + 24, deptY + 6, rightW - 20, 12, 6, 6);

                // Filled portion
                int fillW = (int) (((double) count / deptMax) * (rightW - 20));
                GradientPaint gp = new GradientPaint(splitX + 24, 0, UIComponents.COLOR_VIOLET,
                        splitX + 24 + fillW, 0, UIComponents.COLOR_PINK);
                g2.setPaint(gp);
                g2.fillRoundRect(splitX + 24, deptY + 6, Math.max(8, fillW), 12, 6, 6);

                deptY += 46;
                if (deptY > h - 40) break;
            }

            g2.dispose();
        }
    }
}

// === Merged from Event.java ===
/**
 * Event model representing a college event.
 */
class Event {
    private String id;
    private String title;
    private String category; // Technical, Cultural, Sports, Workshop, Academic
    private String date;     // e.g. "Nov 28, 2026"
    private String time;     // e.g. "10:00 AM - 04:00 PM"
    private String venue;    // e.g. "Main Auditorium"
    private String description;
    private int capacity;
    private int registeredCount;
    private String coordinatorName;
    private String coordinatorContact;
    private boolean isFeatured;

    public Event(String id, String title, String category, String date, String time,
                 String venue, String description, int capacity, int registeredCount,
                 String coordinatorName, String coordinatorContact, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.description = description;
        this.capacity = capacity;
        this.registeredCount = registeredCount;
        this.coordinatorName = coordinatorName;
        this.coordinatorContact = coordinatorContact;
        this.isFeatured = isFeatured;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getRegisteredCount() { return registeredCount; }
    public void setRegisteredCount(int registeredCount) { this.registeredCount = registeredCount; }

    public String getCoordinatorName() { return coordinatorName; }
    public void setCoordinatorName(String coordinatorName) { this.coordinatorName = coordinatorName; }

    public String getCoordinatorContact() { return coordinatorContact; }
    public void setCoordinatorContact(String coordinatorContact) { this.coordinatorContact = coordinatorContact; }

    public boolean isFeatured() { return isFeatured; }
    public void setFeatured(boolean featured) { isFeatured = featured; }

    public int getSeatsRemaining() {
        return Math.max(0, capacity - registeredCount);
    }

    public boolean isFull() {
        return registeredCount >= capacity;
    }

    public boolean incrementRegistration() {
        if (!isFull()) {
            registeredCount++;
            return true;
        }
        return false;
    }

    public void decrementRegistration() {
        if (registeredCount > 0) {
            registeredCount--;
        }
    }

    @Override
    public String toString() {
        return title + " (" + category + ") - " + date;
    }
}

// === Merged from EventManager.java ===
/**
 * In-memory manager acting as the central controller and temporary database.
 * Uses Java ArrayLists and objects as requested.
 */
class EventManager {
    private static EventManager instance;

    private List<Event> events;
    private List<Registration> registrations;
    private List<Student> students;
    private List<Feedback> feedbacks;

    private Student currentStudent;
    private boolean isAdminLoggedIn;

    public interface DataChangeListener {
        void onDataChanged();
    }

    private final List<DataChangeListener> listeners = new ArrayList<>();

    private EventManager() {
        events = new ArrayList<>();
        registrations = new ArrayList<>();
        students = new ArrayList<>();
        feedbacks = new ArrayList<>();
        currentStudent = null;
        isAdminLoggedIn = false;

        seedInitialData();
    }

    public static synchronized EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void addListener(DataChangeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(DataChangeListener listener) {
        listeners.remove(listener);
    }

    public void notifyDataChanged() {
        for (DataChangeListener listener : new ArrayList<>(listeners)) {
            try {
                listener.onDataChanged();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void seedInitialData() {
        // Seed Students
        Student alex = new Student("1", "STU-2024-001", "student", "student123",
                "Alex Parker", "Computer Science", "3rd Year",
                "alex.parker@college.edu", "9876543210");
        Student sarah = new Student("2", "STU-2024-042", "sarah", "student123",
                "Sarah Connor", "Information Technology", "2nd Year",
                "sarah.c@college.edu", "9876543211");
        Student ryan = new Student("3", "STU-2024-108", "ryan", "student123",
                "Ryan Howard", "Electronics Engineering", "4th Year",
                "ryan.h@college.edu", "9876543212");

        students.add(alex);
        students.add(sarah);
        students.add(ryan);

        // Seed Events
        Event e1 = new Event("EVT-101", "TechNova Hackathon 2026", "Technical",
                "Dec 05, 2026", "09:00 AM - 09:00 AM (24 Hrs)", "Advanced Computing Lab 4",
                "24-hour sprint to build AI-driven college utility products. Huge cash prizes, industry mentors, and internship opportunities.",
                120, 68, "Dr. Robert Vance", "+91 9811223344", true);

        Event e2 = new Event("EVT-102", "Rhythm & Beats Fest", "Cultural",
                "Dec 12, 2026", "05:00 PM - 10:30 PM", "Grand Open Air Amphitheatre",
                "Annual inter-college musical extravaganza featuring battle of the bands, western & classical dance showdowns, and celebrity DJ night.",
                350, 290, "Prof. Amanda Clarke", "+91 9822334455", true);

        Event e3 = new Event("EVT-103", "Inter-College Basketball Clash", "Sports",
                "Dec 15, 2026", "08:00 AM - 06:00 PM", "Sports Complex Court A",
                "Electrifying knockout basketball championship. Witness 16 top college teams battle it out for the prestigious Chancellor's Trophy.",
                150, 85, "Coach David Miller", "+91 9833445566", false);

        Event e4 = new Event("EVT-104", "Full-Stack Cloud & DevOps Bootcamp", "Workshop",
                "Dec 18, 2026", "10:00 AM - 03:00 PM", "Seminar Hall 2 & Cloud Lab",
                "Hands-on workshop covering Docker containers, CI/CD pipelines with GitHub Actions, and scalable cloud deployments on Kubernetes.",
                80, 52, "Er. Neha Sharma", "+91 9844556677", true);

        Event e5 = new Event("EVT-105", "National Parliamentary Debate", "Academic",
                "Dec 20, 2026", "11:00 AM - 04:30 PM", "Law & Humanities Hall",
                "High-caliber parliamentary debate on global tech ethics, geopolitical economy, and youth leadership. Trophies & certificates for all finalists.",
                60, 41, "Dr. Eleanor Wright", "+91 9855667788", false);

        Event e6 = new Event("EVT-106", "RoboWars: Steel Gladiators", "Technical",
                "Jan 08, 2027", "10:00 AM - 05:00 PM", "Mechanical Engineering Arena",
                "Custom-built combat robots clash in a high-voltage armored arena. Categories: 15kg featherweight and 30kg middleweight.",
                200, 145, "Prof. Vikram Malhotra", "+91 9866778899", false);

        Event e7 = new Event("EVT-107", "KalaKriti Art & Design Expo", "Cultural",
                "Jan 14, 2027", "09:30 AM - 06:00 PM", "Central Exhibition Gallery",
                "Celebration of fine arts, digital illustration, photography, and sculpture with live canvas painting contests and art auctions.",
                100, 60, "Mrs. Priya Kapoor", "+91 9877889900", false);

        Event e8 = new Event("EVT-108", "Generative AI & Agentic Systems", "Workshop",
                "Jan 22, 2027", "02:00 PM - 06:00 PM", "Smart Classroom 101",
                "Explore state-of-the-art LLMs, multi-agent frameworks, tool use, and modern agentic architectures with practical code demos.",
                75, 48, "Dr. Aaron Brooks", "+91 9888990011", true);

        Event e9 = new Event("EVT-109", "Inter-College Cricket Trophy 2027", "Sports",
                "Jan 28, 2027", "08:30 AM - 05:00 PM", "AMC Main Cricket Grounds",
                "Knockout T20 cricket tournament featuring premier colleges with trophies, medals, and live digital scoreboards.",
                250, 180, "Coach Rajeev Reddy", "+91 9899001122", true);

        Event e10 = new Event("EVT-110", "Battle of the Bands: Rock & Raga", "Cultural",
                "Feb 04, 2027", "06:00 PM - 10:30 PM", "Open Air Amphitheatre",
                "Electrifying musical showdown featuring rock bands, acoustic duos, fusion ensembles, and celebrity guest judges.",
                400, 310, "Prof. Anita Roy", "+91 9811335577", false);

        Event e11 = new Event("EVT-111", "CyberSecurity & Ethical Hacking CTF", "Technical",
                "Feb 10, 2027", "10:00 AM - 04:00 PM", "Cyber Defense Center & Lab 202",
                "Jeopardy-style Capture The Flag challenge on web exploit analysis, reverse engineering, cryptography, and network forensics.",
                90, 64, "Dr. Sanjay Verma", "+91 9822446688", false);

        Event e12 = new Event("EVT-112", "LensCraft: Short Film & Photo Gala", "Cultural",
                "Feb 18, 2027", "11:00 AM - 05:00 PM", "Auditorium Hall B",
                "Showcase of student short films, documentary screenings, live portrait photography, and digital poster design competitions.",
                120, 75, "Mrs. Ritu Sen", "+91 9833557799", false);

        events.add(e1);
        events.add(e2);
        events.add(e3);
        events.add(e4);
        events.add(e5);
        events.add(e6);
        events.add(e7);
        events.add(e8);
        events.add(e9);
        events.add(e10);
        events.add(e11);
        events.add(e12);

        // Seed Registrations for Alex (student)
        Registration r1 = new Registration("REG-2026-1049", alex.getStudentId(), alex.getFullName(),
                alex.getEmail(), alex.getPhone(), alex.getDepartment(), alex.getYear(),
                e1.getId(), e1.getTitle(), e1.getDate(), e1.getVenue(), "Nov 15, 2026 14:22", "Confirmed");

        Registration r2 = new Registration("REG-2026-1050", alex.getStudentId(), alex.getFullName(),
                alex.getEmail(), alex.getPhone(), alex.getDepartment(), alex.getYear(),
                e2.getId(), e2.getTitle(), e2.getDate(), e2.getVenue(), "Nov 16, 2026 11:05", "Confirmed");

        Registration r3 = new Registration("REG-2026-1051", alex.getStudentId(), alex.getFullName(),
                alex.getEmail(), alex.getPhone(), alex.getDepartment(), alex.getYear(),
                e4.getId(), e4.getTitle(), e4.getDate(), e4.getVenue(), "Nov 18, 2026 16:40", "Confirmed");

        // Seed Registration for Sarah
        Registration r4 = new Registration("REG-2026-1052", sarah.getStudentId(), sarah.getFullName(),
                sarah.getEmail(), sarah.getPhone(), sarah.getDepartment(), sarah.getYear(),
                e1.getId(), e1.getTitle(), e1.getDate(), e1.getVenue(), "Nov 17, 2026 09:15", "Confirmed");

        registrations.add(r1);
        registrations.add(r2);
        registrations.add(r3);
        registrations.add(r4);

        // ============================================================
        // Bulk Indian Student Registrations ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Â 60+ students (2nd & 3rd Year)
        // ============================================================
        String[][] indianStudents = {
            // {regId, studentId, fullName, email, phone, dept, year, eventId, eventTitle, eventDate, eventVenue, regDate}
            // --- TechNova Hackathon (e1) ---
            {"REG-2026-1053","STU-2025-011","Aarav Sharma","aarav.sharma@amc.college.edu","9810001001","Computer Science","2nd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 10, 2026 09:15"},
            {"REG-2026-1054","STU-2024-012","Arjun Mehta","arjun.mehta@amc.college.edu","9810001002","Computer Science","3rd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 10, 2026 09:30"},
            {"REG-2026-1055","STU-2025-013","Diya Nair","diya.nair@amc.college.edu","9810001003","Information Technology","2nd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 10, 2026 10:00"},
            {"REG-2026-1056","STU-2024-014","Rohan Verma","rohan.verma@amc.college.edu","9810001004","Computer Science","3rd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 11, 2026 11:20"},
            {"REG-2026-1057","STU-2025-015","Priya Iyer","priya.iyer@amc.college.edu","9810001005","Information Technology","2nd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 11, 2026 11:45"},
            {"REG-2026-1058","STU-2024-016","Kabir Singh","kabir.singh@amc.college.edu","9810001006","Electronics Engineering","3rd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 12, 2026 14:00"},
            // --- Rhythm & Beats Fest (e2) ---
            {"REG-2026-1059","STU-2025-021","Ananya Krishnan","ananya.krishnan@amc.college.edu","9810001007","Business Administration","2nd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 12, 2026 14:30"},
            {"REG-2026-1060","STU-2024-022","Vikram Patel","vikram.patel@amc.college.edu","9810001008","Design & Arts","3rd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 12, 2026 15:00"},
            {"REG-2026-1061","STU-2025-023","Meera Joshi","meera.joshi@amc.college.edu","9810001009","Cultural Studies","2nd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 13, 2026 09:00"},
            {"REG-2026-1062","STU-2024-024","Ishaan Gupta","ishaan.gupta@amc.college.edu","9810001010","Business Administration","3rd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 13, 2026 09:30"},
            {"REG-2026-1063","STU-2025-025","Tanvi Reddy","tanvi.reddy@amc.college.edu","9810001011","Design & Arts","2nd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 13, 2026 10:00"},
            // --- Basketball Clash (e3) ---
            {"REG-2026-1064","STU-2024-031","Siddharth Rao","siddharth.rao@amc.college.edu","9810001012","Mechanical Engineering","3rd Year",e3.getId(),e3.getTitle(),e3.getDate(),e3.getVenue(),"Nov 13, 2026 10:30"},
            {"REG-2026-1065","STU-2025-032","Aditya Kumar","aditya.kumar@amc.college.edu","9810001013","Civil Engineering","2nd Year",e3.getId(),e3.getTitle(),e3.getDate(),e3.getVenue(),"Nov 14, 2026 08:00"},
            {"REG-2026-1066","STU-2024-033","Nisha Pillai","nisha.pillai@amc.college.edu","9810001014","Business Administration","3rd Year",e3.getId(),e3.getTitle(),e3.getDate(),e3.getVenue(),"Nov 14, 2026 08:30"},
            {"REG-2026-1067","STU-2025-034","Rahul Das","rahul.das@amc.college.edu","9810001015","Mechanical Engineering","2nd Year",e3.getId(),e3.getTitle(),e3.getDate(),e3.getVenue(),"Nov 14, 2026 09:00"},
            // --- Full-Stack Cloud Bootcamp (e4) ---
            {"REG-2026-1068","STU-2024-041","Pooja Saxena","pooja.saxena@amc.college.edu","9810001016","Computer Science","3rd Year",e4.getId(),e4.getTitle(),e4.getDate(),e4.getVenue(),"Nov 14, 2026 09:30"},
            {"REG-2026-1069","STU-2025-042","Nikhil Bhatt","nikhil.bhatt@amc.college.edu","9810001017","Information Technology","2nd Year",e4.getId(),e4.getTitle(),e4.getDate(),e4.getVenue(),"Nov 14, 2026 10:00"},
            {"REG-2026-1070","STU-2024-043","Riya Kapoor","riya.kapoor@amc.college.edu","9810001018","Computer Science","3rd Year",e4.getId(),e4.getTitle(),e4.getDate(),e4.getVenue(),"Nov 15, 2026 11:00"},
            {"REG-2026-1071","STU-2025-044","Harsh Malhotra","harsh.malhotra@amc.college.edu","9810001019","Electronics Engineering","2nd Year",e4.getId(),e4.getTitle(),e4.getDate(),e4.getVenue(),"Nov 15, 2026 11:30"},
            // --- National Debate (e5) ---
            {"REG-2026-1072","STU-2024-051","Sana Sheikh","sana.sheikh@amc.college.edu","9810001020","Business Administration","3rd Year",e5.getId(),e5.getTitle(),e5.getDate(),e5.getVenue(),"Nov 15, 2026 12:00"},
            {"REG-2026-1073","STU-2025-052","Yash Pandey","yash.pandey@amc.college.edu","9810001021","Information Technology","2nd Year",e5.getId(),e5.getTitle(),e5.getDate(),e5.getVenue(),"Nov 15, 2026 12:30"},
            {"REG-2026-1074","STU-2024-053","Anjali Menon","anjali.menon@amc.college.edu","9810001022","Civil Engineering","3rd Year",e5.getId(),e5.getTitle(),e5.getDate(),e5.getVenue(),"Nov 15, 2026 13:00"},
            // --- RoboWars (e6) ---
            {"REG-2026-1075","STU-2025-061","Kartik Tiwari","kartik.tiwari@amc.college.edu","9810001023","Mechanical Engineering","2nd Year",e6.getId(),e6.getTitle(),e6.getDate(),e6.getVenue(),"Nov 16, 2026 09:00"},
            {"REG-2026-1076","STU-2024-062","Aishwarya Singh","aishwarya.singh@amc.college.edu","9810001024","Electronics Engineering","3rd Year",e6.getId(),e6.getTitle(),e6.getDate(),e6.getVenue(),"Nov 16, 2026 09:30"},
            {"REG-2026-1077","STU-2025-063","Dev Choudhary","dev.choudhary@amc.college.edu","9810001025","Mechanical Engineering","2nd Year",e6.getId(),e6.getTitle(),e6.getDate(),e6.getVenue(),"Nov 16, 2026 10:00"},
            {"REG-2026-1078","STU-2024-064","Shreya Nambiar","shreya.nambiar@amc.college.edu","9810001026","Electronics Engineering","3rd Year",e6.getId(),e6.getTitle(),e6.getDate(),e6.getVenue(),"Nov 16, 2026 10:30"},
            // --- KalaKriti Art Expo (e7) ---
            {"REG-2026-1079","STU-2025-071","Palak Trivedi","palak.trivedi@amc.college.edu","9810001027","Design & Arts","2nd Year",e7.getId(),e7.getTitle(),e7.getDate(),e7.getVenue(),"Nov 16, 2026 11:00"},
            {"REG-2026-1080","STU-2024-072","Ayaan Khan","ayaan.khan@amc.college.edu","9810001028","Design & Arts","3rd Year",e7.getId(),e7.getTitle(),e7.getDate(),e7.getVenue(),"Nov 16, 2026 11:30"},
            {"REG-2026-1081","STU-2025-073","Swati Ghosh","swati.ghosh@amc.college.edu","9810001029","Business Administration","2nd Year",e7.getId(),e7.getTitle(),e7.getDate(),e7.getVenue(),"Nov 17, 2026 08:00"},
            {"REG-2026-1082","STU-2024-074","Ritesh Chandra","ritesh.chandra@amc.college.edu","9810001030","Civil Engineering","3rd Year",e7.getId(),e7.getTitle(),e7.getDate(),e7.getVenue(),"Nov 17, 2026 08:30"},
            // --- Generative AI Workshop (e8) ---
            {"REG-2026-1083","STU-2025-081","Trisha Mukherjee","trisha.mukherjee@amc.college.edu","9810001031","Computer Science","2nd Year",e8.getId(),e8.getTitle(),e8.getDate(),e8.getVenue(),"Nov 17, 2026 09:00"},
            {"REG-2026-1084","STU-2024-082","Kunal Bose","kunal.bose@amc.college.edu","9810001032","Information Technology","3rd Year",e8.getId(),e8.getTitle(),e8.getDate(),e8.getVenue(),"Nov 17, 2026 09:30"},
            {"REG-2026-1085","STU-2025-083","Lavanya Suresh","lavanya.suresh@amc.college.edu","9810001033","Computer Science","2nd Year",e8.getId(),e8.getTitle(),e8.getDate(),e8.getVenue(),"Nov 17, 2026 10:00"},
            {"REG-2026-1086","STU-2024-084","Nitin Agarwal","nitin.agarwal@amc.college.edu","9810001034","Electronics Engineering","3rd Year",e8.getId(),e8.getTitle(),e8.getDate(),e8.getVenue(),"Nov 17, 2026 10:30"},
            // --- Cricket Trophy (e9) ---
            {"REG-2026-1087","STU-2025-091","Mohit Desai","mohit.desai@amc.college.edu","9810001035","Mechanical Engineering","2nd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 17, 2026 11:00"},
            {"REG-2026-1088","STU-2024-092","Varun Jain","varun.jain@amc.college.edu","9810001036","Civil Engineering","3rd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 17, 2026 11:30"},
            {"REG-2026-1089","STU-2025-093","Pooja Nair","pooja.nair@amc.college.edu","9810001037","Business Administration","2nd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 18, 2026 08:00"},
            {"REG-2026-1090","STU-2024-094","Amit Rathore","amit.rathore@amc.college.edu","9810001038","Mechanical Engineering","3rd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 18, 2026 08:30"},
            {"REG-2026-1091","STU-2025-095","Sneha Pillai","sneha.pillai@amc.college.edu","9810001039","Electronics Engineering","2nd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 18, 2026 09:00"},
            // --- Battle of Bands (e10) ---
            {"REG-2026-1092","STU-2024-101","Gaurav Thakur","gaurav.thakur@amc.college.edu","9810001040","Design & Arts","3rd Year",e10.getId(),e10.getTitle(),e10.getDate(),e10.getVenue(),"Nov 18, 2026 09:30"},
            {"REG-2026-1093","STU-2025-102","Priyanka Soni","priyanka.soni@amc.college.edu","9810001041","Cultural Studies","2nd Year",e10.getId(),e10.getTitle(),e10.getDate(),e10.getVenue(),"Nov 18, 2026 10:00"},
            {"REG-2026-1094","STU-2024-103","Deepak Mishra","deepak.mishra@amc.college.edu","9810001042","Business Administration","3rd Year",e10.getId(),e10.getTitle(),e10.getDate(),e10.getVenue(),"Nov 18, 2026 10:30"},
            {"REG-2026-1095","STU-2025-104","Kritika Sharma","kritika.sharma@amc.college.edu","9810001043","Design & Arts","2nd Year",e10.getId(),e10.getTitle(),e10.getDate(),e10.getVenue(),"Nov 18, 2026 11:00"},
            {"REG-2026-1096","STU-2024-105","Manish Yadav","manish.yadav@amc.college.edu","9810001044","Mechanical Engineering","3rd Year",e10.getId(),e10.getTitle(),e10.getDate(),e10.getVenue(),"Nov 18, 2026 11:30"},
            // --- CyberSecurity CTF (e11) ---
            {"REG-2026-1097","STU-2025-111","Neeraj Chauhan","neeraj.chauhan@amc.college.edu","9810001045","Computer Science","2nd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 08:00"},
            {"REG-2026-1098","STU-2024-112","Deepika Hegde","deepika.hegde@amc.college.edu","9810001046","Information Technology","3rd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 08:30"},
            {"REG-2026-1099","STU-2025-113","Sachin Rawat","sachin.rawat@amc.college.edu","9810001047","Electronics Engineering","2nd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 09:00"},
            {"REG-2026-1100","STU-2024-114","Bharti Sharma","bharti.sharma@amc.college.edu","9810001048","Computer Science","3rd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 09:30"},
            {"REG-2026-1101","STU-2025-115","Tushar Garg","tushar.garg@amc.college.edu","9810001049","Information Technology","2nd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 10:00"},
            // --- LensCraft Photo Gala (e12) ---
            {"REG-2026-1102","STU-2024-121","Preethi Ramesh","preethi.ramesh@amc.college.edu","9810001050","Design & Arts","3rd Year",e12.getId(),e12.getTitle(),e12.getDate(),e12.getVenue(),"Nov 19, 2026 10:30"},
            {"REG-2026-1103","STU-2025-122","Vishal Bhardwaj","vishal.bhardwaj@amc.college.edu","9810001051","Design & Arts","2nd Year",e12.getId(),e12.getTitle(),e12.getDate(),e12.getVenue(),"Nov 19, 2026 11:00"},
            {"REG-2026-1104","STU-2024-123","Rekha Verma","rekha.verma@amc.college.edu","9810001052","Business Administration","3rd Year",e12.getId(),e12.getTitle(),e12.getDate(),e12.getVenue(),"Nov 19, 2026 11:30"},
            {"REG-2026-1105","STU-2025-124","Suresh Babu","suresh.babu@amc.college.edu","9810001053","Civil Engineering","2nd Year",e12.getId(),e12.getTitle(),e12.getDate(),e12.getVenue(),"Nov 19, 2026 12:00"},
            // --- Extra spread across events ---
            {"REG-2026-1106","STU-2024-131","Charu Sinha","charu.sinha@amc.college.edu","9810001054","Computer Science","3rd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 19, 2026 12:30"},
            {"REG-2026-1107","STU-2025-132","Ramesh Kulkarni","ramesh.kulkarni@amc.college.edu","9810001055","Mechanical Engineering","2nd Year",e9.getId(),e9.getTitle(),e9.getDate(),e9.getVenue(),"Nov 19, 2026 13:00"},
            {"REG-2026-1108","STU-2024-133","Vandana Tripathi","vandana.tripathi@amc.college.edu","9810001056","Information Technology","3rd Year",e4.getId(),e4.getTitle(),e4.getDate(),e4.getVenue(),"Nov 19, 2026 13:30"},
            {"REG-2026-1109","STU-2025-134","Himanshu Joshi","himanshu.joshi@amc.college.edu","9810001057","Electronics Engineering","2nd Year",e6.getId(),e6.getTitle(),e6.getDate(),e6.getVenue(),"Nov 19, 2026 14:00"},
            {"REG-2026-1110","STU-2024-135","Farida Qureshi","farida.qureshi@amc.college.edu","9810001058","Business Administration","3rd Year",e2.getId(),e2.getTitle(),e2.getDate(),e2.getVenue(),"Nov 19, 2026 14:30"},
            {"REG-2026-1111","STU-2025-136","Sudha Krishnamurthy","sudha.krishnamurthy@amc.college.edu","9810001059","Civil Engineering","2nd Year",e5.getId(),e5.getTitle(),e5.getDate(),e5.getVenue(),"Nov 19, 2026 15:00"},
            {"REG-2026-1112","STU-2024-137","Pawan Dubey","pawan.dubey@amc.college.edu","9810001060","Mechanical Engineering","3rd Year",e3.getId(),e3.getTitle(),e3.getDate(),e3.getVenue(),"Nov 19, 2026 15:30"},
            {"REG-2026-1113","STU-2025-138","Nandini Iyer","nandini.iyer@amc.college.edu","9810001061","Design & Arts","2nd Year",e7.getId(),e7.getTitle(),e7.getDate(),e7.getVenue(),"Nov 19, 2026 16:00"},
            {"REG-2026-1114","STU-2024-139","Ajay Bhosale","ajay.bhosale@amc.college.edu","9810001062","Computer Science","3rd Year",e11.getId(),e11.getTitle(),e11.getDate(),e11.getVenue(),"Nov 19, 2026 16:30"},
            {"REG-2026-1115","STU-2025-140","Geeta Pandey","geeta.pandey@amc.college.edu","9810001063","Information Technology","2nd Year",e8.getId(),e8.getTitle(),e8.getDate(),e8.getVenue(),"Nov 19, 2026 17:00"},
            {"REG-2026-1116","STU-2024-141","Rajan Pillai","rajan.pillai@amc.college.edu","9810001064","Electronics Engineering","3rd Year",e1.getId(),e1.getTitle(),e1.getDate(),e1.getVenue(),"Nov 20, 2026 08:00"},
        };

        for (String[] d : indianStudents) {
            registrations.add(new Registration(
                d[0],  // regId
                d[1],  // studentId
                d[2],  // fullName
                d[3],  // email
                d[4],  // phone
                d[5],  // department
                d[6],  // year
                d[7],  // eventId
                d[8],  // eventTitle
                d[9],  // eventDate
                d[10], // eventVenue
                d[11], // registeredDate
                "Confirmed"
            ));
        }

        // Seed Sample Feedbacks
        feedbacks.add(new Feedback("FB-01", "Alex Parker", "alex.parker@college.edu", "Suggestion", 5,
                "The event portal UI looks fantastic! It would be great to get calendar reminder integration in future updates."));
        feedbacks.add(new Feedback("FB-02", "Sarah Connor", "sarah.c@college.edu", "Event Request", 4,
                "Please consider adding a Game Development and Unreal Engine workshop during the spring semester."));
    }

    // --- Authentication ---

    public boolean loginStudent(String username, String password) {
        for (Student s : students) {
            if (s.getUsername().equalsIgnoreCase(username.trim()) && s.getPassword().equals(password.trim())) {
                this.currentStudent = s;
                this.isAdminLoggedIn = false;
                notifyDataChanged();
                return true;
            }
        }
        return false;
    }

    public boolean loginAdmin(String username, String password) {
        if ("admin".equalsIgnoreCase(username.trim()) && "admin123".equals(password.trim())) {
            this.isAdminLoggedIn = true;
            this.currentStudent = null;
            notifyDataChanged();
            return true;
        }
        return false;
    }

    public void logout() {
        this.currentStudent = null;
        this.isAdminLoggedIn = false;
        notifyDataChanged();
    }

    public Student getCurrentStudent() { return currentStudent; }
    public void setCurrentStudent(Student currentStudent) { this.currentStudent = currentStudent; }
    public boolean isAdminLoggedIn() { return isAdminLoggedIn; }

    // --- Event Management (CRUD) ---

    public List<Event> getAllEvents() {
        return Collections.unmodifiableList(events);
    }

    public Event getEventById(String id) {
        for (Event e : events) {
            if (e.getId().equalsIgnoreCase(id)) return e;
        }
        return null;
    }

    public boolean addEvent(Event event) {
        if (event == null) return false;
        // Check duplicate ID
        for (Event e : events) {
            if (e.getId().equalsIgnoreCase(event.getId())) {
                return false;
            }
        }
        events.add(event);
        notifyDataChanged();
        return true;
    }

    public boolean updateEvent(Event updated) {
        if (updated == null) return false;
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equalsIgnoreCase(updated.getId())) {
                events.set(i, updated);
                // Also update matching registrations' title/date/venue
                for (Registration reg : registrations) {
                    if (reg.getEventId().equalsIgnoreCase(updated.getId())) {
                        reg.setEventTitle(updated.getTitle());
                        reg.setEventDate(updated.getDate());
                        reg.setEventVenue(updated.getVenue());
                    }
                }
                notifyDataChanged();
                return true;
            }
        }
        return false;
    }

    public boolean deleteEvent(String eventId) {
        Event target = null;
        for (Event e : events) {
            if (e.getId().equalsIgnoreCase(eventId)) {
                target = e;
                break;
            }
        }
        if (target != null) {
            events.remove(target);
            // Cancel or remove associated registrations
            registrations.removeIf(r -> r.getEventId().equalsIgnoreCase(eventId));
            notifyDataChanged();
            return true;
        }
        return false;
    }

    public List<Event> searchEvents(String keyword, String category) {
        List<Event> results = new ArrayList<>();
        String kw = (keyword == null) ? "" : keyword.trim().toLowerCase();
        boolean filterCategory = (category != null && !category.equalsIgnoreCase("All") && !category.equalsIgnoreCase("All Events"));

        for (Event e : events) {
            boolean matchCategory = !filterCategory || e.getCategory().equalsIgnoreCase(category);
            boolean matchKeyword = kw.isEmpty() ||
                    e.getTitle().toLowerCase().contains(kw) ||
                    e.getVenue().toLowerCase().contains(kw) ||
                    e.getDescription().toLowerCase().contains(kw) ||
                    e.getCategory().toLowerCase().contains(kw) ||
                    e.getCoordinatorName().toLowerCase().contains(kw);

            if (matchCategory && matchKeyword) {
                results.add(e);
            }
        }
        return results;
    }

    public List<Event> getFeaturedEvents() {
        List<Event> featured = new ArrayList<>();
        for (Event e : events) {
            if (e.isFeatured()) {
                featured.add(e);
            }
        }
        return featured;
    }

    // --- Registrations ---

    public synchronized Registration registerStudent(String studentName, String studentId,
                                                    String department, String year,
                                                    String email, String phone,
                                                    String eventId) {
        Event event = getEventById(eventId);
        if (event == null) return null;

        // Check duplicate
        if (isStudentRegistered(studentId, eventId)) {
            return null; // Already registered
        }

        // Check capacity
        if (event.isFull()) {
            return null;
        }

        // Increment event count
        event.incrementRegistration();

        // Create registration ID
        String regId = "REG-2026-" + (1050 + registrations.size() + 1);
        Registration reg = new Registration(regId, studentId, studentName, email, phone,
                department, year, eventId, event.getTitle(), event.getDate(), event.getVenue());

        registrations.add(reg);
        notifyDataChanged();
        return reg;
    }

    public boolean isStudentRegistered(String studentId, String eventId) {
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(studentId) &&
                    r.getEventId().equalsIgnoreCase(eventId) &&
                    "Confirmed".equalsIgnoreCase(r.getStatus())) {
                return true;
            }
        }
        return false;
    }

    public List<Registration> getRegistrationsForStudent(String studentId) {
        List<Registration> list = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                list.add(r);
            }
        }
        return list;
    }

    public List<Registration> getAllRegistrations() {
        return Collections.unmodifiableList(registrations);
    }

    public boolean cancelRegistration(String registrationId) {
        for (Registration r : registrations) {
            if (r.getRegistrationId().equalsIgnoreCase(registrationId)) {
                if ("Confirmed".equalsIgnoreCase(r.getStatus())) {
                    r.setStatus("Cancelled");
                    Event event = getEventById(r.getEventId());
                    if (event != null) {
                        event.decrementRegistration();
                    }
                    notifyDataChanged();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean deleteRegistrationPermanently(String registrationId) {
        for (int i = 0; i < registrations.size(); i++) {
            Registration r = registrations.get(i);
            if (r.getRegistrationId().equalsIgnoreCase(registrationId)) {
                if ("Confirmed".equalsIgnoreCase(r.getStatus())) {
                    Event event = getEventById(r.getEventId());
                    if (event != null) {
                        event.decrementRegistration();
                    }
                }
                registrations.remove(i);
                notifyDataChanged();
                return true;
            }
        }
        return false;
    }

    // --- Feedbacks ---

    public void addFeedback(Feedback feedback) {
        if (feedback != null) {
            feedbacks.add(feedback);
            notifyDataChanged();
        }
    }

    public List<Feedback> getAllFeedbacks() {
        return Collections.unmodifiableList(feedbacks);
    }

    // --- Statistics ---

    public int getTotalEventsCount() {
        return events.size();
    }

    public int getTotalRegistrationsCount() {
        int count = 0;
        for (Registration r : registrations) {
            if ("Confirmed".equalsIgnoreCase(r.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public int getAvailableSeatsCount() {
        int seats = 0;
        for (Event e : events) {
            seats += e.getSeatsRemaining();
        }
        return seats;
    }

    public int getMyActiveRegistrationsCount(String studentId) {
        int count = 0;
        for (Registration r : registrations) {
            if (r.getStudentId().equalsIgnoreCase(studentId) && "Confirmed".equalsIgnoreCase(r.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public Map<String, Integer> getRegistrationsByCategory() {
        Map<String, Integer> map = new HashMap<>();
        for (Event e : events) {
            map.putIfAbsent(e.getCategory(), 0);
        }
        for (Registration r : registrations) {
            if ("Confirmed".equalsIgnoreCase(r.getStatus())) {
                Event e = getEventById(r.getEventId());
                if (e != null) {
                    map.put(e.getCategory(), map.getOrDefault(e.getCategory(), 0) + 1);
                }
            }
        }
        return map;
    }

    public Map<String, Integer> getRegistrationsByDepartment() {
        Map<String, Integer> map = new HashMap<>();
        for (Registration r : registrations) {
            if ("Confirmed".equalsIgnoreCase(r.getStatus())) {
                String dept = r.getDepartment();
                if (dept == null || dept.isEmpty()) dept = "General";
                map.put(dept, map.getOrDefault(dept, 0) + 1);
            }
        }
        return map;
    }
}

// === Merged from EventPage.java ===
/**
 * Screen C: Events Page
 * Browse, search, and filter all campus events across categories.
 * Features decorative visual banners on event cards, 'Register Now', and 'View Details' modal.
 */
class EventPage extends JPanel implements EventManager.DataChangeListener {
    private MainFrame mainFrame;

    private UIComponents.ModernTextField txtSearch;
    private JPanel categoryPillsContainer;
    private JPanel cardsGrid;
    private JLabel lblResultCount;

    private String activeCategory = "All";
    private final String[] categories = {"All", "Technical", "Cultural", "Sports", "Workshop", "Academic"};

    public EventPage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        EventManager.getInstance().addListener(this);

        buildUI();
        refreshEvents();
    }

    private void buildUI() {
        JPanel mainContainer = new JPanel(new BorderLayout(0, 16));
        mainContainer.setBackground(UIComponents.COLOR_BG);
        mainContainer.setBorder(new EmptyBorder(24, 30, 24, 30));

        // 1. Header & Controls
        JPanel topSection = new JPanel(new BorderLayout(0, 14));
        topSection.setOpaque(false);

        // Title row
        JPanel titleRow = new JPanel(new BorderLayout());
        titleRow.setOpaque(false);

        JLabel lblTitle = new JLabel("Explore Campus Events");
        lblTitle.setFont(UIComponents.fontHero());
        lblTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        lblResultCount = new JLabel("Showing all events");
        lblResultCount.setFont(UIComponents.fontBody());
        lblResultCount.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        titleRow.add(lblTitle, BorderLayout.WEST);
        titleRow.add(lblResultCount, BorderLayout.EAST);

        // Search & Filter Bar
        JPanel searchFilterBar = new JPanel(new BorderLayout(14, 0));
        searchFilterBar.setOpaque(false);

        txtSearch = new UIComponents.ModernTextField("Search events by title, venue, coordinator...");
        txtSearch.setPreferredSize(new Dimension(340, 42));

        // Live search listener
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                refreshEvents();
            }
        });

        // Category Pills
        categoryPillsContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        categoryPillsContainer.setOpaque(false);

        for (String cat : categories) {
            JButton pill = createCategoryPill(cat);
            categoryPillsContainer.add(pill);
        }

        searchFilterBar.add(categoryPillsContainer, BorderLayout.WEST);
        searchFilterBar.add(txtSearch, BorderLayout.EAST);

        topSection.add(titleRow, BorderLayout.NORTH);
        topSection.add(searchFilterBar, BorderLayout.SOUTH);

        // 2. Events Card Grid
        cardsGrid = new JPanel(new GridLayout(0, 3, 18, 18));
        cardsGrid.setBackground(UIComponents.COLOR_BG);
        cardsGrid.setBorder(new EmptyBorder(4, 0, 36, 0));

        UIComponents.ScrollablePanel gridWrapper = new UIComponents.ScrollablePanel(new BorderLayout());
        gridWrapper.setBackground(UIComponents.COLOR_BG);
        gridWrapper.add(cardsGrid, BorderLayout.NORTH);

        JScrollPane scrollPane = UIComponents.createModernScrollPane(gridWrapper);

        mainContainer.add(topSection, BorderLayout.NORTH);
        mainContainer.add(scrollPane, BorderLayout.CENTER);

        add(mainContainer, BorderLayout.CENTER);
    }

    private JButton createCategoryPill(String category) {
        JButton btn = new JButton(category.equals("All") ? "All Events" : category);
        btn.setFont(UIComponents.fontBodyBold());
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        updatePillStyle(btn, category.equalsIgnoreCase(activeCategory));

        btn.addActionListener(e -> {
            activeCategory = category;
            for (Component comp : categoryPillsContainer.getComponents()) {
                if (comp instanceof JButton) {
                    JButton b = (JButton) comp;
                    String text = b.getText().equals("All Events") ? "All" : b.getText();
                    updatePillStyle(b, text.equalsIgnoreCase(activeCategory));
                }
            }
            refreshEvents();
        });

        return btn;
    }

    private void updatePillStyle(JButton btn, boolean isSelected) {
        if (isSelected) {
            btn.setBackground(UIComponents.COLOR_VIOLET);
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(UIComponents.COLOR_TEXT_SECONDARY);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1, true),
                    BorderFactory.createEmptyBorder(7, 15, 7, 15)
            ));
        }
    }

    public void refreshEvents() {
        String keyword = txtSearch.getText().trim();
        List<Event> results = EventManager.getInstance().searchEvents(keyword, activeCategory);

        cardsGrid.removeAll();
        lblResultCount.setText("Showing " + results.size() + " event" + (results.size() == 1 ? "" : "s"));

        if (results.isEmpty()) {
            cardsGrid.setLayout(new BorderLayout());
            JPanel emptyPanel = new JPanel(new GridBagLayout());
            emptyPanel.setOpaque(false);
            emptyPanel.setPreferredSize(new Dimension(800, 260));

            JPanel inner = new JPanel(new GridLayout(2, 1, 0, 8));
            inner.setOpaque(false);

            JLabel lblEmpty = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬ÂÃ‚Â No events found matching your filter.");
            lblEmpty.setFont(UIComponents.fontSubtitle());
            lblEmpty.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

            UIComponents.OutlineButton btnClear = new UIComponents.OutlineButton("Reset Search & Filter", UIComponents.COLOR_VIOLET);
            btnClear.addActionListener(e -> {
                txtSearch.setText("");
                activeCategory = "All";
                refreshEvents();
            });

            inner.add(lblEmpty);
            inner.add(btnClear);
            emptyPanel.add(inner);
            cardsGrid.add(emptyPanel, BorderLayout.CENTER);
        } else {
            cardsGrid.setLayout(new GridLayout(0, 3, 18, 18));
            for (Event event : results) {
                cardsGrid.add(createEventCard(event));
            }
        }

        cardsGrid.revalidate();
        cardsGrid.repaint();
    }

    private JPanel createEventCard(Event event) {
        UIComponents.ModernCard card = new UIComponents.ModernCard(0);
        card.setLayout(new BorderLayout());

        Color themeColor = UIComponents.getCategoryColor(event.getCategory());

        // 1. Top Decorative Poster Banner
        JPanel posterBanner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);

                int w = getWidth();
                int h = getHeight();

                // Gradient header based on category
                GradientPaint gp = new GradientPaint(0, 0, themeColor, w, h, themeColor.darker());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, w, h + 10, 18, 18);

                // Subtle circular motif
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillOval(w - 70, -20, 90, 90);

                // Poster Vector Icon representing the event
                String iconType = "calendar";
                if ("Technical".equalsIgnoreCase(event.getCategory())) iconType = "code";
                else if ("Cultural".equalsIgnoreCase(event.getCategory())) iconType = "star";
                else if ("Sports".equalsIgnoreCase(event.getCategory())) iconType = "trophy";
                else if ("Workshop".equalsIgnoreCase(event.getCategory())) iconType = "ticket";
                else if ("Academic".equalsIgnoreCase(event.getCategory())) iconType = "college";

                UIComponents.VectorIcon.draw(g2, iconType, w - 46, 12, 28, new Color(255, 255, 255, 180));

                g2.dispose();
            }
        };
        posterBanner.setPreferredSize(new Dimension(280, 80));
        posterBanner.setLayout(new BorderLayout());
        posterBanner.setBorder(new EmptyBorder(12, 14, 12, 14));

        // Category Tag on banner
        JPanel tagRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tagRow.setOpaque(false);

        JLabel catLbl = new JLabel(event.getCategory().toUpperCase());
        catLbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        catLbl.setForeground(Color.WHITE);
        catLbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 180), 1, true),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        tagRow.add(catLbl);
        posterBanner.add(tagRow, BorderLayout.NORTH);

        // 2. Card Content Body
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel title = new JLabel(event.getTitle());
        title.setFont(UIComponents.fontSubtitle());
        title.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel date = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ " + event.getDate() + " (" + event.getTime() + ")");
        date.setFont(UIComponents.fontSmallBold());
        date.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JLabel venue = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â " + event.getVenue());
        venue.setFont(UIComponents.fontSmall());
        venue.setForeground(UIComponents.COLOR_TEXT_MUTED);

        JLabel desc = new JLabel("<html><body style='width: 220px; line-height: 1.3;'>" +
                (event.getDescription().length() > 95 ? event.getDescription().substring(0, 92) + "..." : event.getDescription()) +
                "</body></html>");
        desc.setFont(UIComponents.fontSmall());
        desc.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        // Seats remaining progress bar
        JPanel seatPanel = new JPanel(new BorderLayout(0, 4));
        seatPanel.setOpaque(false);

        JPanel seatTextRow = new JPanel(new BorderLayout());
        seatTextRow.setOpaque(false);

        JLabel lblSeats = new JLabel(event.getSeatsRemaining() + " seats left");
        lblSeats.setFont(UIComponents.fontSmallBold());
        lblSeats.setForeground(event.isFull() ? UIComponents.COLOR_DANGER : themeColor);

        JLabel lblCap = new JLabel("Capacity: " + event.getCapacity());
        lblCap.setFont(UIComponents.fontSmall());
        lblCap.setForeground(UIComponents.COLOR_TEXT_MUTED);

        seatTextRow.add(lblSeats, BorderLayout.WEST);
        seatTextRow.add(lblCap, BorderLayout.EAST);

        JProgressBar pBar = new JProgressBar(0, event.getCapacity());
        pBar.setValue(event.getRegisteredCount());
        pBar.setForeground(event.isFull() ? UIComponents.COLOR_DANGER : themeColor);
        pBar.setBackground(UIComponents.COLOR_SURFACE_ALT);
        pBar.setPreferredSize(new Dimension(200, 6));
        pBar.setBorder(null);

        seatPanel.add(seatTextRow, BorderLayout.NORTH);
        seatPanel.add(pBar, BorderLayout.SOUTH);

        body.add(title);
        body.add(Box.createVerticalStrut(6));
        body.add(date);
        body.add(Box.createVerticalStrut(4));
        body.add(venue);
        body.add(Box.createVerticalStrut(8));
        body.add(desc);
        body.add(Box.createVerticalStrut(12));
        body.add(seatPanel);

        // 3. Card Action Buttons
        JPanel actionRow = new JPanel(new GridLayout(1, 2, 8, 0));
        actionRow.setOpaque(false);
        actionRow.setBorder(new EmptyBorder(0, 16, 14, 16));

        UIComponents.OutlineButton btnDetails = new UIComponents.OutlineButton("Details", UIComponents.COLOR_TEXT_SECONDARY);
        btnDetails.addActionListener(e -> showEventDetailsModal(event));

        UIComponents.GradientButton btnRegister = new UIComponents.GradientButton(
                event.isFull() ? "Full" : "Register",
                event.isFull() ? UIComponents.COLOR_TEXT_MUTED : themeColor,
                event.isFull() ? UIComponents.COLOR_TEXT_MUTED : themeColor.darker()
        );
        btnRegister.setEnabled(!event.isFull());
        btnRegister.addActionListener(e -> mainFrame.openRegistrationForEvent(event.getId()));

        actionRow.add(btnDetails);
        actionRow.add(btnRegister);

        card.add(posterBanner, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);
        card.add(actionRow, BorderLayout.SOUTH);

        return card;
    }

    private void showEventDetailsModal(Event ev) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), ev.getTitle(), Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        UIComponents.ModernCard content = new UIComponents.ModernCard(24);
        content.setLayout(new BorderLayout(0, 18));
        content.setPreferredSize(new Dimension(540, 480));
        content.setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel tagTitle = new JPanel(new GridLayout(2, 1, 0, 4));
        tagTitle.setOpaque(false);

        UIComponents.CategoryBadge badge = new UIComponents.CategoryBadge(ev.getCategory());
        JLabel title = new JLabel(ev.getTitle());
        title.setFont(UIComponents.fontHero());
        title.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JPanel badgeWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        badgeWrapper.setOpaque(false);
        badgeWrapper.add(badge);

        tagTitle.add(badgeWrapper);
        tagTitle.add(title);

        header.add(tagTitle, BorderLayout.CENTER);

        // Body Info Grid
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        body.add(createDetailItem("Date & Time", "ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ " + ev.getDate() + " | " + ev.getTime()));
        body.add(Box.createVerticalStrut(8));
        body.add(createDetailItem("Venue", "ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â " + ev.getVenue()));
        body.add(Box.createVerticalStrut(8));
        body.add(createDetailItem("Faculty Coordinator", "ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ‚Â¤ " + ev.getCoordinatorName() + " (Contact: " + ev.getCoordinatorContact() + ")"));
        body.add(Box.createVerticalStrut(8));
        body.add(createDetailItem("Seat Availability", "ÃƒÂ°Ã…Â¸Ã…Â½Ã…Â¸ÃƒÂ¯Ã‚Â¸Ã‚Â " + ev.getSeatsRemaining() + " seats available out of " + ev.getCapacity()));
        body.add(Box.createVerticalStrut(14));

        JLabel lblAbout = new JLabel("Event Description & Overview:");
        lblAbout.setFont(UIComponents.fontBodyBold());
        lblAbout.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblDesc = new JLabel("<html><body style='width: 480px; line-height: 1.4; color: #554F66;'>" +
                ev.getDescription() + "<br><br>" +
                "<b>Rules & Instructions:</b><br>" +
                "ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ All participants must bring valid college identity cards.<br>" +
                "ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Reporting time is 15 minutes before scheduled start.<br>" +
                "ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Participation certificates provided to all attendees." +
                "</body></html>");
        lblDesc.setFont(UIComponents.fontBody());

        body.add(lblAbout);
        body.add(Box.createVerticalStrut(6));
        body.add(lblDesc);

        // Bottom Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);

        UIComponents.OutlineButton btnClose = new UIComponents.OutlineButton("Close", UIComponents.COLOR_TEXT_MUTED);
        btnClose.addActionListener(e -> dialog.dispose());

        UIComponents.GradientButton btnReg = new UIComponents.GradientButton("Register for this Event", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnReg.setEnabled(!ev.isFull());
        btnReg.addActionListener(e -> {
            dialog.dispose();
            mainFrame.openRegistrationForEvent(ev.getId());
        });

        footer.add(btnClose);
        footer.add(btnReg);

        content.add(header, BorderLayout.NORTH);
        content.add(body, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createDetailItem(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(UIComponents.fontSmallBold());
        l.setForeground(UIComponents.COLOR_TEXT_MUTED);

        JLabel v = new JLabel(value);
        v.setFont(UIComponents.fontBodyBold());
        v.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        p.add(l);
        p.add(v);
        return p;
    }

    @Override
    public void onDataChanged() {
        refreshEvents();
    }
}

// === Merged from Feedback.java ===
/**
 * Feedback model for Contact / About Us page.
 */
class Feedback {
    private String id;
    private String name;
    private String email;
    private String category; // Suggestion, Event Request, Bug Report, General
    private int rating;      // 1-5 stars
    private String message;
    private String timestamp;

    public Feedback(String id, String name, String email, String category, int rating, String message) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.category = category;
        this.rating = rating;
        this.message = message;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
        this.timestamp = LocalDateTime.now().format(dtf);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCategory() { return category; }
    public int getRating() { return rating; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }
}

// === Merged from LoginPage.java ===
/**
 * Screen A: Welcome / Login Screen
 * Features split hero visual, student/admin switcher, credentials quick-fill chips,
 * and robust input validation.
 */
class LoginPage extends JPanel {
    private MainFrame mainFrame;

    private boolean isStudentMode = true; // true = Student, false = Admin
    private JButton btnTabStudent;
    private JButton btnTabAdmin;

    private UIComponents.ModernTextField txtUsername;
    private UIComponents.ModernPasswordField txtPassword;
    private JLabel lblError;

    public LoginPage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        buildUI();
    }

    private void buildUI() {
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Main Central Card (split layout: Left Hero, Right Form)
        JPanel mainCard = new JPanel(new GridLayout(1, 2, 0, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                int w = getWidth();
                int h = getHeight();

                // Outer shadow
                g2.setColor(new Color(36, 16, 68, 18));
                g2.fillRoundRect(3, 5, w - 6, h - 6, 24, 24);

                g2.dispose();
            }
        };
        mainCard.setOpaque(false);
        mainCard.setPreferredSize(new Dimension(880, 560));
        mainCard.setMaximumSize(new Dimension(880, 560));

        // --- Left Hero Panel ---
        JPanel leftHero = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);

                int w = getWidth();
                int h = getHeight();

                // Gradient background
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.COLOR_DEEP_PURPLE,
                        w, h, UIComponents.COLOR_VIOLET);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, w + 20, h, 24, 24);

                // Decorative background circles
                g2.setColor(new Color(240, 91, 170, 30)); // Pink glow
                g2.fillOval(-40, -40, 180, 180);

                g2.setColor(new Color(32, 185, 200, 25)); // Turquoise glow
                g2.fillOval(w - 120, h - 140, 200, 200);

                // Sparkle accents
                UIComponents.VectorIcon.draw(g2, "star", w - 60, 40, 18, UIComponents.COLOR_GOLD);
                UIComponents.VectorIcon.draw(g2, "star", 40, h - 70, 14, UIComponents.COLOR_TURQUOISE);

                g2.dispose();
            }
        };
        leftHero.setOpaque(false);
        leftHero.setLayout(new BoxLayout(leftHero, BoxLayout.Y_AXIS));
        leftHero.setBorder(new EmptyBorder(40, 40, 40, 40));

        UIComponents.CollegeCrest crest = new UIComponents.CollegeCrest(76);
        crest.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHeroTitle = new JLabel("AMC COLLEGE");
        lblHeroTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblHeroTitle.setForeground(Color.WHITE);
        lblHeroTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHeroSub = new JLabel("Campus Event Management Portal");
        lblHeroSub.setFont(UIComponents.fontSmallBold());
        lblHeroSub.setForeground(UIComponents.COLOR_GOLD);
        lblHeroSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSlogan = new JLabel("<html><center style='color: #E2DAF5; font-size: 13px; line-height: 1.4;'>"
                + "Discover, Register, and Celebrate Campus Life.<br>"
                + "Technical ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Cultural ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Sports ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Workshops</center></html>");
        lblSlogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Feature pills container
        JPanel pillsPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        pillsPanel.setOpaque(false);
        pillsPanel.setMaximumSize(new Dimension(300, 120));

        pillsPanel.add(createFeatureItem("Instant Seat Reservation & Digital Pass", "ticket"));
        pillsPanel.add(createFeatureItem("Real-time Campus Event Updates", "calendar"));
        pillsPanel.add(createFeatureItem("Integrated Student & Admin Control", "trophy"));

        leftHero.add(Box.createVerticalGlue());
        leftHero.add(crest);
        leftHero.add(Box.createVerticalStrut(14));
        leftHero.add(lblHeroTitle);
        leftHero.add(lblHeroSub);
        leftHero.add(Box.createVerticalStrut(20));
        leftHero.add(lblSlogan);
        leftHero.add(Box.createVerticalStrut(26));
        leftHero.add(pillsPanel);
        leftHero.add(Box.createVerticalGlue());

        // --- Right Login Panel ---
        JPanel rightForm = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                int w = getWidth();
                int h = getHeight();
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(-20, 0, w + 20, h, 24, 24);
                g2.dispose();
            }
        };
        rightForm.setOpaque(false);
        rightForm.setLayout(new BoxLayout(rightForm, BoxLayout.Y_AXIS));
        rightForm.setBorder(new EmptyBorder(40, 44, 36, 44));

        JLabel lblWelcome = new JLabel("Welcome Back!");
        lblWelcome.setFont(UIComponents.fontHero());
        lblWelcome.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblPrompt = new JLabel("Sign in to access your event portal");
        lblPrompt.setFont(UIComponents.fontBody());
        lblPrompt.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        // Role Switcher Segmented Buttons
        JPanel roleSwitcher = new JPanel(new GridLayout(1, 2, 8, 0));
        roleSwitcher.setOpaque(false);
        roleSwitcher.setMaximumSize(new Dimension(380, 40));

        btnTabStudent = new JButton("Student Portal");
        btnTabAdmin = new JButton("Admin Portal");

        setupTabButton(btnTabStudent, true);
        setupTabButton(btnTabAdmin, false);

        btnTabStudent.addActionListener(e -> setMode(true));
        btnTabAdmin.addActionListener(e -> setMode(false));

        roleSwitcher.add(btnTabStudent);
        roleSwitcher.add(btnTabAdmin);

        // Input Fields
        txtUsername = new UIComponents.ModernTextField("Enter your username");
        txtUsername.setMaximumSize(new Dimension(380, 42));

        txtPassword = new UIComponents.ModernPasswordField("Enter your password");
        txtPassword.setMaximumSize(new Dimension(380, 42));

        JLabel lblUserTitle = new JLabel("Username / Student ID");
        lblUserTitle.setFont(UIComponents.fontBodyBold());
        lblUserTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblPassTitle = new JLabel("Password");
        lblPassTitle.setFont(UIComponents.fontBodyBold());
        lblPassTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        // Error message label
        lblError = new JLabel(" ");
        lblError.setFont(UIComponents.fontSmallBold());
        lblError.setForeground(UIComponents.COLOR_DANGER);

        // Action Buttons Row
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setMaximumSize(new Dimension(380, 42));

        UIComponents.OutlineButton btnClear = new UIComponents.OutlineButton("Clear Fields", UIComponents.COLOR_TEXT_MUTED);
        btnClear.addActionListener(e -> resetFields());

        UIComponents.GradientButton btnLogin = new UIComponents.GradientButton("Sign In", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnLogin.addActionListener(e -> handleLogin());

        // Enable pressing Enter to login
        KeyAdapter enterListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        };
        txtUsername.addKeyListener(enterListener);
        txtPassword.addKeyListener(enterListener);

        btnRow.add(btnClear);
        btnRow.add(btnLogin);

        // Demo Credentials Chips Banner (Click to Autofill!)
        JPanel demoBox = new JPanel(new BorderLayout(0, 6));
        demoBox.setOpaque(false);
        demoBox.setMaximumSize(new Dimension(380, 70));

        JLabel lblDemo = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬â„¢Ã‚Â¡ Quick Demo Autofill (Click below):");
        lblDemo.setFont(UIComponents.fontSmallBold());
        lblDemo.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JPanel chipRow = new JPanel(new GridLayout(1, 2, 8, 0));
        chipRow.setOpaque(false);

        JButton chipStudent = createChipButton("Student: student / student123", () -> {
            setMode(true);
            txtUsername.setText("student");
            txtPassword.setText("student123");
            lblError.setText(" ");
        });

        JButton chipAdmin = createChipButton("Admin: admin / admin123", () -> {
            setMode(false);
            txtUsername.setText("admin");
            txtPassword.setText("admin123");
            lblError.setText(" ");
        });

        chipRow.add(chipStudent);
        chipRow.add(chipAdmin);
        demoBox.add(lblDemo, BorderLayout.NORTH);
        demoBox.add(chipRow, BorderLayout.CENTER);

        // Assemble Right Form
        rightForm.add(lblWelcome);
        rightForm.add(Box.createVerticalStrut(4));
        rightForm.add(lblPrompt);
        rightForm.add(Box.createVerticalStrut(18));
        rightForm.add(roleSwitcher);
        rightForm.add(Box.createVerticalStrut(16));
        rightForm.add(lblUserTitle);
        rightForm.add(Box.createVerticalStrut(6));
        rightForm.add(txtUsername);
        rightForm.add(Box.createVerticalStrut(12));
        rightForm.add(lblPassTitle);
        rightForm.add(Box.createVerticalStrut(6));
        rightForm.add(txtPassword);
        rightForm.add(Box.createVerticalStrut(6));
        rightForm.add(lblError);
        rightForm.add(Box.createVerticalStrut(12));
        rightForm.add(btnRow);
        rightForm.add(Box.createVerticalStrut(18));
        rightForm.add(demoBox);

        mainCard.add(leftHero);
        mainCard.add(rightForm);

        centerWrapper.add(mainCard);
        JScrollPane scrollPane = UIComponents.createModernScrollPane(centerWrapper);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createFeatureItem(String text, String icon) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        p.setOpaque(false);
        JPanel ic = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillOval(0, 0, 26, 26);
                UIComponents.VectorIcon.draw(g2, icon, 6, 6, 14, Color.WHITE);
                g2.dispose();
            }
        };
        ic.setPreferredSize(new Dimension(26, 26));
        ic.setOpaque(false);

        JLabel lbl = new JLabel(text);
        lbl.setFont(UIComponents.fontSmall());
        lbl.setForeground(new Color(0xEE, 0xE7, 0xFA));

        p.add(ic);
        p.add(lbl);
        return p;
    }

    private void setupTabButton(JButton btn, boolean active) {
        btn.setFont(UIComponents.fontBodyBold());
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        applyTabStyle(btn, active);
    }

    private void applyTabStyle(JButton btn, boolean active) {
        if (active) {
            btn.setBackground(UIComponents.COLOR_VIOLET);
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        } else {
            btn.setBackground(UIComponents.COLOR_SURFACE_ALT);
            btn.setForeground(UIComponents.COLOR_TEXT_SECONDARY);
            btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        }
    }

    private void setMode(boolean studentMode) {
        this.isStudentMode = studentMode;
        applyTabStyle(btnTabStudent, studentMode);
        applyTabStyle(btnTabAdmin, !studentMode);
        lblError.setText(" ");
    }

    private JButton createChipButton(String text, Runnable onClick) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        btn.setForeground(UIComponents.COLOR_VIOLET);
        btn.setBackground(new Color(0x71, 0x38, 0xC8, 18));
        btn.setBorder(BorderFactory.createLineBorder(new Color(0x71, 0x38, 0xC8, 80), 1, true));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> onClick.run());
        return btn;
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty()) {
            lblError.setText("ÃƒÂ¢Ã…Â¡Ã‚Â ÃƒÂ¯Ã‚Â¸Ã‚Â Please enter your username.");
            txtUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            lblError.setText("ÃƒÂ¢Ã…Â¡Ã‚Â ÃƒÂ¯Ã‚Â¸Ã‚Â Please enter your password.");
            txtPassword.requestFocus();
            return;
        }

        EventManager em = EventManager.getInstance();

        if (isStudentMode) {
            // Smart credential auto-detection if user typed admin credentials
            if ("admin".equalsIgnoreCase(username) && "admin123".equals(password)) {
                setMode(false);
                em.loginAdmin(username, password);
                lblError.setText(" ");
                mainFrame.showScreen(MainFrame.SCREEN_ADMIN_DASH);
                return;
            }

            boolean success = em.loginStudent(username, password);
            if (success) {
                lblError.setText(" ");
                mainFrame.showScreen(MainFrame.SCREEN_STUDENT_DASH);
            } else {
                lblError.setText("ÃƒÂ¢Ã‚ÂÃ…â€™ Invalid student username or password (try: student / student123).");
            }
        } else {
            // Smart credential auto-detection if user typed student credentials
            if (em.loginStudent(username, password)) {
                setMode(true);
                lblError.setText(" ");
                mainFrame.showScreen(MainFrame.SCREEN_STUDENT_DASH);
                return;
            }

            boolean success = em.loginAdmin(username, password);
            if (success) {
                lblError.setText(" ");
                mainFrame.showScreen(MainFrame.SCREEN_ADMIN_DASH);
            } else {
                lblError.setText("ÃƒÂ¢Ã‚ÂÃ…â€™ Invalid admin credentials (try: admin / admin123).");
            }
        }
    }

    public void resetFields() {
        txtUsername.setText("");
        txtPassword.setText("");
        lblError.setText(" ");
    }
}

// === Merged from MainFrame.java ===
/**
 * Main application window hosting the stylish sidebar and CardLayout content area.
 */
class MainFrame extends JFrame implements EventManager.DataChangeListener {
    public static final String SCREEN_LOGIN          = "LOGIN";
    public static final String SCREEN_STUDENT_DASH   = "STUDENT_DASH";
    public static final String SCREEN_EVENTS         = "EVENTS";
    public static final String SCREEN_REGISTRATION   = "REGISTRATION";
    public static final String SCREEN_MY_REG         = "MY_REG";
    public static final String SCREEN_ADMIN_DASH     = "ADMIN_DASH";
    public static final String SCREEN_ABOUT           = "ABOUT";

    private JPanel sidebarPanel;
    private JPanel contentContainer;
    private CardLayout cardLayout;

    // Screens
    private LoginPage loginPage;
    private StudentDashboard studentDashboard;
    private EventPage eventPage;
    private RegistrationPage registrationPage;
    private MyRegistrations myRegistrations;
    private AdminDashboard adminDashboard;
    private AboutPage aboutPage;

    // Sidebar navigation buttons
    private SidebarNavButton btnNavStudentDash;
    private SidebarNavButton btnNavEvents;
    private SidebarNavButton btnNavRegistration;
    private SidebarNavButton btnNavMyReg;
    private SidebarNavButton btnNavAdminDash;
    private SidebarNavButton btnNavAbout;

    private JLabel lblUserRoleBadge;
    private JLabel lblUserName;
    private JLabel lblUserDept;
    private JPanel userProfileCard;

    private String currentScreen = SCREEN_LOGIN;

    public MainFrame() {
        setTitle("AMC College - Event Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 780);
        setMinimumSize(new Dimension(1020, 680));
        setLocationRelativeTo(null);

        // App Icon
        try {
            // Draw a custom icon image
            java.awt.image.BufferedImage iconImg = new java.awt.image.BufferedImage(32, 32, java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = iconImg.createGraphics();
            UIComponents.applyQualityHints(g2);
            g2.setColor(UIComponents.COLOR_DEEP_PURPLE);
            g2.fillOval(0, 0, 32, 32);
            UIComponents.VectorIcon.draw(g2, "college", 4, 4, 24, UIComponents.COLOR_GOLD);
            g2.dispose();
            setIconImage(iconImg);
        } catch (Exception ignored) {}

        // Central listener for data changes
        EventManager.getInstance().addListener(this);

        initUI();
        showScreen(SCREEN_LOGIN);
    }

    private void initUI() {
        cardLayout = new CardLayout();
        contentContainer = new JPanel(cardLayout);
        contentContainer.setBackground(UIComponents.COLOR_BG);

        // Initialize screens
        loginPage = new LoginPage(this);
        studentDashboard = new StudentDashboard(this);
        eventPage = new EventPage(this);
        registrationPage = new RegistrationPage(this);
        myRegistrations = new MyRegistrations(this);
        adminDashboard = new AdminDashboard(this);
        aboutPage = new AboutPage(this);

        // Add to card layout
        contentContainer.add(loginPage, SCREEN_LOGIN);
        contentContainer.add(studentDashboard, SCREEN_STUDENT_DASH);
        contentContainer.add(eventPage, SCREEN_EVENTS);
        contentContainer.add(registrationPage, SCREEN_REGISTRATION);
        contentContainer.add(myRegistrations, SCREEN_MY_REG);
        contentContainer.add(adminDashboard, SCREEN_ADMIN_DASH);
        contentContainer.add(aboutPage, SCREEN_ABOUT);

        // Create Sidebar
        buildSidebar();

        // Main layout
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(contentContainer, BorderLayout.CENTER);
    }

    private void buildSidebar() {
        sidebarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                // Deep Purple gradient
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.COLOR_DEEP_PURPLE,
                        0, getHeight(), new Color(0x19, 0x0A, 0x30));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Subtle gold divider on right border
                g2.setColor(new Color(255, 255, 255, 15));
                g2.drawLine(getWidth() - 1, 0, getWidth() - 1, getHeight());
                g2.dispose();
            }
        };
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setLayout(new BorderLayout(0, 16));
        sidebarPanel.setBorder(new EmptyBorder(24, 16, 20, 16));

        // Top: Logo and College Branding
        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandPanel.setOpaque(false);

        UIComponents.CollegeCrest crest = new UIComponents.CollegeCrest(44);
        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);

        JLabel lblTitle = new JLabel("CAMPUS EVENTS");
        lblTitle.setFont(UIComponents.fontSubtitle());
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("AMC College Portal");
        lblSub.setFont(UIComponents.fontSmall());
        lblSub.setForeground(UIComponents.COLOR_GOLD);

        titleBox.add(lblTitle);
        titleBox.add(lblSub);

        brandPanel.add(crest);
        brandPanel.add(titleBox);

        // User profile strip
        userProfileCard = new JPanel(new BorderLayout(10, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(new Color(255, 255, 255, 20));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        userProfileCard.setOpaque(false);
        userProfileCard.setBorder(new EmptyBorder(10, 12, 10, 12));

        JPanel userAvatar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                g2.setColor(UIComponents.COLOR_VIOLET);
                g2.fillOval(0, 0, 36, 36);
                UIComponents.VectorIcon.draw(g2, "user", 8, 8, 20, Color.WHITE);
                g2.dispose();
            }
        };
        userAvatar.setPreferredSize(new Dimension(36, 36));
        userAvatar.setOpaque(false);

        JPanel userDetails = new JPanel(new GridLayout(2, 1, 0, 2));
        userDetails.setOpaque(false);

        lblUserName = new JLabel("Student User");
        lblUserName.setFont(UIComponents.fontBodyBold());
        lblUserName.setForeground(Color.WHITE);

        JPanel roleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        roleRow.setOpaque(false);
        lblUserRoleBadge = new JLabel("STUDENT");
        lblUserRoleBadge.setFont(UIComponents.fontSmallBold());
        lblUserRoleBadge.setForeground(UIComponents.COLOR_TURQUOISE);

        lblUserDept = new JLabel(" ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ CS Dept");
        lblUserDept.setFont(UIComponents.fontSmall());
        lblUserDept.setForeground(UIComponents.COLOR_TEXT_MUTED);

        roleRow.add(lblUserRoleBadge);
        roleRow.add(lblUserDept);

        userDetails.add(lblUserName);
        userDetails.add(roleRow);

        userProfileCard.add(userAvatar, BorderLayout.WEST);
        userProfileCard.add(userDetails, BorderLayout.CENTER);

        JPanel topContainer = new JPanel(new BorderLayout(0, 14));
        topContainer.setOpaque(false);
        topContainer.add(brandPanel, BorderLayout.NORTH);
        topContainer.add(userProfileCard, BorderLayout.SOUTH);

        // Center: Navigation Menu Buttons
        JPanel navMenuPanel = new JPanel();
        navMenuPanel.setLayout(new BoxLayout(navMenuPanel, BoxLayout.Y_AXIS));
        navMenuPanel.setOpaque(false);

        btnNavStudentDash = new SidebarNavButton("Dashboard", "trophy", () -> showScreen(SCREEN_STUDENT_DASH));
        btnNavAdminDash   = new SidebarNavButton("Admin Dashboard", "trophy", () -> showScreen(SCREEN_ADMIN_DASH));
        btnNavEvents      = new SidebarNavButton("Explore Events", "calendar", () -> showScreen(SCREEN_EVENTS));
        btnNavRegistration = new SidebarNavButton("Register for Event", "ticket", () -> showScreen(SCREEN_REGISTRATION));
        btnNavMyReg       = new SidebarNavButton("My Registrations", "check", () -> showScreen(SCREEN_MY_REG));
        btnNavAbout       = new SidebarNavButton("About & Support", "info", () -> showScreen(SCREEN_ABOUT));

        navMenuPanel.add(btnNavStudentDash);
        navMenuPanel.add(btnNavAdminDash);
        navMenuPanel.add(Box.createVerticalStrut(6));
        navMenuPanel.add(btnNavEvents);
        navMenuPanel.add(Box.createVerticalStrut(6));
        navMenuPanel.add(btnNavRegistration);
        navMenuPanel.add(Box.createVerticalStrut(6));
        navMenuPanel.add(btnNavMyReg);
        navMenuPanel.add(Box.createVerticalStrut(6));
        navMenuPanel.add(btnNavAbout);

        // Bottom: Logout Button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        UIComponents.OutlineButton btnLogout = new UIComponents.OutlineButton("Log Out", UIComponents.COLOR_PINK);
        btnLogout.addActionListener(e -> {
            boolean confirm = UIComponents.ModernDialog.showConfirm(this, "Sign Out", "Are you sure you want to end your current session?");
            if (confirm) {
                logout();
            }
        });
        bottomPanel.add(btnLogout, BorderLayout.SOUTH);

        sidebarPanel.add(topContainer, BorderLayout.NORTH);
        sidebarPanel.add(navMenuPanel, BorderLayout.CENTER);
        sidebarPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    public void showScreen(String screenName) {
        this.currentScreen = screenName;

        if (SCREEN_LOGIN.equals(screenName)) {
            getContentPane().remove(sidebarPanel);
        } else {
            if (sidebarPanel.getParent() == null) {
                getContentPane().add(sidebarPanel, BorderLayout.WEST);
            }
            updateSidebarForCurrentUser();
        }

        // Proactively refresh active destination screen
        if (SCREEN_STUDENT_DASH.equals(screenName)) {
            studentDashboard.refreshData();
        } else if (SCREEN_EVENTS.equals(screenName)) {
            eventPage.refreshEvents();
        } else if (SCREEN_REGISTRATION.equals(screenName)) {
            registrationPage.onDataChanged();
        } else if (SCREEN_MY_REG.equals(screenName)) {
            myRegistrations.refreshList();
        } else if (SCREEN_ADMIN_DASH.equals(screenName)) {
            adminDashboard.refreshAllData();
        }

        cardLayout.show(contentContainer, screenName);
        updateNavSelection(screenName);
        revalidate();
        repaint();
    }

    private void updateSidebarForCurrentUser() {
        EventManager em = EventManager.getInstance();
        boolean isAdmin = em.isAdminLoggedIn();
        Student s = em.getCurrentStudent();

        if (isAdmin) {
            lblUserName.setText("Administrator");
            lblUserRoleBadge.setText("ADMIN");
            lblUserRoleBadge.setForeground(UIComponents.COLOR_GOLD);
            lblUserDept.setText(" ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ Event Cell");

            btnNavStudentDash.setVisible(false);
            btnNavAdminDash.setVisible(true);
            btnNavRegistration.setVisible(false);
            btnNavMyReg.setVisible(false);
            btnNavEvents.setVisible(true);
            btnNavAbout.setVisible(true);
        } else if (s != null) {
            lblUserName.setText(s.getFullName());
            lblUserRoleBadge.setText("STUDENT");
            lblUserRoleBadge.setForeground(UIComponents.COLOR_TURQUOISE);
            lblUserDept.setText(" ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + s.getDepartment());

            btnNavStudentDash.setVisible(true);
            btnNavAdminDash.setVisible(false);
            btnNavRegistration.setVisible(true);
            btnNavMyReg.setVisible(true);
            btnNavEvents.setVisible(true);
            btnNavAbout.setVisible(true);
        }
    }

    private void updateNavSelection(String screenName) {
        btnNavStudentDash.setActive(SCREEN_STUDENT_DASH.equals(screenName));
        btnNavAdminDash.setActive(SCREEN_ADMIN_DASH.equals(screenName));
        btnNavEvents.setActive(SCREEN_EVENTS.equals(screenName));
        btnNavRegistration.setActive(SCREEN_REGISTRATION.equals(screenName));
        btnNavMyReg.setActive(SCREEN_MY_REG.equals(screenName));
        btnNavAbout.setActive(SCREEN_ABOUT.equals(screenName));
    }

    public void openRegistrationForEvent(String eventId) {
        registrationPage.setSelectedEvent(eventId);
        showScreen(SCREEN_REGISTRATION);
    }

    public void logout() {
        EventManager.getInstance().logout();
        loginPage.resetFields();
        showScreen(SCREEN_LOGIN);
    }

    @Override
    public void onDataChanged() {
        // Automatically refresh whatever screen is active
        repaint();
    }

    // === Custom Sidebar Navigation Item ===
    private static class SidebarNavButton extends JPanel {
        private String title;
        private String icon;
        private Runnable onClick;
        private boolean isActive = false;
        private boolean isHovered = false;

        public SidebarNavButton(String title, String icon, Runnable onClick) {
            this.title = title;
            this.icon = icon;
            this.onClick = onClick;
            setOpaque(false);
            setMaximumSize(new Dimension(240, 42));
            setPreferredSize(new Dimension(220, 42));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (onClick != null) {
                        onClick.run();
                    }
                }
            });
        }

        public void setActive(boolean active) {
            this.isActive = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            UIComponents.applyQualityHints(g2);

            int w = getWidth();
            int h = getHeight();

            if (isActive) {
                // Active pill background
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.COLOR_VIOLET, w, 0, UIComponents.COLOR_PINK);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, w, h, 12, 12);

                // Icon & Text in bright white
                UIComponents.VectorIcon.draw(g2, icon, 14, (h - 18) / 2, 18, Color.WHITE);
                g2.setColor(Color.WHITE);
                g2.setFont(UIComponents.fontBodyBold());
            } else {
                if (isHovered) {
                    g2.setColor(new Color(255, 255, 255, 18));
                    g2.fillRoundRect(0, 0, w, h, 12, 12);
                }
                UIComponents.VectorIcon.draw(g2, icon, 14, (h - 18) / 2, 18, isHovered ? Color.WHITE : new Color(0xBB, 0xB4, 0xCE));
                g2.setColor(isHovered ? Color.WHITE : new Color(0xDC, 0xD6, 0xEB));
                g2.setFont(UIComponents.fontBody());
            }

            FontMetrics fm = g2.getFontMetrics();
            int y = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(title, 42, y);

            g2.dispose();
        }
    }
}

// === Merged from MyRegistrations.java ===
/**
 * Screen E: My Registrations Page
 * Shows registered event passes for the logged-in student,
 * digital pass view, and immediate cancellation with seat restoration.
 */
class MyRegistrations extends JPanel implements EventManager.DataChangeListener {
    private MainFrame mainFrame;

    private JPanel listContainer;
    private JLabel lblRegCount;

    public MyRegistrations(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        EventManager.getInstance().addListener(this);

        buildUI();
        refreshList();
    }

    private void buildUI() {
        JPanel mainWrapper = new JPanel(new BorderLayout(0, 18));
        mainWrapper.setBackground(UIComponents.COLOR_BG);
        mainWrapper.setBorder(new EmptyBorder(26, 32, 32, 32));

        // Header Title
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);

        JLabel lblTitle = new JLabel("My Registrations & Passes");
        lblTitle.setFont(UIComponents.fontHero());
        lblTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        lblRegCount = new JLabel("Tracking your enrolled events");
        lblRegCount.setFont(UIComponents.fontBody());
        lblRegCount.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        titleBox.add(lblTitle);
        titleBox.add(lblRegCount);

        UIComponents.OutlineButton btnBrowse = new UIComponents.OutlineButton("+ Browse More Events", UIComponents.COLOR_VIOLET);
        btnBrowse.addActionListener(e -> mainFrame.showScreen(MainFrame.SCREEN_EVENTS));

        header.add(titleBox, BorderLayout.WEST);
        header.add(btnBrowse, BorderLayout.EAST);

        // Scrollable List Container
        listContainer = new UIComponents.ScrollablePanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        listContainer.setBackground(UIComponents.COLOR_BG);

        JScrollPane scrollPane = UIComponents.createModernScrollPane(listContainer);

        mainWrapper.add(header, BorderLayout.NORTH);
        mainWrapper.add(scrollPane, BorderLayout.CENTER);

        add(mainWrapper, BorderLayout.CENTER);
    }

    public void refreshList() {
        listContainer.removeAll();

        EventManager em = EventManager.getInstance();
        Student s = em.getCurrentStudent();

        if (s == null) {
            JLabel lbl = new JLabel("Please sign in as a student to view personal registrations.");
            lbl.setFont(UIComponents.fontSubtitle());
            listContainer.add(lbl);
            listContainer.revalidate();
            listContainer.repaint();
            return;
        }

        List<Registration> myRegs = em.getRegistrationsForStudent(s.getStudentId());
        int activeCount = 0;
        for (Registration r : myRegs) {
            if ("Confirmed".equalsIgnoreCase(r.getStatus())) activeCount++;
        }

        lblRegCount.setText("You have " + activeCount + " confirmed event pass" + (activeCount == 1 ? "" : "es") + ".");

        if (myRegs.isEmpty()) {
            listContainer.add(createEmptyState());
        } else {
            for (Registration reg : myRegs) {
                listContainer.add(createRegistrationCard(reg));
                listContainer.add(Box.createVerticalStrut(14));
            }
        }

        listContainer.revalidate();
        listContainer.repaint();
    }

    private JPanel createEmptyState() {
        JPanel emptyCard = new UIComponents.ModernCard(36);
        emptyCard.setLayout(new BoxLayout(emptyCard, BoxLayout.Y_AXIS));
        emptyCard.setMaximumSize(new Dimension(800, 260));

        JLabel iconLbl = new JLabel("ÃƒÂ°Ã…Â¸Ã…Â½Ã…Â¸ÃƒÂ¯Ã‚Â¸Ã‚Â");
        iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("No Registered Events Yet!");
        title.setFont(UIComponents.fontTitle());
        title.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel("You haven't signed up for any campus fests or workshops yet.");
        desc.setFont(UIComponents.fontBody());
        desc.setForeground(UIComponents.COLOR_TEXT_SECONDARY);
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        UIComponents.GradientButton btnExplore = new UIComponents.GradientButton("Explore Exciting Events Now", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnExplore.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExplore.addActionListener(e -> mainFrame.showScreen(MainFrame.SCREEN_EVENTS));

        emptyCard.add(iconLbl);
        emptyCard.add(Box.createVerticalStrut(10));
        emptyCard.add(title);
        emptyCard.add(Box.createVerticalStrut(6));
        emptyCard.add(desc);
        emptyCard.add(Box.createVerticalStrut(16));
        emptyCard.add(btnExplore);

        return emptyCard;
    }

    private JPanel createRegistrationCard(Registration reg) {
        UIComponents.ModernCard card = new UIComponents.ModernCard(18);
        card.setLayout(new BorderLayout(16, 0));
        card.setMaximumSize(new Dimension(2000, 110));
        card.setPreferredSize(new Dimension(1000, 105));

        boolean isConfirmed = "Confirmed".equalsIgnoreCase(reg.getStatus());

        // Left Icon Badge
        JPanel leftIcon = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                Color c = isConfirmed ? UIComponents.COLOR_TURQUOISE : UIComponents.COLOR_TEXT_MUTED;
                g2.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 30));
                g2.fillOval(0, 0, 50, 50);
                UIComponents.VectorIcon.draw(g2, isConfirmed ? "ticket" : "info", 13, 13, 24, c);
                g2.dispose();
            }
        };
        leftIcon.setPreferredSize(new Dimension(50, 50));
        leftIcon.setOpaque(false);

        // Center Details
        JPanel centerDetails = new JPanel(new GridLayout(3, 1, 0, 2));
        centerDetails.setOpaque(false);

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        titleRow.setOpaque(false);

        JLabel titleLbl = new JLabel(reg.getEventTitle());
        titleLbl.setFont(UIComponents.fontSubtitle());
        titleLbl.setForeground(isConfirmed ? UIComponents.COLOR_TEXT_PRIMARY : UIComponents.COLOR_TEXT_MUTED);

        JLabel statusBadge = new JLabel(isConfirmed ? " CONFIRMED " : " CANCELLED ");
        statusBadge.setFont(UIComponents.fontSmallBold());
        statusBadge.setForeground(isConfirmed ? UIComponents.COLOR_TURQUOISE : UIComponents.COLOR_DANGER);
        statusBadge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(isConfirmed ? UIComponents.COLOR_TURQUOISE : UIComponents.COLOR_DANGER, 1, true),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        titleRow.add(titleLbl);
        titleRow.add(statusBadge);

        JLabel metaLbl = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ Date: " + reg.getEventDate() + "  |  ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â Venue: " + reg.getEventVenue());
        metaLbl.setFont(UIComponents.fontSmallBold());
        metaLbl.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JLabel idLbl = new JLabel("Pass ID: " + reg.getRegistrationId() + "  ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢  Booked On: " + reg.getRegistrationTime());
        idLbl.setFont(UIComponents.fontSmall());
        idLbl.setForeground(UIComponents.COLOR_TEXT_MUTED);

        centerDetails.add(titleRow);
        centerDetails.add(metaLbl);
        centerDetails.add(idLbl);

        // Right Action Buttons
        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 16));
        rightActions.setOpaque(false);

        UIComponents.OutlineButton btnViewPass = new UIComponents.OutlineButton("View Pass", UIComponents.COLOR_VIOLET);
        btnViewPass.addActionListener(e -> showPassDetails(reg));

        UIComponents.OutlineButton btnCancel = new UIComponents.OutlineButton("Cancel Registration", UIComponents.COLOR_DANGER);
        btnCancel.setEnabled(isConfirmed);
        btnCancel.addActionListener(e -> {
            boolean confirm = UIComponents.ModernDialog.showConfirm(this, "Cancel Registration",
                    "Are you sure you want to cancel your registration for:\n\"" + reg.getEventTitle() + "\"?\nYour seat will be released back to other students.");
            if (confirm) {
                boolean done = EventManager.getInstance().cancelRegistration(reg.getRegistrationId());
                if (done) {
                    UIComponents.ModernDialog.showSuccess(this, "Cancelled", "Your event pass has been cancelled successfully.");
                    refreshList();
                }
            }
        });

        rightActions.add(btnViewPass);
        rightActions.add(btnCancel);

        card.add(leftIcon, BorderLayout.WEST);
        card.add(centerDetails, BorderLayout.CENTER);
        card.add(rightActions, BorderLayout.EAST);

        return card;
    }

    private void showPassDetails(Registration reg) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Digital Pass", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        UIComponents.ModernCard content = new UIComponents.ModernCard(24);
        content.setLayout(new BorderLayout(0, 16));
        content.setPreferredSize(new Dimension(480, 440));
        content.setBackground(Color.WHITE);

        // Banner
        JPanel banner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.COLOR_DEEP_PURPLE, w, h, UIComponents.COLOR_VIOLET);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, w, h, 14, 14);
                g2.dispose();
            }
        };
        banner.setPreferredSize(new Dimension(440, 80));
        banner.setLayout(new GridLayout(2, 1, 0, 2));
        banner.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel h1 = new JLabel("CAMPUS EVENT DIGITAL PASS");
        h1.setFont(UIComponents.fontSmallBold());
        h1.setForeground(UIComponents.COLOR_GOLD);

        JLabel h2 = new JLabel(reg.getEventTitle());
        h2.setFont(new Font("Segoe UI", Font.BOLD, 18));
        h2.setForeground(Color.WHITE);

        banner.add(h1);
        banner.add(h2);

        // Details
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        body.add(createRow("Registration No", reg.getRegistrationId()));
        body.add(Box.createVerticalStrut(6));
        body.add(createRow("Student Name", reg.getStudentName() + " (" + reg.getStudentId() + ")"));
        body.add(Box.createVerticalStrut(6));
        body.add(createRow("Department & Year", reg.getDepartment() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + reg.getYear()));
        body.add(Box.createVerticalStrut(6));
        body.add(createRow("Event Date & Venue", reg.getEventDate() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + reg.getEventVenue()));
        body.add(Box.createVerticalStrut(6));
        body.add(createRow("Status", reg.getStatus().toUpperCase()));
        body.add(Box.createVerticalStrut(6));
        body.add(createRow("Booked On", reg.getRegistrationTime()));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);

        UIComponents.GradientButton btnClose = new UIComponents.GradientButton("Close Pass", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnClose.addActionListener(e -> dialog.dispose());
        footer.add(btnClose);

        content.add(banner, BorderLayout.NORTH);
        content.add(body, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createRow(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 1));
        p.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(UIComponents.fontSmall());
        l.setForeground(UIComponents.COLOR_TEXT_MUTED);

        JLabel v = new JLabel(value);
        v.setFont(UIComponents.fontBodyBold());
        v.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        p.add(l);
        p.add(v);
        return p;
    }

    @Override
    public void onDataChanged() {
        refreshList();
    }
}

// === Merged from Registration.java ===
/**
 * Registration model representing an event ticket/registration for a student.
 */
class Registration {
    private String registrationId; // e.g. "REG-2026-4891"
    private String studentId;      // Student identification code
    private String studentName;
    private String studentEmail;
    private String studentPhone;
    private String department;
    private String year;
    private String eventId;
    private String eventTitle;
    private String eventDate;
    private String eventVenue;
    private String registrationTime;
    private String status;         // "Confirmed", "Cancelled"

    public Registration(String registrationId, String studentId, String studentName,
                        String studentEmail, String studentPhone, String department,
                        String year, String eventId, String eventTitle,
                        String eventDate, String eventVenue) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
        this.department = department;
        this.year = year;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.status = "Confirmed";
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
        this.registrationTime = LocalDateTime.now().format(dtf);
    }

    public Registration(String registrationId, String studentId, String studentName,
                        String studentEmail, String studentPhone, String department,
                        String year, String eventId, String eventTitle,
                        String eventDate, String eventVenue, String registrationTime, String status) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentPhone = studentPhone;
        this.department = department;
        this.year = year;
        this.eventId = eventId;
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.eventVenue = eventVenue;
        this.registrationTime = registrationTime;
        this.status = status;
    }

    public String getRegistrationId() { return registrationId; }
    public void setRegistrationId(String registrationId) { this.registrationId = registrationId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getStudentPhone() { return studentPhone; }
    public void setStudentPhone(String studentPhone) { this.studentPhone = studentPhone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getEventTitle() { return eventTitle; }
    public void setEventTitle(String eventTitle) { this.eventTitle = eventTitle; }

    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }

    public String getEventVenue() { return eventVenue; }
    public void setEventVenue(String eventVenue) { this.eventVenue = eventVenue; }

    public String getRegistrationTime() { return registrationTime; }
    public void setRegistrationTime(String registrationTime) { this.registrationTime = registrationTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

// === Merged from RegistrationPage.java ===
/**
 * Screen D: Event Registration Page
 * Robust input validation, dynamic event selection preview, auto-fill for logged-in student,
 * duplicate registration prevention, and attractive digital ticket pass confirmation popup.
 */
class RegistrationPage extends JPanel implements EventManager.DataChangeListener {
    private MainFrame mainFrame;

    private UIComponents.ModernTextField txtName;
    private UIComponents.ModernTextField txtStudentId;
    private JComboBox<String> comboDept;
    private JComboBox<String> comboYear;
    private UIComponents.ModernTextField txtEmail;
    private UIComponents.ModernTextField txtPhone;
    private JComboBox<EventItem> comboEvents;

    // Live Event Preview Card Components
    private JLabel lblPrevCategory;
    private JLabel lblPrevTitle;
    private JLabel lblPrevDate;
    private JLabel lblPrevVenue;
    private JLabel lblPrevSeats;
    private JLabel lblPrevCoordinator;
    private JLabel lblPrevDesc;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");

    public RegistrationPage(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        EventManager.getInstance().addListener(this);

        buildUI();
        loadEventDropdown();
        autofillLoggedInStudent();
    }

    private void buildUI() {
        UIComponents.ScrollablePanel scrollContent = new UIComponents.ScrollablePanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(UIComponents.COLOR_BG);
        scrollContent.setBorder(new EmptyBorder(24, 32, 32, 32));

        // Header Title
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.setMaximumSize(new Dimension(2000, 50));

        JLabel lblTitle = new JLabel("Event Registration");
        lblTitle.setFont(UIComponents.fontHero());
        lblTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel lblSub = new JLabel("Enroll in upcoming collegiate competitions, workshops, and fests.");
        lblSub.setFont(UIComponents.fontBody());
        lblSub.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JPanel tBox = new JPanel(new GridLayout(2, 1, 0, 2));
        tBox.setOpaque(false);
        tBox.add(lblTitle);
        tBox.add(lblSub);

        UIComponents.OutlineButton btnBack = new UIComponents.OutlineButton("ÃƒÂ¢Ã¢â‚¬Â Ã‚Â Back to Events", UIComponents.COLOR_VIOLET);
        btnBack.addActionListener(e -> mainFrame.showScreen(MainFrame.SCREEN_EVENTS));

        titlePanel.add(tBox, BorderLayout.WEST);
        titlePanel.add(btnBack, BorderLayout.EAST);

        // Main Two-Column Layout (Left Form, Right Preview)
        JPanel contentRow = new JPanel(new GridLayout(1, 2, 24, 0));
        contentRow.setOpaque(false);

        // --- Left: Registration Form Card ---
        UIComponents.ModernCard formCard = new UIComponents.ModernCard(24);
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));

        JLabel lblFormHeading = new JLabel("Student Information Form");
        lblFormHeading.setFont(UIComponents.fontSubtitle());
        lblFormHeading.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        // Fields
        txtName = new UIComponents.ModernTextField("e.g. Alex Parker");
        txtStudentId = new UIComponents.ModernTextField("e.g. STU-2024-001");

        String[] depts = {"Computer Science", "Information Technology", "Electronics Engineering",
                "Mechanical Engineering", "Civil Engineering", "Business Administration", "Design & Arts"};
        comboDept = new JComboBox<>(depts);
        styleComboBox(comboDept);

        String[] years = {"1st Year", "2nd Year", "3rd Year", "4th Year", "Postgraduate"};
        comboYear = new JComboBox<>(years);
        styleComboBox(comboYear);

        txtEmail = new UIComponents.ModernTextField("e.g. alex.parker@college.edu");
        txtPhone = new UIComponents.ModernTextField("10-digit mobile number");

        comboEvents = new JComboBox<>();
        styleComboBox(comboEvents);
        comboEvents.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                updateEventPreview();
            }
        });

        // Add fields with labels
        formCard.add(lblFormHeading);
        formCard.add(Box.createVerticalStrut(14));

        formCard.add(createFieldLabel("Full Student Name *"));
        formCard.add(Box.createVerticalStrut(4));
        formCard.add(txtName);
        formCard.add(Box.createVerticalStrut(10));

        // Two-column sub row for Student ID & Dept
        JPanel row2 = new JPanel(new GridLayout(1, 2, 12, 0));
        row2.setOpaque(false);
        row2.setMaximumSize(new Dimension(2000, 65));

        JPanel colId = new JPanel(new BorderLayout(0, 4));
        colId.setOpaque(false);
        colId.add(createFieldLabel("Student ID *"), BorderLayout.NORTH);
        colId.add(txtStudentId, BorderLayout.CENTER);

        JPanel colDept = new JPanel(new BorderLayout(0, 4));
        colDept.setOpaque(false);
        colDept.add(createFieldLabel("Department *"), BorderLayout.NORTH);
        colDept.add(comboDept, BorderLayout.CENTER);

        row2.add(colId);
        row2.add(colDept);
        formCard.add(row2);
        formCard.add(Box.createVerticalStrut(10));

        // Two-column sub row for Year & Phone
        JPanel row3 = new JPanel(new GridLayout(1, 2, 12, 0));
        row3.setOpaque(false);
        row3.setMaximumSize(new Dimension(2000, 65));

        JPanel colYear = new JPanel(new BorderLayout(0, 4));
        colYear.setOpaque(false);
        colYear.add(createFieldLabel("Year of Study *"), BorderLayout.NORTH);
        colYear.add(comboYear, BorderLayout.CENTER);

        JPanel colPhone = new JPanel(new BorderLayout(0, 4));
        colPhone.setOpaque(false);
        colPhone.add(createFieldLabel("Phone Number (10 digits) *"), BorderLayout.NORTH);
        colPhone.add(txtPhone, BorderLayout.CENTER);

        row3.add(colYear);
        row3.add(colPhone);
        formCard.add(row3);
        formCard.add(Box.createVerticalStrut(10));

        formCard.add(createFieldLabel("Email Address *"));
        formCard.add(Box.createVerticalStrut(4));
        formCard.add(txtEmail);
        formCard.add(Box.createVerticalStrut(10));

        formCard.add(createFieldLabel("Select Event to Register *"));
        formCard.add(Box.createVerticalStrut(4));
        formCard.add(comboEvents);
        formCard.add(Box.createVerticalStrut(20));

        // Action Buttons Row
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 14, 0));
        btnRow.setOpaque(false);
        btnRow.setMaximumSize(new Dimension(2000, 44));

        UIComponents.OutlineButton btnClear = new UIComponents.OutlineButton("Clear Form", UIComponents.COLOR_TEXT_MUTED);
        btnClear.addActionListener(e -> clearForm());

        UIComponents.GradientButton btnSubmit = new UIComponents.GradientButton("Confirm Registration", UIComponents.COLOR_VIOLET, UIComponents.COLOR_PINK);
        btnSubmit.addActionListener(e -> submitRegistration());

        btnRow.add(btnClear);
        btnRow.add(btnSubmit);
        formCard.add(btnRow);

        // --- Right: Live Event Summary Preview Card ---
        UIComponents.ModernCard previewCard = new UIComponents.ModernCard(24);
        previewCard.setLayout(new BorderLayout(0, 16));
        previewCard.setBackground(Color.WHITE);

        // Header
        JPanel prevTop = new JPanel(new BorderLayout(0, 6));
        prevTop.setOpaque(false);

        lblPrevCategory = new JLabel("EVENT PREVIEW");
        lblPrevCategory.setFont(UIComponents.fontSmallBold());
        lblPrevCategory.setForeground(UIComponents.COLOR_VIOLET);

        lblPrevTitle = new JLabel("Select an Event to View Details");
        lblPrevTitle.setFont(UIComponents.fontHero());
        lblPrevTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        prevTop.add(lblPrevCategory, BorderLayout.NORTH);
        prevTop.add(lblPrevTitle, BorderLayout.SOUTH);

        // Preview Meta Box
        JPanel metaBox = new JPanel();
        metaBox.setLayout(new BoxLayout(metaBox, BoxLayout.Y_AXIS));
        metaBox.setOpaque(false);

        lblPrevDate = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ Date: -");
        lblPrevDate.setFont(UIComponents.fontBodyBold());
        lblPrevDate.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        lblPrevVenue = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â Venue: -");
        lblPrevVenue.setFont(UIComponents.fontBody());
        lblPrevVenue.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        lblPrevSeats = new JLabel("ÃƒÂ°Ã…Â¸Ã…Â½Ã…Â¸ÃƒÂ¯Ã‚Â¸Ã‚Â Remaining Seats: -");
        lblPrevSeats.setFont(UIComponents.fontBodyBold());
        lblPrevSeats.setForeground(UIComponents.COLOR_TURQUOISE);

        lblPrevCoordinator = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ‚Â¤ Coordinator: -");
        lblPrevCoordinator.setFont(UIComponents.fontSmall());
        lblPrevCoordinator.setForeground(UIComponents.COLOR_TEXT_MUTED);

        lblPrevDesc = new JLabel("<html><body style='width: 380px; line-height: 1.4; color: #6E6782;'>"
                + "Choose an event from the dropdown to check timing, venue guidelines, and seat availability."
                + "</body></html>");
        lblPrevDesc.setFont(UIComponents.fontBody());

        metaBox.add(lblPrevDate);
        metaBox.add(Box.createVerticalStrut(8));
        metaBox.add(lblPrevVenue);
        metaBox.add(Box.createVerticalStrut(8));
        metaBox.add(lblPrevSeats);
        metaBox.add(Box.createVerticalStrut(8));
        metaBox.add(lblPrevCoordinator);
        metaBox.add(Box.createVerticalStrut(14));
        metaBox.add(new JSeparator());
        metaBox.add(Box.createVerticalStrut(14));
        metaBox.add(lblPrevDesc);

        // Decorative Pass Perks card inside preview
        JPanel perksCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                g2.setColor(UIComponents.COLOR_SURFACE_ALT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        perksCard.setOpaque(false);
        perksCard.setLayout(new GridLayout(3, 1, 0, 4));
        perksCard.setBorder(new EmptyBorder(12, 16, 12, 16));

        perksCard.add(createPerkItem("ÃƒÂ¢Ã…â€œÃ¢â‚¬Â Verified College Certificate upon attendance"));
        perksCard.add(createPerkItem("ÃƒÂ¢Ã…â€œÃ¢â‚¬Â Automatic entry into festival prize pools"));
        perksCard.add(createPerkItem("ÃƒÂ¢Ã…â€œÃ¢â‚¬Â Instant digital ticket stored in My Registrations"));

        previewCard.add(prevTop, BorderLayout.NORTH);
        previewCard.add(metaBox, BorderLayout.CENTER);
        previewCard.add(perksCard, BorderLayout.SOUTH);

        contentRow.add(formCard);
        contentRow.add(previewCard);

        scrollContent.add(titlePanel);
        scrollContent.add(Box.createVerticalStrut(20));
        scrollContent.add(contentRow);
        scrollContent.add(Box.createVerticalStrut(24));

        // Guidelines & Eligibility Policy Section
        JLabel lblGuideHead = new JLabel("AMC College Event Registration Terms & Code of Conduct");
        lblGuideHead.setFont(UIComponents.fontSubtitle());
        lblGuideHead.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        UIComponents.ModernCard termsCard = new UIComponents.ModernCard(18);
        termsCard.setLayout(new GridLayout(3, 1, 0, 10));
        termsCard.setMaximumSize(new Dimension(2000, 190));

        termsCard.add(createTermItem("1. Mandatory Student Identity Verification",
                "All registered attendees must present their physical student smartcard or digital campus pass at the registration desk prior to entering the auditorium or lab."));
        termsCard.add(createTermItem("2. Attendance & Certification Eligibility",
                "Certificates will only be granted to students who maintain at least 85% active attendance during workshops and official event rounds."));
        termsCard.add(createTermItem("3. Punctuality & Reporting Guidelines",
                "Participants in sports and hackathon events must report at least 20 minutes before scheduled start times to complete team check-ins."));

        scrollContent.add(lblGuideHead);
        scrollContent.add(Box.createVerticalStrut(10));
        scrollContent.add(termsCard);
        scrollContent.add(Box.createVerticalStrut(36));

        JScrollPane scrollPane = UIComponents.createModernScrollPane(scrollContent);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createTermItem(String heading, String description) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);

        JLabel hLbl = new JLabel(heading);
        hLbl.setFont(UIComponents.fontBodyBold());
        hLbl.setForeground(UIComponents.COLOR_DEEP_PURPLE);

        JLabel dLbl = new JLabel("<html><body style='width: 780px; color: #6E6782; font-size: 12px; line-height: 1.3;'>" + description + "</body></html>");

        p.add(hLbl);
        p.add(dLbl);
        return p;
    }

    private JLabel createFieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIComponents.fontSmallBold());
        l.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        return l;
    }

    private JLabel createPerkItem(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIComponents.fontSmallBold());
        l.setForeground(UIComponents.COLOR_DEEP_PURPLE);
        return l;
    }

    private void styleComboBox(JComboBox<?> box) {
        box.setFont(UIComponents.fontBody());
        box.setBackground(Color.WHITE);
        box.setForeground(UIComponents.COLOR_TEXT_PRIMARY);
        box.setPreferredSize(new Dimension(box.getPreferredSize().width, 38));
        box.setMaximumSize(new Dimension(2000, 38));
    }

    private void loadEventDropdown() {
        comboEvents.removeAllItems();
        List<Event> events = EventManager.getInstance().getAllEvents();
        for (Event e : events) {
            comboEvents.addItem(new EventItem(e));
        }
        updateEventPreview();
    }

    public void setSelectedEvent(String eventId) {
        for (int i = 0; i < comboEvents.getItemCount(); i++) {
            EventItem item = comboEvents.getItemAt(i);
            if (item.event.getId().equalsIgnoreCase(eventId)) {
                comboEvents.setSelectedIndex(i);
                break;
            }
        }
        updateEventPreview();
    }

    private void updateEventPreview() {
        EventItem item = (EventItem) comboEvents.getSelectedItem();
        if (item != null && item.event != null) {
            Event ev = item.event;
            lblPrevCategory.setText("ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦ " + ev.getCategory().toUpperCase() + " EVENT");
            lblPrevCategory.setForeground(UIComponents.getCategoryColor(ev.getCategory()));
            lblPrevTitle.setText(ev.getTitle());
            lblPrevDate.setText("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ " + ev.getDate() + " (" + ev.getTime() + ")");
            lblPrevVenue.setText("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â " + ev.getVenue());
            lblPrevSeats.setText("ÃƒÂ°Ã…Â¸Ã…Â½Ã…Â¸ÃƒÂ¯Ã‚Â¸Ã‚Â " + ev.getSeatsRemaining() + " seats remaining (out of " + ev.getCapacity() + ")");
            lblPrevCoordinator.setText("ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ‚Â¤ Coordinator: " + ev.getCoordinatorName() + " (" + ev.getCoordinatorContact() + ")");
            lblPrevDesc.setText("<html><body style='width: 380px; line-height: 1.4; color: #554F66;'>" +
                    ev.getDescription() + "</body></html>");
        }
    }

    private void autofillLoggedInStudent() {
        Student s = EventManager.getInstance().getCurrentStudent();
        if (s != null) {
            txtName.setText(s.getFullName());
            txtStudentId.setText(s.getStudentId());
            comboDept.setSelectedItem(s.getDepartment());
            comboYear.setSelectedItem(s.getYear());
            txtEmail.setText(s.getEmail());
            txtPhone.setText(s.getPhone());
        }
    }

    private void clearForm() {
        autofillLoggedInStudent(); // resets to current student
        if (comboEvents.getItemCount() > 0) comboEvents.setSelectedIndex(0);
    }

    private void submitRegistration() {
        String name = txtName.getText().trim();
        String studentId = txtStudentId.getText().trim();
        String dept = (String) comboDept.getSelectedItem();
        String year = (String) comboYear.getSelectedItem();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();

        EventItem item = (EventItem) comboEvents.getSelectedItem();
        if (item == null || item.event == null) {
            UIComponents.ModernDialog.showError(this, "Event Required", "Please select an event to register.");
            return;
        }
        Event event = item.event;

        // Validation
        if (name.isEmpty()) {
            UIComponents.ModernDialog.showError(this, "Validation Error", "Student name cannot be blank.");
            txtName.requestFocus();
            return;
        }

        if (studentId.isEmpty()) {
            UIComponents.ModernDialog.showError(this, "Validation Error", "Student ID code is required.");
            txtStudentId.requestFocus();
            return;
        }

        if (email.isEmpty() || !EMAIL_PATTERN.matcher(email).matches()) {
            UIComponents.ModernDialog.showError(this, "Validation Error", "Please provide a valid email address (e.g. name@college.edu).");
            txtEmail.requestFocus();
            return;
        }

        if (phone.isEmpty() || !PHONE_PATTERN.matcher(phone).matches()) {
            UIComponents.ModernDialog.showError(this, "Validation Error", "Please enter a valid 10-digit mobile number.");
            txtPhone.requestFocus();
            return;
        }

        EventManager em = EventManager.getInstance();

        // Check duplicate
        if (em.isStudentRegistered(studentId, event.getId())) {
            UIComponents.ModernDialog.showError(this, "Duplicate Registration",
                    "Student ID " + studentId + " is ALREADY registered for \"" + event.getTitle() + "\"!\nCheck 'My Registrations' to view your ticket pass.");
            return;
        }

        // Check seat availability
        if (event.isFull()) {
            UIComponents.ModernDialog.showError(this, "Event Full",
                    "Sorry, \"" + event.getTitle() + "\" has reached maximum capacity (" + event.getCapacity() + " seats).");
            return;
        }

        // Register
        Registration reg = em.registerStudent(name, studentId, dept, year, email, phone, event.getId());
        if (reg != null) {
            showDigitalPassModal(reg, event);
        } else {
            UIComponents.ModernDialog.showError(this, "Registration Failed", "An error occurred while creating registration.");
        }
    }

    private void showDigitalPassModal(Registration reg, Event event) {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Registration Confirmed!", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setUndecorated(true);
        dialog.getRootPane().setBorder(BorderFactory.createLineBorder(UIComponents.COLOR_BORDER, 1));

        UIComponents.ModernCard content = new UIComponents.ModernCard(24);
        content.setLayout(new BorderLayout(0, 16));
        content.setPreferredSize(new Dimension(500, 480));
        content.setBackground(Color.WHITE);

        // Header Pass Banner
        JPanel banner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, UIComponents.COLOR_VIOLET, w, h, UIComponents.COLOR_PINK);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, w, h, 14, 14);

                // Pass perforation notches
                g2.setColor(Color.WHITE);
                g2.fillOval(-12, (h / 2) - 12, 24, 24);
                g2.fillOval(w - 12, (h / 2) - 12, 24, 24);

                g2.dispose();
            }
        };
        banner.setPreferredSize(new Dimension(450, 95));
        banner.setLayout(new BorderLayout());
        banner.setBorder(new EmptyBorder(14, 24, 14, 24));

        JPanel passHeader = new JPanel(new GridLayout(3, 1, 0, 2));
        passHeader.setOpaque(false);

        JLabel lPass = new JLabel("ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦ OFFICIAL CAMPUS PASS ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦");
        lPass.setFont(UIComponents.fontSmallBold());
        lPass.setForeground(UIComponents.COLOR_GOLD);

        JLabel lEvt = new JLabel(event.getTitle());
        lEvt.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lEvt.setForeground(Color.WHITE);

        JLabel lRegId = new JLabel("PASS NO: " + reg.getRegistrationId() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ STATUS: " + reg.getStatus().toUpperCase());
        lRegId.setFont(UIComponents.fontSmallBold());
        lRegId.setForeground(new Color(0xEB, 0xE2, 0xF8));

        passHeader.add(lPass);
        passHeader.add(lEvt);
        passHeader.add(lRegId);
        banner.add(passHeader, BorderLayout.CENTER);

        // Ticket Body Details
        JPanel ticketBody = new JPanel();
        ticketBody.setLayout(new BoxLayout(ticketBody, BoxLayout.Y_AXIS));
        ticketBody.setOpaque(false);

        ticketBody.add(createTicketField("Participant Name", reg.getStudentName() + " (" + reg.getStudentId() + ")"));
        ticketBody.add(Box.createVerticalStrut(6));
        ticketBody.add(createTicketField("Department & Year", reg.getDepartment() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + reg.getYear()));
        ticketBody.add(Box.createVerticalStrut(6));
        ticketBody.add(createTicketField("Date & Time", event.getDate() + " | " + event.getTime()));
        ticketBody.add(Box.createVerticalStrut(6));
        ticketBody.add(createTicketField("Venue Location", event.getVenue()));
        ticketBody.add(Box.createVerticalStrut(6));
        ticketBody.add(createTicketField("Contact Email / Phone", reg.getStudentEmail() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + reg.getStudentPhone()));

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);

        UIComponents.OutlineButton btnClose = new UIComponents.OutlineButton("Done", UIComponents.COLOR_TEXT_MUTED);
        btnClose.addActionListener(e -> dialog.dispose());

        UIComponents.GradientButton btnViewAllReg = new UIComponents.GradientButton("Go to My Registrations ÃƒÂ¢Ã¢â‚¬Â Ã¢â‚¬â„¢", UIComponents.COLOR_VIOLET, UIComponents.COLOR_TURQUOISE);
        btnViewAllReg.addActionListener(e -> {
            dialog.dispose();
            mainFrame.showScreen(MainFrame.SCREEN_MY_REG);
        });

        footer.add(btnClose);
        footer.add(btnViewAllReg);

        content.add(banner, BorderLayout.NORTH);
        content.add(ticketBody, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private JPanel createTicketField(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 1));
        p.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(UIComponents.fontSmall());
        l.setForeground(UIComponents.COLOR_TEXT_MUTED);

        JLabel v = new JLabel(value);
        v.setFont(UIComponents.fontBodyBold());
        v.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        p.add(l);
        p.add(v);
        return p;
    }

    @Override
    public void onDataChanged() {
        loadEventDropdown();
        autofillLoggedInStudent();
    }

    private static class EventItem {
        Event event;
        public EventItem(Event event) { this.event = event; }
        @Override
        public String toString() {
            return event.getTitle() + " (" + event.getCategory() + ") - " + event.getDate();
        }
    }
}

// === Merged from Student.java ===
/**
 * Student model representing a registered student user.
 */
class Student {
    private String id;
    private String studentId;     // e.g. "STU-2024-001"
    private String username;
    private String password;
    private String fullName;
    private String department;
    private String year;
    private String email;
    private String phone;

    public Student(String id, String studentId, String username, String password,
                   String fullName, String department, String year, String email, String phone) {
        this.id = id;
        this.studentId = studentId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.department = department;
        this.year = year;
        this.email = email;
        this.phone = phone;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return fullName + " (" + studentId + ")";
    }
}

// === Merged from StudentDashboard.java ===
/**
 * Screen B: Student Dashboard
 * Shows personalized greeting, dynamic statistics, featured event banner,
 * quick navigation shortcuts, and upcoming event spotlights.
 */
class StudentDashboard extends JPanel implements EventManager.DataChangeListener {
    private MainFrame mainFrame;

    private JLabel lblGreeting;
    private JLabel lblSubGreeting;
    private UIComponents.StatCard cardTotalEvents;
    private UIComponents.StatCard cardMyReg;
    private UIComponents.StatCard cardSeatsLeft;
    private UIComponents.StatCard cardUpcoming;

    private JPanel spotlightContainer;
    private JPanel heroFeaturedCard;
    private JLabel lblHeroTitle;
    private JLabel lblHeroCategory;
    private JLabel lblHeroDate;
    private JLabel lblHeroVenue;
    private JLabel lblHeroDesc;
    private UIComponents.GradientButton btnHeroRegister;
    private Event currentFeaturedEvent;

    public StudentDashboard(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(UIComponents.COLOR_BG);

        EventManager.getInstance().addListener(this);

        buildUI();
        refreshData();
    }

    private void buildUI() {
        UIComponents.ScrollablePanel scrollContent = new UIComponents.ScrollablePanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(UIComponents.COLOR_BG);
        scrollContent.setBorder(new EmptyBorder(26, 32, 32, 32));

        // 1. Top Greeting Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        lblGreeting = new JLabel("Welcome back, Student! ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ¢â‚¬Â¹");
        lblGreeting.setFont(UIComponents.fontHero());
        lblGreeting.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        lblSubGreeting = new JLabel("Here is what is happening across your campus today.");
        lblSubGreeting.setFont(UIComponents.fontBody());
        lblSubGreeting.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JPanel greetingBox = new JPanel(new GridLayout(2, 1, 0, 4));
        greetingBox.setOpaque(false);
        greetingBox.add(lblGreeting);
        greetingBox.add(lblSubGreeting);

        headerPanel.add(greetingBox, BorderLayout.WEST);

        // 2. Stats Grid (4 Cards)
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 16, 0));
        statsGrid.setOpaque(false);
        statsGrid.setMaximumSize(new Dimension(2000, 105));

        cardTotalEvents = new UIComponents.StatCard("AVAILABLE EVENTS", "0", "Across 5 categories", UIComponents.COLOR_VIOLET, "calendar");
        cardMyReg       = new UIComponents.StatCard("MY REGISTRATIONS", "0", "Confirmed passes", UIComponents.COLOR_TURQUOISE, "ticket");
        cardSeatsLeft   = new UIComponents.StatCard("OPEN SEATS", "0", "Available spots", UIComponents.COLOR_PINK, "users");
        cardUpcoming    = new UIComponents.StatCard("FEATURED FESTS", "0", "Major campus fests", UIComponents.COLOR_GOLD, "trophy");

        statsGrid.add(cardTotalEvents);
        statsGrid.add(cardMyReg);
        statsGrid.add(cardSeatsLeft);
        statsGrid.add(cardUpcoming);

        // 3. Featured Hero Event Card
        heroFeaturedCard = new UIComponents.GradientCard(UIComponents.COLOR_DEEP_PURPLE, UIComponents.COLOR_VIOLET);
        heroFeaturedCard.setLayout(new BorderLayout(20, 12));
        heroFeaturedCard.setMaximumSize(new Dimension(2000, 190));
        heroFeaturedCard.setPreferredSize(new Dimension(1000, 190));

        JPanel heroLeft = new JPanel();
        heroLeft.setLayout(new BoxLayout(heroLeft, BoxLayout.Y_AXIS));
        heroLeft.setOpaque(false);

        JPanel tagRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tagRow.setOpaque(false);

        lblHeroCategory = new JLabel("ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦ FEATURED FLAGSHIP EVENT");
        lblHeroCategory.setFont(UIComponents.fontSmallBold());
        lblHeroCategory.setForeground(UIComponents.COLOR_GOLD);

        tagRow.add(lblHeroCategory);

        lblHeroTitle = new JLabel("TechNova Hackathon 2026");
        lblHeroTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblHeroTitle.setForeground(Color.WHITE);

        lblHeroDesc = new JLabel("<html>Join the annual 24-hour sprint to build innovative campus solutions with mentors, cash prizes, and tech exhibits.</html>");
        lblHeroDesc.setFont(UIComponents.fontBody());
        lblHeroDesc.setForeground(new Color(0xE7, 0xDF, 0xF7));

        JPanel metaRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 0));
        metaRow.setOpaque(false);

        lblHeroDate = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ Dec 05, 2026");
        lblHeroDate.setFont(UIComponents.fontSmallBold());
        lblHeroDate.setForeground(Color.WHITE);

        lblHeroVenue = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â Advanced Computing Lab 4");
        lblHeroVenue.setFont(UIComponents.fontSmallBold());
        lblHeroVenue.setForeground(Color.WHITE);

        metaRow.add(lblHeroDate);
        metaRow.add(lblHeroVenue);

        heroLeft.add(tagRow);
        heroLeft.add(Box.createVerticalStrut(6));
        heroLeft.add(lblHeroTitle);
        heroLeft.add(Box.createVerticalStrut(6));
        heroLeft.add(lblHeroDesc);
        heroLeft.add(Box.createVerticalStrut(10));
        heroLeft.add(metaRow);

        // Hero Right Action
        JPanel heroRight = new JPanel(new GridBagLayout());
        heroRight.setOpaque(false);

        btnHeroRegister = new UIComponents.GradientButton("Register for Event", UIComponents.COLOR_PINK, UIComponents.COLOR_GOLD);
        btnHeroRegister.addActionListener(e -> {
            if (currentFeaturedEvent != null) {
                mainFrame.openRegistrationForEvent(currentFeaturedEvent.getId());
            } else {
                mainFrame.showScreen(MainFrame.SCREEN_REGISTRATION);
            }
        });

        heroRight.add(btnHeroRegister);

        heroFeaturedCard.add(heroLeft, BorderLayout.CENTER);
        heroFeaturedCard.add(heroRight, BorderLayout.EAST);

        // 4. Quick Actions Row
        JPanel quickActionsSection = new JPanel(new BorderLayout(0, 10));
        quickActionsSection.setOpaque(false);

        JLabel lblQuickTitle = new JLabel("Quick Actions");
        lblQuickTitle.setFont(UIComponents.fontSubtitle());
        lblQuickTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JPanel quickGrid = new JPanel(new GridLayout(1, 4, 14, 0));
        quickGrid.setOpaque(false);
        quickGrid.setMaximumSize(new Dimension(2000, 75));

        quickGrid.add(createQuickActionCard("Browse All Events", "Explore technical, sports & cultural", "calendar",
                UIComponents.COLOR_VIOLET, () -> mainFrame.showScreen(MainFrame.SCREEN_EVENTS)));
        quickGrid.add(createQuickActionCard("Register Now", "Fast enrollment with student ID", "ticket",
                UIComponents.COLOR_TURQUOISE, () -> mainFrame.showScreen(MainFrame.SCREEN_REGISTRATION)));
        quickGrid.add(createQuickActionCard("My Tickets / Passes", "View & download digital event passes", "check",
                UIComponents.COLOR_PINK, () -> mainFrame.showScreen(MainFrame.SCREEN_MY_REG)));
        quickGrid.add(createQuickActionCard("Help & Feedback", "Contact council or submit suggestions", "info",
                UIComponents.COLOR_DEEP_PURPLE, () -> mainFrame.showScreen(MainFrame.SCREEN_ABOUT)));

        quickActionsSection.add(lblQuickTitle, BorderLayout.NORTH);
        quickActionsSection.add(quickGrid, BorderLayout.CENTER);

        // 5. Upcoming Events Spotlight
        JPanel spotlightSection = new JPanel(new BorderLayout(0, 12));
        spotlightSection.setOpaque(false);

        JPanel spotlightHeader = new JPanel(new BorderLayout());
        spotlightHeader.setOpaque(false);

        JLabel lblSpotTitle = new JLabel("Upcoming Campus Highlights");
        lblSpotTitle.setFont(UIComponents.fontSubtitle());
        lblSpotTitle.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        UIComponents.OutlineButton btnViewAll = new UIComponents.OutlineButton("View All Events ÃƒÂ¢Ã¢â‚¬Â Ã¢â‚¬â„¢", UIComponents.COLOR_VIOLET);
        btnViewAll.addActionListener(e -> mainFrame.showScreen(MainFrame.SCREEN_EVENTS));

        spotlightHeader.add(lblSpotTitle, BorderLayout.WEST);
        spotlightHeader.add(btnViewAll, BorderLayout.EAST);

        spotlightContainer = new JPanel(new GridLayout(1, 3, 16, 0));
        spotlightContainer.setOpaque(false);
        spotlightContainer.setMaximumSize(new Dimension(2000, 200));

        spotlightSection.add(spotlightHeader, BorderLayout.NORTH);
        spotlightSection.add(spotlightContainer, BorderLayout.CENTER);

        // Assemble all sections into scrollable container
        scrollContent.add(headerPanel);
        scrollContent.add(Box.createVerticalStrut(20));
        scrollContent.add(statsGrid);
        scrollContent.add(Box.createVerticalStrut(20));
        scrollContent.add(heroFeaturedCard);
        scrollContent.add(Box.createVerticalStrut(22));
        scrollContent.add(quickActionsSection);
        scrollContent.add(Box.createVerticalStrut(22));
        scrollContent.add(spotlightSection);
        scrollContent.add(Box.createVerticalStrut(30));

        JScrollPane scrollPane = UIComponents.createModernScrollPane(scrollContent);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createQuickActionCard(String title, String desc, String icon, Color color, Runnable onClick) {
        UIComponents.ModernCard card = new UIComponents.ModernCard(12);
        card.setLayout(new BorderLayout(10, 0));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel iconP = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                UIComponents.applyQualityHints(g2);
                g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
                g2.fillOval(0, 0, 38, 38);
                UIComponents.VectorIcon.draw(g2, icon, 10, 10, 18, color);
                g2.dispose();
            }
        };
        iconP.setPreferredSize(new Dimension(38, 38));
        iconP.setOpaque(false);

        JPanel textP = new JPanel(new GridLayout(2, 1, 0, 2));
        textP.setOpaque(false);

        JLabel tLbl = new JLabel(title);
        tLbl.setFont(UIComponents.fontBodyBold());
        tLbl.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel dLbl = new JLabel(desc);
        dLbl.setFont(UIComponents.fontSmall());
        dLbl.setForeground(UIComponents.COLOR_TEXT_MUTED);

        textP.add(tLbl);
        textP.add(dLbl);

        card.add(iconP, BorderLayout.WEST);
        card.add(textP, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                onClick.run();
            }
        });

        return card;
    }

    public void refreshData() {
        EventManager em = EventManager.getInstance();
        Student s = em.getCurrentStudent();

        if (s != null) {
            lblGreeting.setText("Welcome back, " + s.getFullName() + "! ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ¢â‚¬Â¹");
            lblSubGreeting.setText("Department of " + s.getDepartment() + " ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¢ " + s.getYear());
            cardMyReg.setValue(String.valueOf(em.getMyActiveRegistrationsCount(s.getStudentId())));
        } else {
            lblGreeting.setText("Welcome to Campus Events! ÃƒÂ°Ã…Â¸Ã¢â‚¬ËœÃ¢â‚¬Â¹");
            cardMyReg.setValue("0");
        }

        cardTotalEvents.setValue(String.valueOf(em.getTotalEventsCount()));
        cardSeatsLeft.setValue(String.valueOf(em.getAvailableSeatsCount()));

        List<Event> featured = em.getFeaturedEvents();
        cardUpcoming.setValue(String.valueOf(featured.size()));

        if (!featured.isEmpty()) {
            currentFeaturedEvent = featured.get(0);
            lblHeroTitle.setText(currentFeaturedEvent.getTitle());
            lblHeroCategory.setText("ÃƒÂ¢Ã‹Å“Ã¢â‚¬Â¦ FEATURED " + currentFeaturedEvent.getCategory().toUpperCase() + " FEST");
            lblHeroDate.setText("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ " + currentFeaturedEvent.getDate() + " (" + currentFeaturedEvent.getTime() + ")");
            lblHeroVenue.setText("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â " + currentFeaturedEvent.getVenue());
            lblHeroDesc.setText("<html>" + currentFeaturedEvent.getDescription() + "</html>");
        }

        // Populate spotlight with first 3 events
        spotlightContainer.removeAll();
        List<Event> all = em.getAllEvents();
        int count = Math.min(3, all.size());
        for (int i = 0; i < count; i++) {
            Event ev = all.get(i);
            spotlightContainer.add(createSpotlightCard(ev));
        }

        spotlightContainer.revalidate();
        spotlightContainer.repaint();
    }

    private JPanel createSpotlightCard(Event ev) {
        UIComponents.ModernCard card = new UIComponents.ModernCard(14);
        card.setLayout(new BorderLayout(0, 8));

        // Top tag row
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        UIComponents.CategoryBadge badge = new UIComponents.CategoryBadge(ev.getCategory());
        JLabel lblSeats = new JLabel(ev.getSeatsRemaining() + " seats left");
        lblSeats.setFont(UIComponents.fontSmallBold());
        lblSeats.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        topRow.add(badge, BorderLayout.WEST);
        topRow.add(lblSeats, BorderLayout.EAST);

        // Center: Title & Info
        JPanel center = new JPanel(new GridLayout(3, 1, 0, 4));
        center.setOpaque(false);

        JLabel title = new JLabel(ev.getTitle());
        title.setFont(UIComponents.fontBodyBold());
        title.setForeground(UIComponents.COLOR_TEXT_PRIMARY);

        JLabel date = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã¢â‚¬Â¦ " + ev.getDate());
        date.setFont(UIComponents.fontSmall());
        date.setForeground(UIComponents.COLOR_TEXT_SECONDARY);

        JLabel venue = new JLabel("ÃƒÂ°Ã…Â¸Ã¢â‚¬Å“Ã‚Â " + ev.getVenue());
        venue.setFont(UIComponents.fontSmall());
        venue.setForeground(UIComponents.COLOR_TEXT_MUTED);

        center.add(title);
        center.add(date);
        center.add(venue);

        // Bottom Button
        UIComponents.OutlineButton btn = new UIComponents.OutlineButton("Quick Register", UIComponents.getCategoryColor(ev.getCategory()));
        btn.addActionListener(e -> mainFrame.openRegistrationForEvent(ev.getId()));

        card.add(topRow, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        card.add(btn, BorderLayout.SOUTH);

        return card;
    }

    @Override
    public void onDataChanged() {
        refreshData();
    }
}

// === Merged from UIComponents.java ===
/**
 * UIComponents: Central modern UI toolkit providing colors, typography,
 * custom-painted buttons, cards, text fields, scrollbars, and Graphics2D vector icons.
 */
class UIComponents {

    // === Color Palette ===
    public static final Color COLOR_DEEP_PURPLE    = new Color(0x24, 0x10, 0x44); // #241044
    public static final Color COLOR_VIOLET         = new Color(0x71, 0x38, 0xC8); // #7138C8
    public static final Color COLOR_VIOLET_LIGHT   = new Color(0x94, 0x5D, 0xE3); // #945DE3
    public static final Color COLOR_PINK           = new Color(0xF0, 0x5B, 0xAA); // #F05BAA
    public static final Color COLOR_TURQUOISE      = new Color(0x20, 0xB9, 0xC8); // #20B9C8
    public static final Color COLOR_GOLD           = new Color(0xF5, 0xB9, 0x42); // #F5B942

    public static final Color COLOR_BG             = new Color(0xF7, 0xF5, 0xFC); // Light lavender
    public static final Color COLOR_SURFACE        = Color.WHITE;
    public static final Color COLOR_SURFACE_ALT    = new Color(0xEF, 0xEA, 0xF8);
    public static final Color COLOR_TEXT_PRIMARY   = new Color(0x1C, 0x14, 0x30);
    public static final Color COLOR_TEXT_SECONDARY = new Color(0x6E, 0x67, 0x82);
    public static final Color COLOR_TEXT_MUTED     = new Color(0x9E, 0x97, 0xB2);
    public static final Color COLOR_BORDER         = new Color(0xE3, 0xDD, 0xF0);

    public static final Color COLOR_SUCCESS        = new Color(0x10, 0xB9, 0x81);
    public static final Color COLOR_DANGER         = new Color(0xEF, 0x44, 0x44);
    public static final Color COLOR_INFO           = new Color(0x3B, 0x82, 0xF6);

    // === Typography ===
    private static final String FONT_FAMILY = "Segoe UI";

    public static Font fontHero() {
        return new Font(FONT_FAMILY, Font.BOLD, 26);
    }
    public static Font fontTitle() {
        return new Font(FONT_FAMILY, Font.BOLD, 20);
    }
    public static Font fontSubtitle() {
        return new Font(FONT_FAMILY, Font.BOLD, 15);
    }
    public static Font fontBodyBold() {
        return new Font(FONT_FAMILY, Font.BOLD, 13);
    }
    public static Font fontBody() {
        return new Font(FONT_FAMILY, Font.PLAIN, 13);
    }
    public static Font fontSmall() {
        return new Font(FONT_FAMILY, Font.PLAIN, 11);
    }
    public static Font fontSmallBold() {
        return new Font(FONT_FAMILY, Font.BOLD, 11);
    }

    // === Graphics2D Rendering Hints ===
    public static void applyQualityHints(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }

    // === Category Color Helper ===
    public static Color getCategoryColor(String category) {
        if (category == null) return COLOR_VIOLET;
        switch (category.toLowerCase()) {
            case "technical": return COLOR_TURQUOISE;
            case "cultural":  return COLOR_PINK;
            case "sports":    return COLOR_GOLD;
            case "workshop":  return COLOR_VIOLET;
            case "academic":  return COLOR_DEEP_PURPLE;
            default:          return COLOR_VIOLET;
        }
    }

    // === Modern Gradient Button ===
    public static class GradientButton extends JButton {
        private Color startColor;
        private Color endColor;
        private boolean isHovered = false;
        private boolean isPressed = false;
        private int cornerRadius = 16;

        public GradientButton(String text) {
            this(text, COLOR_VIOLET, COLOR_PINK);
        }

        public GradientButton(String text, Color start, Color end) {
            super(text);
            this.startColor = start;
            this.endColor = end;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setFont(fontBodyBold());
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(10, 20, 10, 20));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
                @Override
                public void mousePressed(MouseEvent e) {
                    isPressed = true;
                    repaint();
                }
                @Override
                public void mouseReleased(MouseEvent e) {
                    isPressed = false;
                    repaint();
                }
            });
        }

        public void setColors(Color start, Color end) {
            this.startColor = start;
            this.endColor = end;
            repaint();
        }

        public void setCornerRadius(int radius) {
            this.cornerRadius = radius;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            Color c1 = startColor;
            Color c2 = endColor;

            if (isPressed) {
                c1 = c1.darker();
                c2 = c2.darker();
            } else if (isHovered) {
                c1 = c1.brighter();
                c2 = c2.brighter();
            }

            // Draw subtle shadow
            g2.setColor(new Color(c1.getRed(), c1.getGreen(), c1.getBlue(), 40));
            g2.fillRoundRect(2, 4, width - 4, height - 4, cornerRadius, cornerRadius);

            // Draw Gradient
            GradientPaint gp = new GradientPaint(0, 0, c1, width, height, c2);
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, width, height - 2, cornerRadius, cornerRadius);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Outline / Flat Button ===
    public static class OutlineButton extends JButton {
        private Color themeColor;
        private boolean isHovered = false;
        private int cornerRadius = 14;

        public OutlineButton(String text, Color color) {
            super(text);
            this.themeColor = color;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setFont(fontBodyBold());
            setForeground(color);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(8, 16, 8, 16));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            if (isHovered) {
                g2.setColor(new Color(themeColor.getRed(), themeColor.getGreen(), themeColor.getBlue(), 25));
                g2.fillRoundRect(0, 0, width - 1, height - 1, cornerRadius, cornerRadius);
            }

            g2.setColor(themeColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(1, 1, width - 3, height - 3, cornerRadius, cornerRadius);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Modern Card Panel ===
    public static class ModernCard extends JPanel {
        private int cornerRadius = 18;
        private Color bgColor = COLOR_SURFACE;
        private Color borderColor = COLOR_BORDER;
        private boolean drawShadow = true;

        public ModernCard() {
            setOpaque(false);
            setBorder(new EmptyBorder(16, 16, 16, 16));
        }

        public ModernCard(int padding) {
            setOpaque(false);
            setBorder(new EmptyBorder(padding, padding, padding, padding));
        }

        public void setCardBackground(Color color) {
            this.bgColor = color;
            repaint();
        }

        public void setBorderColor(Color color) {
            this.borderColor = color;
            repaint();
        }

        public void setCornerRadius(int radius) {
            this.cornerRadius = radius;
            repaint();
        }

        public void setDrawShadow(boolean drawShadow) {
            this.drawShadow = drawShadow;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            if (drawShadow) {
                // Soft double shadow
                g2.setColor(new Color(36, 16, 68, 8));
                g2.fillRoundRect(2, 4, width - 4, height - 4, cornerRadius, cornerRadius);
                g2.setColor(new Color(36, 16, 68, 14));
                g2.fillRoundRect(1, 2, width - 2, height - 2, cornerRadius, cornerRadius);
            }

            // Fill card
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, width - 1, height - 2, cornerRadius, cornerRadius);

            // Border
            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.0f));
                g2.drawRoundRect(0, 0, width - 1, height - 2, cornerRadius, cornerRadius);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Gradient Card Panel ===
    public static class GradientCard extends JPanel {
        private Color startColor;
        private Color endColor;
        private int cornerRadius = 18;

        public GradientCard(Color start, Color end) {
            this.startColor = start;
            this.endColor = end;
            setOpaque(false);
            setBorder(new EmptyBorder(16, 16, 16, 16));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            // Shadow
            g2.setColor(new Color(startColor.getRed(), startColor.getGreen(), startColor.getBlue(), 35));
            g2.fillRoundRect(2, 4, width - 4, height - 4, cornerRadius, cornerRadius);

            // Gradient
            GradientPaint gp = new GradientPaint(0, 0, startColor, width, height, endColor);
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, width, height - 2, cornerRadius, cornerRadius);

            // Subtle highlight circle overlay in corner
            g2.setColor(new Color(255, 255, 255, 25));
            g2.fillOval(width - 120, -40, 160, 160);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Stat Card Component ===
    public static class StatCard extends JPanel {
        private JLabel valueLabel;
        private JLabel titleLabel;
        private JLabel subtitleLabel;
        private Color accentColor;
        private String iconType;

        public StatCard(String title, String initialValue, String subtitle, Color accent, String iconType) {
            this.accentColor = accent;
            this.iconType = iconType;
            setOpaque(false);
            setLayout(new BorderLayout(12, 6));
            setBorder(new EmptyBorder(16, 18, 16, 18));

            JPanel leftPanel = new JPanel(new GridLayout(3, 1, 0, 3));
            leftPanel.setOpaque(false);

            titleLabel = new JLabel(title);
            titleLabel.setFont(fontSmallBold());
            titleLabel.setForeground(COLOR_TEXT_SECONDARY);

            valueLabel = new JLabel(initialValue);
            valueLabel.setFont(new Font(FONT_FAMILY, Font.BOLD, 28));
            valueLabel.setForeground(COLOR_TEXT_PRIMARY);

            subtitleLabel = new JLabel(subtitle);
            subtitleLabel.setFont(fontSmall());
            subtitleLabel.setForeground(accent);

            leftPanel.add(titleLabel);
            leftPanel.add(valueLabel);
            leftPanel.add(subtitleLabel);

            // Icon on right side
            JPanel iconPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    applyQualityHints(g2);
                    // Circle background
                    g2.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 30));
                    g2.fillOval(4, 4, 42, 42);
                    // Icon inside
                    VectorIcon.draw(g2, iconType, 15, 15, 20, accentColor);
                    g2.dispose();
                }
            };
            iconPanel.setOpaque(false);
            iconPanel.setPreferredSize(new Dimension(50, 50));

            add(leftPanel, BorderLayout.CENTER);
            add(iconPanel, BorderLayout.EAST);
        }

        public void setValue(String val) {
            valueLabel.setText(val);
        }

        public void setSubtitle(String sub) {
            subtitleLabel.setText(sub);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            // Card background & subtle shadow
            g2.setColor(new Color(36, 16, 68, 10));
            g2.fillRoundRect(2, 3, width - 4, height - 3, 16, 16);

            g2.setColor(COLOR_SURFACE);
            g2.fillRoundRect(0, 0, width - 1, height - 2, 16, 16);

            // Left decorative accent bar
            g2.setColor(accentColor);
            g2.fillRoundRect(0, 4, 5, height - 10, 4, 4);

            // Border
            g2.setColor(COLOR_BORDER);
            g2.drawRoundRect(0, 0, width - 1, height - 2, 16, 16);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Modern Text Field ===
    public static class ModernTextField extends JTextField {
        private String placeholder = "";
        private boolean isFocused = false;
        private int cornerRadius = 12;

        public ModernTextField() {
            this("", "");
        }

        public ModernTextField(String placeholder) {
            this("", placeholder);
        }

        public ModernTextField(String text, String placeholder) {
            super(text);
            this.placeholder = placeholder;
            setOpaque(false);
            setFont(fontBody());
            setForeground(COLOR_TEXT_PRIMARY);
            setCaretColor(COLOR_VIOLET);
            setBorder(new EmptyBorder(10, 14, 10, 14));

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    isFocused = true;
                    repaint();
                }
                @Override
                public void focusLost(FocusEvent e) {
                    isFocused = false;
                    repaint();
                }
            });
        }

        public void setPlaceholder(String placeholder) {
            this.placeholder = placeholder;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            // Background
            g2.setColor(COLOR_SURFACE);
            g2.fillRoundRect(1, 1, width - 2, height - 2, cornerRadius, cornerRadius);

            // Border / Focus Glow
            if (isFocused) {
                g2.setColor(new Color(COLOR_VIOLET.getRed(), COLOR_VIOLET.getGreen(), COLOR_VIOLET.getBlue(), 50));
                g2.setStroke(new BasicStroke(3.0f));
                g2.drawRoundRect(2, 2, width - 5, height - 5, cornerRadius, cornerRadius);

                g2.setColor(COLOR_VIOLET);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, width - 3, height - 3, cornerRadius, cornerRadius);
            } else {
                g2.setColor(COLOR_BORDER);
                g2.setStroke(new BasicStroke(1.0f));
                g2.drawRoundRect(1, 1, width - 3, height - 3, cornerRadius, cornerRadius);
            }

            g2.dispose();
            super.paintComponent(g);

            // Draw placeholder if empty
            if (getText().isEmpty() && !placeholder.isEmpty() && !isFocused) {
                Graphics2D gp = (Graphics2D) g.create();
                applyQualityHints(gp);
                gp.setColor(COLOR_TEXT_MUTED);
                gp.setFont(getFont());
                FontMetrics fm = gp.getFontMetrics();
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                gp.drawString(placeholder, 14, y);
                gp.dispose();
            }
        }
    }

    // === Modern Password Field ===
    public static class ModernPasswordField extends JPasswordField {
        private String placeholder = "";
        private boolean isFocused = false;
        private int cornerRadius = 12;

        public ModernPasswordField(String placeholder) {
            super();
            this.placeholder = placeholder;
            setOpaque(false);
            setFont(fontBody());
            setForeground(COLOR_TEXT_PRIMARY);
            setCaretColor(COLOR_VIOLET);
            setBorder(new EmptyBorder(10, 14, 10, 14));

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    isFocused = true;
                    repaint();
                }
                @Override
                public void focusLost(FocusEvent e) {
                    isFocused = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(COLOR_SURFACE);
            g2.fillRoundRect(1, 1, width - 2, height - 2, cornerRadius, cornerRadius);

            if (isFocused) {
                g2.setColor(new Color(COLOR_VIOLET.getRed(), COLOR_VIOLET.getGreen(), COLOR_VIOLET.getBlue(), 50));
                g2.setStroke(new BasicStroke(3.0f));
                g2.drawRoundRect(2, 2, width - 5, height - 5, cornerRadius, cornerRadius);

                g2.setColor(COLOR_VIOLET);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, width - 3, height - 3, cornerRadius, cornerRadius);
            } else {
                g2.setColor(COLOR_BORDER);
                g2.setStroke(new BasicStroke(1.0f));
                g2.drawRoundRect(1, 1, width - 3, height - 3, cornerRadius, cornerRadius);
            }

            g2.dispose();
            super.paintComponent(g);

            if (getPassword().length == 0 && !placeholder.isEmpty() && !isFocused) {
                Graphics2D gp = (Graphics2D) g.create();
                applyQualityHints(gp);
                gp.setColor(COLOR_TEXT_MUTED);
                gp.setFont(getFont());
                FontMetrics fm = gp.getFontMetrics();
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                gp.drawString(placeholder, 14, y);
                gp.dispose();
            }
        }
    }

    // === Modern Text Area ===
    public static class ModernTextArea extends JTextArea {
        private String placeholder = "";
        private boolean isFocused = false;

        public ModernTextArea(int rows, int cols, String placeholder) {
            super(rows, cols);
            this.placeholder = placeholder;
            setFont(fontBody());
            setForeground(COLOR_TEXT_PRIMARY);
            setCaretColor(COLOR_VIOLET);
            setLineWrap(true);
            setWrapStyleWord(true);
            setBorder(new EmptyBorder(10, 14, 10, 14));

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    isFocused = true;
                    repaint();
                }
                @Override
                public void focusLost(FocusEvent e) {
                    isFocused = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty() && !placeholder.isEmpty() && !isFocused) {
                Graphics2D gp = (Graphics2D) g.create();
                applyQualityHints(gp);
                gp.setColor(COLOR_TEXT_MUTED);
                gp.setFont(getFont());
                FontMetrics fm = gp.getFontMetrics();
                gp.drawString(placeholder, 14, 10 + fm.getAscent());
                gp.dispose();
            }
        }
    }

    // === Category Pill Badge ===
    public static class CategoryBadge extends JLabel {
        private Color badgeColor;

        public CategoryBadge(String text) {
            super(text);
            this.badgeColor = getCategoryColor(text);
            setFont(fontSmallBold());
            setForeground(badgeColor);
            setBorder(new EmptyBorder(4, 10, 4, 10));
            setOpaque(false);
        }

        public void setBadgeColor(Color color) {
            this.badgeColor = color;
            setForeground(color);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int w = getWidth();
            int h = getHeight();

            // Translucent rounded pill
            g2.setColor(new Color(badgeColor.getRed(), badgeColor.getGreen(), badgeColor.getBlue(), 35));
            g2.fillRoundRect(0, 0, w, h, 14, 14);

            // Border
            g2.setColor(new Color(badgeColor.getRed(), badgeColor.getGreen(), badgeColor.getBlue(), 120));
            g2.setStroke(new BasicStroke(1.0f));
            g2.drawRoundRect(0, 0, w - 1, h - 1, 14, 14);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // === Scrollable Panel for Smooth Responsive Scrolling ===
    /**
     * A JPanel that implements Scrollable so JScrollPane can track it correctly.
     * Also uses a ContainerListener so any child added AFTER construction also
     * gets the wheel-forwarding listener attached automatically.
     */
    public static class ScrollablePanel extends JPanel implements Scrollable {

        /** The JScrollPane that owns this panel ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Â set by createModernScrollPane(). */
        private JScrollPane ownerScrollPane = null;

        /** Reusable wheel forwarder ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Â installed on every descendant. */
        private final MouseWheelListener wheelForwarder = e -> forwardWheel(e);

        public ScrollablePanel() {
            super();
            setOpaque(false);
            installContainerListener();
        }

        public ScrollablePanel(LayoutManager layout) {
            super(layout);
            setOpaque(false);
            installContainerListener();
        }

        /** Called by createModernScrollPane() so the forwarder knows its target. */
        public void setOwnerScrollPane(JScrollPane sp) {
            this.ownerScrollPane = sp;
        }

        /** Forward a raw MouseWheelEvent to the owning JScrollPane's vertical scrollbar. */
        private void forwardWheel(MouseWheelEvent e) {
            if (ownerScrollPane == null) return;
            JScrollBar vsb = ownerScrollPane.getVerticalScrollBar();
            if (vsb == null || !vsb.isEnabled()) return;
            // Use preciseWheelRotation for smooth touchpad; fall back to wheelRotation * scrollAmount
            double rotation = e.getPreciseWheelRotation();
            int delta = (int) Math.round(rotation * vsb.getUnitIncrement() * 3);
            vsb.setValue(vsb.getValue() + delta);
            e.consume(); // prevent double-scrolling
        }

        /** Attach forwarding listener to comp and all its descendants. */
        private void attachWheel(Component comp) {
            if (comp instanceof JScrollPane) return; // don't hijack nested scroll panes
            comp.addMouseWheelListener(wheelForwarder);
            if (comp instanceof Container) {
                for (Component child : ((Container) comp).getComponents()) {
                    attachWheel(child);
                }
                // Watch for future children added dynamically
                ((Container) comp).addContainerListener(new java.awt.event.ContainerAdapter() {
                    @Override
                    public void componentAdded(java.awt.event.ContainerEvent ev) {
                        attachWheel(ev.getChild());
                    }
                });
            }
        }

        /** Install a ContainerListener on this panel so dynamic children are covered. */
        private void installContainerListener() {
            addContainerListener(new java.awt.event.ContainerAdapter() {
                @Override
                public void componentAdded(java.awt.event.ContainerEvent e) {
                    attachWheel(e.getChild());
                }
            });
        }

        /** After ownerScrollPane is set, attach wheel to existing children. */
        public void attachWheelToAll() {
            addMouseWheelListener(wheelForwarder); // the panel itself
            for (Component child : getComponents()) {
                attachWheel(child);
            }
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 20; // ~1 line; touchpad generates many small events so keep low
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return visibleRect.height > 0 ? visibleRect.height - 40 : 200;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true; // Always fill viewport width; enables vertical scroll
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false; // Allow content to exceed viewport height (enables scroll)
        }
    }

    // === Modern Scrollbar UI ===
    public static class ModernScrollBarUI extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = new Color(0x8E, 0x76, 0xB8); // High contrast, visible violet-lavender
            this.trackColor = new Color(0xEE, 0xE8, 0xF6); // Subtle track
        }

        @Override
        public Dimension getPreferredSize(JComponent c) {
            return new Dimension(12, super.getPreferredSize(c).height);
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private JButton createZeroButton() {
            JButton btn = new JButton();
            btn.setPreferredSize(new Dimension(0, 0));
            btn.setMinimumSize(new Dimension(0, 0));
            btn.setMaximumSize(new Dimension(0, 0));
            return btn;
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) return;
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            Color cThumb = isDragging ? COLOR_PINK : (isThumbRollover() ? COLOR_VIOLET : new Color(0x8E, 0x76, 0xB8));
            g2.setColor(cThumb);
            g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, thumbBounds.width - 4, thumbBounds.height - 4, 8, 8);
            g2.dispose();
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(new Color(0xF2, 0xED, 0xF8));
            g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
            g2.dispose();
        }
    }

    // === Modern ScrollPane Factory Helper ===
    /**
     * Creates a fully configured modern JScrollPane.
     *
     * Touchpad two-finger scrolling works because:
     *  1. setWheelScrollingEnabled(true) ÃƒÂ¢Ã¢â€šÂ¬Ã¢â‚¬Â Swing's default wheel handler is active.
     *  2. If the view is a ScrollablePanel, we link it back to this scroll pane so its
     *     per-child wheel forwarder can re-dispatch events correctly even when the
     *     cursor is over a nested button, label or card that would otherwise eat the event.
     *  3. unitIncrement is kept small (20px) so touchpad micro-events feel smooth.
     */
    public static JScrollPane createModernScrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null);
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);

        // --- Scrollbar styling ---
        JScrollBar vsb = sp.getVerticalScrollBar();
        vsb.setUI(new ModernScrollBarUI());
        vsb.setUnitIncrement(20);    // small ÃƒÂ¢Ã¢â‚¬Â Ã¢â‚¬â„¢ smoother touchpad feel
        vsb.setBlockIncrement(200);
        vsb.setOpaque(false);

        JScrollBar hsb = sp.getHorizontalScrollBar();
        hsb.setUI(new ModernScrollBarUI());
        hsb.setUnitIncrement(20);
        hsb.setBlockIncrement(200);
        hsb.setOpaque(false);

        // Keep Swing's native wheel handler; it already handles precision/touchpad events.
        sp.setWheelScrollingEnabled(true);

        // If the view is our ScrollablePanel, link it so child-wheel events propagate.
        if (view instanceof ScrollablePanel) {
            ScrollablePanel panel = (ScrollablePanel) view;
            panel.setOwnerScrollPane(sp);
            panel.attachWheelToAll();
        }

        // Also add a catch-all forwarder on the viewport itself (handles gaps / padding areas).
        sp.getViewport().addMouseWheelListener(e -> sp.dispatchEvent(
            new MouseWheelEvent(sp, e.getID(), e.getWhen(), e.getModifiersEx(),
                e.getX(), e.getY(), e.getClickCount(), e.isPopupTrigger(),
                e.getScrollType(), e.getScrollAmount(), e.getWheelRotation())
        ));

        return sp;
    }

    /**
     * Makes an inner JScrollPane (e.g. a table or textarea inside a card) forward
     * its MouseWheelEvents to the given outer JScrollPane when the inner content
     * has reached its top or bottom, or simply always (pass forwardAlways=true).
     *
     * Usage in screens:
     *   UIComponents.linkInnerScrollPane(innerTableScrollPane, outerScrollPane);
     */
    public static void linkInnerScrollPane(JScrollPane inner, JScrollPane outer) {
        inner.addMouseWheelListener(e -> {
            JScrollBar vsb = inner.getVerticalScrollBar();
            boolean atTop    = vsb.getValue() == vsb.getMinimum();
            boolean atBottom = vsb.getValue() >= vsb.getMaximum() - vsb.getVisibleAmount();

            // Forward to outer scroll pane when inner is at a boundary (natural feel)
            // or when SHIFT is held (users expect that to scroll outer)
            if (atTop || atBottom || e.isShiftDown()) {
                outer.dispatchEvent(new MouseWheelEvent(
                    outer, e.getID(), e.getWhen(), e.getModifiersEx(),
                    e.getX(), e.getY(), e.getClickCount(), e.isPopupTrigger(),
                    e.getScrollType(), e.getScrollAmount(), e.getWheelRotation()
                ));
                e.consume();
            }
            // else: let inner scroll pane handle it normally
        });
    }

    // === Vector Icons (Pure Java Graphics2D) ===
    public static class VectorIcon {
        public static void draw(Graphics2D g2, String type, int x, int y, int size, Color color) {
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            float scale = size / 24.0f;
            AffineTransform old = g2.getTransform();
            g2.translate(x, y);
            g2.scale(scale, scale);

            switch (type.toLowerCase()) {
                case "calendar":
                    // Calendar frame
                    g2.drawRoundRect(3, 4, 18, 17, 3, 3);
                    g2.drawLine(3, 9, 21, 9);
                    g2.drawLine(8, 2, 8, 6);
                    g2.drawLine(16, 2, 16, 6);
                    // Dots
                    g2.fillRect(7, 12, 2, 2);
                    g2.fillRect(11, 12, 2, 2);
                    g2.fillRect(15, 12, 2, 2);
                    g2.fillRect(7, 16, 2, 2);
                    g2.fillRect(11, 16, 2, 2);
                    break;

                case "clock":
                    g2.drawOval(3, 3, 18, 18);
                    g2.drawLine(12, 7, 12, 12);
                    g2.drawLine(12, 12, 16, 14);
                    break;

                case "map_pin":
                    // Pin head
                    g2.drawOval(6, 3, 12, 12);
                    // Pin point
                    g2.drawLine(6, 11, 12, 21);
                    g2.drawLine(18, 11, 12, 21);
                    g2.fillOval(10, 7, 4, 4);
                    break;

                case "user":
                    g2.drawOval(8, 4, 8, 8);
                    g2.drawArc(4, 14, 16, 12, 0, 180);
                    break;

                case "users":
                    g2.drawOval(6, 4, 6, 6);
                    g2.drawArc(2, 12, 14, 10, 0, 180);
                    g2.drawOval(14, 6, 5, 5);
                    g2.drawArc(11, 13, 11, 9, 0, 180);
                    break;

                case "ticket":
                    g2.drawRoundRect(3, 6, 18, 12, 4, 4);
                    g2.drawLine(9, 6, 9, 18);
                    g2.drawLine(13, 10, 17, 10);
                    g2.drawLine(13, 14, 17, 14);
                    break;

                case "search":
                    g2.drawOval(4, 4, 12, 12);
                    g2.drawLine(13, 13, 20, 20);
                    break;

                case "trophy":
                    g2.drawArc(5, 4, 14, 10, 180, 180);
                    g2.drawLine(5, 4, 19, 4);
                    g2.drawArc(2, 5, 5, 6, 90, 180);
                    g2.drawArc(17, 5, 5, 6, 270, 180);
                    g2.drawLine(12, 14, 12, 18);
                    g2.drawLine(8, 18, 16, 18);
                    break;

                case "check":
                    g2.drawLine(4, 12, 9, 17);
                    g2.drawLine(9, 17, 20, 6);
                    break;

                case "star":
                    // 5-pointed star
                    int[] xPoints = {12, 15, 22, 16, 19, 12, 5, 8, 2, 9};
                    int[] yPoints = {2, 9, 9, 14, 21, 17, 21, 14, 9, 9};
                    g2.fillPolygon(xPoints, yPoints, 10);
                    break;

                case "plus":
                    g2.drawLine(12, 5, 12, 19);
                    g2.drawLine(5, 12, 19, 12);
                    break;

                case "trash":
                    g2.drawLine(4, 6, 20, 6);
                    g2.drawRoundRect(6, 6, 12, 14, 2, 2);
                    g2.drawLine(10, 9, 10, 17);
                    g2.drawLine(14, 9, 14, 17);
                    g2.drawLine(9, 4, 15, 4);
                    break;

                case "edit":
                    g2.drawLine(14, 4, 20, 10);
                    g2.drawLine(5, 19, 14, 4);
                    g2.drawLine(5, 19, 10, 19);
                    g2.drawLine(10, 19, 20, 10);
                    break;

                case "logout":
                    g2.drawArc(6, 4, 12, 16, 90, 270);
                    g2.drawLine(12, 2, 12, 12);
                    break;

                case "info":
                    g2.drawOval(3, 3, 18, 18);
                    g2.fillOval(11, 7, 2, 2);
                    g2.drawLine(12, 11, 12, 17);
                    break;

                case "filter":
                    int[] fx = {4, 20, 14, 14, 10, 10};
                    int[] fy = {5, 5, 12, 19, 17, 12};
                    g2.drawPolygon(fx, fy, 6);
                    break;

                case "college":
                    // Graduation cap / college building
                    int[] cx = {12, 2, 12, 22};
                    int[] cy = {4, 10, 16, 10};
                    g2.fillPolygon(cx, cy, 4);
                    g2.drawLine(22, 10, 22, 17);
                    g2.drawArc(7, 13, 10, 6, 0, -180);
                    break;

                default:
                    g2.drawOval(4, 4, 16, 16);
                    g2.drawLine(12, 8, 12, 16);
                    break;
            }

            g2.setTransform(old);
        }
    }

    // === Custom College Crest / Emblem Component ===
    public static class CollegeCrest extends JPanel {
        private int crestSize = 64;

        public CollegeCrest(int size) {
            this.crestSize = size;
            setPreferredSize(new Dimension(size, size));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            applyQualityHints(g2);

            int w = getWidth();
            int h = getHeight();

            // Background shield with dual gradient
            GradientPaint gp = new GradientPaint(0, 0, COLOR_DEEP_PURPLE, w, h, COLOR_VIOLET);
            g2.setPaint(gp);

            // Draw Shield Shape
            GeneralPath path = new GeneralPath();
            path.moveTo(w * 0.15, h * 0.15);
            path.lineTo(w * 0.85, h * 0.15);
            path.quadTo(w * 0.85, h * 0.65, w * 0.5, h * 0.92);
            path.quadTo(w * 0.15, h * 0.65, w * 0.15, h * 0.15);
            path.closePath();

            // Shadow
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fill(path);

            g2.setPaint(gp);
            g2.fill(path);

            // Gold Shield Border
            g2.setColor(COLOR_GOLD);
            g2.setStroke(new BasicStroke(2.5f));
            g2.draw(path);

            // Inner Gold Graduation Cap
            int capY = (int)(h * 0.28);
            VectorIcon.draw(g2, "college", (int)(w * 0.22), capY, (int)(w * 0.56), COLOR_GOLD);

            // Laurel Star at bottom
            VectorIcon.draw(g2, "star", (int)(w * 0.40), (int)(h * 0.68), (int)(w * 0.20), COLOR_PINK);

            g2.dispose();
        }
    }

    // === Modern Dialog / Popup Helper ===
    public static class ModernDialog {
        public static void showSuccess(Component parent, String title, String message) {
            showCustomMessage(parent, title, message, COLOR_SUCCESS, "check");
        }

        public static void showError(Component parent, String title, String message) {
            showCustomMessage(parent, title, message, COLOR_DANGER, "info");
        }

        public static void showInfo(Component parent, String title, String message) {
            showCustomMessage(parent, title, message, COLOR_VIOLET, "info");
        }

        public static boolean showConfirm(Component parent, String title, String message) {
            final JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(parent), title, Dialog.ModalityType.APPLICATION_MODAL);
            dialog.setUndecorated(true);
            dialog.getRootPane().setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));

            JPanel content = new ModernCard(20);
            content.setLayout(new BorderLayout(16, 16));
            content.setBackground(Color.WHITE);

            // Header with Icon
            JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
            top.setOpaque(false);

            JPanel iconP = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    applyQualityHints(g2);
                    g2.setColor(new Color(COLOR_GOLD.getRed(), COLOR_GOLD.getGreen(), COLOR_GOLD.getBlue(), 35));
                    g2.fillOval(0, 0, 40, 40);
                    VectorIcon.draw(g2, "info", 10, 10, 20, COLOR_GOLD);
                    g2.dispose();
                }
            };
            iconP.setOpaque(false);
            iconP.setPreferredSize(new Dimension(40, 40));

            JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 4));
            titlePanel.setOpaque(false);
            JLabel tLbl = new JLabel(title);
            tLbl.setFont(fontSubtitle());
            tLbl.setForeground(COLOR_TEXT_PRIMARY);

            JLabel mLbl = new JLabel("<html><body style='width: 280px;'>" + message + "</body></html>");
            mLbl.setFont(fontBody());
            mLbl.setForeground(COLOR_TEXT_SECONDARY);

            titlePanel.add(tLbl);
            titlePanel.add(mLbl);

            top.add(iconP);
            top.add(titlePanel);

            // Buttons
            final boolean[] result = {false};
            JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            bottom.setOpaque(false);

            OutlineButton cancelBtn = new OutlineButton("Cancel", COLOR_TEXT_MUTED);
            cancelBtn.addActionListener(e -> {
                result[0] = false;
                dialog.dispose();
            });

            GradientButton okBtn = new GradientButton("Confirm Action", COLOR_DEEP_PURPLE, COLOR_VIOLET);
            okBtn.addActionListener(e -> {
                result[0] = true;
                dialog.dispose();
            });

            bottom.add(cancelBtn);
            bottom.add(okBtn);

            content.add(top, BorderLayout.CENTER);
            content.add(bottom, BorderLayout.SOUTH);

            dialog.setContentPane(content);
            dialog.pack();
            dialog.setLocationRelativeTo(parent);
            dialog.setVisible(true);

            return result[0];
        }

        private static void showCustomMessage(Component parent, String title, String message, Color color, String icon) {
            final JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(parent), title, Dialog.ModalityType.APPLICATION_MODAL);
            dialog.setUndecorated(true);
            dialog.getRootPane().setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));

            ModernCard content = new ModernCard(20);
            content.setLayout(new BorderLayout(16, 16));
            content.setCardBackground(Color.WHITE);

            JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
            top.setOpaque(false);

            JPanel iconP = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    applyQualityHints(g2);
                    g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 35));
                    g2.fillOval(0, 0, 44, 44);
                    VectorIcon.draw(g2, icon, 12, 12, 20, color);
                    g2.dispose();
                }
            };
            iconP.setOpaque(false);
            iconP.setPreferredSize(new Dimension(44, 44));

            JPanel textP = new JPanel(new GridLayout(2, 1, 0, 4));
            textP.setOpaque(false);

            JLabel tLbl = new JLabel(title);
            tLbl.setFont(fontSubtitle());
            tLbl.setForeground(COLOR_TEXT_PRIMARY);

            JLabel mLbl = new JLabel("<html><body style='width: 300px;'>" + message + "</body></html>");
            mLbl.setFont(fontBody());
            mLbl.setForeground(COLOR_TEXT_SECONDARY);

            textP.add(tLbl);
            textP.add(mLbl);

            top.add(iconP);
            top.add(textP);

            JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            bottom.setOpaque(false);

            GradientButton okBtn = new GradientButton("OK, Got it", color, color.darker());
            okBtn.addActionListener(e -> dialog.dispose());
            bottom.add(okBtn);

            content.add(top, BorderLayout.CENTER);
            content.add(bottom, BorderLayout.SOUTH);

            dialog.setContentPane(content);
            dialog.pack();
            dialog.setLocationRelativeTo(parent);
            dialog.setVisible(true);
        }
    }
}

// === Merged from Main.java ===
/**
 * Main application entry point for College Event Management System.
 * Sets high-DPI scaling, antialiasing flags, modern system look-and-feel,
 * and launches the MainFrame.
 */
public class CEMS {
    public static void main(String[] args) {
        // Enable high-DPI scaling and font smoothing
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> {
            try {
                // Use system look and feel for native window decorations, or cross-platform
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Fallback gracefully
            }

            // Launch Main Frame
            MainFrame app = new MainFrame();
            app.setVisible(true);
        });
    }
}
