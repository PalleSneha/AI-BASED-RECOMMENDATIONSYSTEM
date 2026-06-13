import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * CareerMind AI - Your Personal AI Career Mentor
 * A clean, colorful, full-featured career recommendation platform 
 * built inside a single file for instant execution.
 */
public class CareerMindAI extends JFrame {

    // Global Session State
    private static final String CURRENT_USER_NAME = "Krishna";
    private static final int LEARNING_STREAK = 12;
    private static final List<String> USER_SKILLS = new ArrayList<>(Arrays.asList("Java", "SQL", "HTML", "OOP Concepts"));

    // App Navigation Layout 
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainCardsPanel = new JPanel(cardLayout);
    
    // Dynamic Interactive Panels
    private JPanel roadmapPanel;
    private JPanel gapAnalysisPanel;

    // Vibrant SaaS Color Palette
    private static final Color COLOR_BG_DARK    = new Color(15, 23, 42);    // Slate 900
    private static final Color COLOR_SIDEBAR   = new Color(30, 41, 59);    // Slate 800
    private static final Color COLOR_CANVAS    = new Color(241, 245, 249); // Slate 100
    private static final Color COLOR_INDIGO    = new Color(79, 70, 229);   // Tech Indigo
    private static final Color COLOR_EMERALD   = new Color(16, 185, 129);  // Clean Green
    private static final Color COLOR_AMBER     = new Color(245, 158, 11);  // Warning Orange
    private static final Color COLOR_CRIMSON   = new Color(239, 68, 68);   // Soft Red

    public CareerMindAI() {
        setTitle("CareerMind AI — Your Personal AI Career Mentor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);

        // Core App Window Initialization
        buildLoginScreen();
        buildDashboardScreen();

        add(mainCardsPanel);
        cardLayout.show(mainCardsPanel, "LOGIN_VIEW");
    }

    /**
     * SCREEN 1: Premium SaaS Login Gated Screen
     */
    private void buildLoginScreen() {
        JPanel loginPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gradient = new GradientPaint(0, 0, COLOR_BG_DARK, getWidth(), getHeight(), COLOR_SIDEBAR);
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };

        JPanel centerCard = new JPanel();
        centerCard.setBackground(Color.WHITE);
        centerCard.setLayout(new BoxLayout(centerCard, BoxLayout.Y_AXIS));
        centerCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                new EmptyBorder(40, 40, 40, 40)
        ));
        centerCard.setPreferredSize(new Dimension(420, 460));

        // Header Elements
        JLabel logoLabel = new JLabel("🧠 CareerMind AI");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logoLabel.setForeground(COLOR_INDIGO);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Your Personal AI Career Mentor");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(100, 116, 139));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Input Fields
        JTextField emailField = new JTextField("krishna@careermind.ai", 20);
        emailField.setMaximumSize(new Dimension(340, 40));
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JPasswordField passField = new JPasswordField("password123", 20);
        passField.setMaximumSize(new Dimension(340, 40));
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Premium Rounded Login Button
        JButton actionBtn = new JButton("Launch AI Workspace");
        actionBtn.setMaximumSize(new Dimension(340, 45));
        actionBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        actionBtn.setBackground(COLOR_INDIGO);
        actionBtn.setForeground(Color.WHITE);
        actionBtn.setFocusPainted(false);
        actionBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Assemble Login Card
        centerCard.add(logoLabel);
        centerCard.add(Box.createVerticalStrut(8)); 
        centerCard.add(subLabel);
        centerCard.add(Box.createVerticalStrut(35));
        
        JLabel el = new JLabel("Email Address:"); el.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerCard.add(el); centerCard.add(Box.createVerticalStrut(6));
        centerCard.add(emailField); centerCard.add(Box.createVerticalStrut(20));
        
        JLabel pl = new JLabel("Password:"); pl.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerCard.add(pl); centerCard.add(Box.createVerticalStrut(6));
        centerCard.add(passField); centerCard.add(Box.createVerticalStrut(30));
        centerCard.add(actionBtn);

        loginPanel.add(centerCard);
        mainCardsPanel.add(loginPanel, "LOGIN_VIEW");

        // Auth Navigation Action Trigger
        actionBtn.addActionListener(e -> cardLayout.show(mainCardsPanel, "DASHBOARD_VIEW"));
    }

    /**
     * SCREEN 2: Modern SaaS Multitasking Dashboard View
     */
    private void buildDashboardScreen() {
        JPanel dashboardMain = new JPanel(new BorderLayout());

        // --- SIDEBAR MODULE ---
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, COLOR_BG_DARK, 0, getHeight(), COLOR_SIDEBAR));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(260, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 24, 30, 24));

        JLabel logo = new JLabel("🧠 CareerMind AI");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        
        JLabel userBadge = new JLabel("👤 Welcome, " + CURRENT_USER_NAME);
        userBadge.setForeground(Color.WHITE);
        userBadge.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JLabel streakBadge = new JLabel("🔥 Learning Streak: " + LEARNING_STREAK + " Days");
        streakBadge.setForeground(COLOR_AMBER);
        streakBadge.setFont(new Font("Segoe UI", Font.BOLD, 13));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));
        sidebar.add(userBadge);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(streakBadge);

        dashboardMain.add(sidebar, BorderLayout.WEST);

        // --- MAIN PLATFORM CANVAS CONTENT ---
        JPanel canvas = new JPanel(new BorderLayout());
        canvas.setBackground(COLOR_CANVAS);
        canvas.setBorder(new EmptyBorder(24, 24, 24, 24));

        // 1. Top Metrics Grid Bar
        JPanel metricGrid = new JPanel(new GridLayout(1, 3, 20, 0));
        metricGrid.setOpaque(false);
        metricGrid.add(new ColorfulMetricCard("Skill Core Strength", USER_SKILLS.size() + " Active", "Verified Frameworks", COLOR_EMERALD));
        metricGrid.add(new ColorfulMetricCard("AI Algorithm Mode", "Hybrid Matrix", "Real-Time Vector Match", COLOR_INDIGO));
        metricGrid.add(new ColorfulMetricCard("System Placement Status", "High Demand", "Q3 Market Alignment", COLOR_AMBER));
        canvas.add(metricGrid, BorderLayout.NORTH);

        // 2. Twin Splitting Operations Panel Layout Area
        JPanel processingGrid = new JPanel(new GridLayout(1, 2, 24, 0));
        processingGrid.setOpaque(false);
        processingGrid.setBorder(new EmptyBorder(24, 0, 0, 0));

        // Left Interactive Selection Column Panel
        JPanel leftColumn = new JPanel(new BorderLayout());
        leftColumn.setBackground(Color.WHITE);
        leftColumn.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel listTitle = new JLabel("Select Target Career Track to Analyze");
        listTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        listTitle.setForeground(COLOR_BG_DARK);
        leftColumn.add(listTitle, BorderLayout.NORTH);

        // Populate Mock SaaS Target Careers List
        DefaultListModel<String> listModel = new DefaultListModel<>();
        listModel.addElement("🚀 AI Engineer");
        listModel.addElement("💻 Full-Stack Software Engineer");
        listModel.addElement("☁️ Cloud Architect");
        listModel.addElement("🛡️ Cybersecurity Analyst");

        JList<String> careerJList = new JList<>(listModel);
        careerJList.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        careerJList.setSelectionBackground(new Color(238, 242, 255));
        careerJList.setSelectionForeground(COLOR_INDIGO);
        careerJList.setFixedCellHeight(50);
        careerJList.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        leftColumn.add(new JScrollPane(careerJList), BorderLayout.CENTER);
        processingGrid.add(leftColumn);

        // Right Display Outputs Insights Panel Module
        JPanel rightColumn = new JPanel(new GridLayout(2, 1, 0, 20));
        rightColumn.setOpaque(false);

        // Sub-Card A: Skill Readiness Gap Analyzer UI Frame
        JPanel gapCard = new JPanel(new BorderLayout());
        gapCard.setBackground(Color.WHITE);
        gapCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        JLabel gapTitle = new JLabel("AI Skill Gap Profile Readiness");
        gapTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        gapCard.add(gapTitle, BorderLayout.NORTH);

        gapAnalysisPanel = new JPanel();
        gapAnalysisPanel.setLayout(new BoxLayout(gapAnalysisPanel, BoxLayout.Y_AXIS));
        gapAnalysisPanel.setBackground(Color.WHITE);
        gapCard.add(gapAnalysisPanel, BorderLayout.CENTER);
        rightColumn.add(gapCard);

        // Sub-Card B: 30-60-90 Day Dynamic Action Plan Generator Module Frame
        JPanel roadmapCard = new JPanel(new BorderLayout());
        roadmapCard.setBackground(Color.WHITE);
        roadmapCard.setBorder(new EmptyBorder(20, 20, 20, 20));
        JLabel roadTitle = new JLabel("Custom AI 30-60-90 Day Roadmap");
        roadTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        roadmapCard.add(roadTitle, BorderLayout.NORTH);

        roadmapPanel = new JPanel();
        roadmapPanel.setLayout(new BoxLayout(roadmapPanel, BoxLayout.Y_AXIS));
        roadmapPanel.setBackground(Color.WHITE);
        roadmapCard.add(roadmapPanel, BorderLayout.CENTER);
        rightColumn.add(roadmapCard);

        processingGrid.add(rightColumn);
        canvas.add(processingGrid, BorderLayout.CENTER);
        dashboardMain.add(canvas, BorderLayout.CENTER);

        // Interactive Selection Listener System Linking State
        careerJList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                triggerAIAnalysisEngine(careerJList.getSelectedValue());
            }
        });

        // Initialize Default Initial List Focus State
        careerJList.setSelectedIndex(0);

        mainCardsPanel.add(dashboardMain, "DASHBOARD_VIEW");
    }

    /**
     * CORE AI ENGINE: Simulates Vector Math & Content-Based Filtering
     */
    private void triggerAIAnalysisEngine(String careerTitle) {
        gapAnalysisPanel.removeAll();
        roadmapPanel.removeAll();

        List<String> requiredSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        // Generate Target Vectors based on selection metrics
        if (careerTitle.contains("AI Engineer")) {
            requiredSkills.addAll(Arrays.asList("Python", "PyTorch", "SQL", "Vector Embeddings"));
        } else if (careerTitle.contains("Full-Stack")) {
            requiredSkills.addAll(Arrays.asList("Java", "SQL", "OOP Concepts", "Spring Boot", "React"));
        } else if (careerTitle.contains("Cloud")) {
            requiredSkills.addAll(Arrays.asList("AWS", "Linux", "Docker", "Kubernetes"));
        } else {
            requiredSkills.addAll(Arrays.asList("Linux", "Networking", "Penetration Testing", "Python"));
        }

        // Vector Intersection Check Match Logic
        for (String skill : requiredSkills) {
            if (!USER_SKILLS.contains(skill)) {
                missingSkills.add(skill);
            }
        }

        // Calculate Score Percentage Parameters
        double matchPercent = ((double)(requiredSkills.size() - missingSkills.size()) / requiredSkills.size()) * 100;

        // Render Dynamic UI Layout Changes: Skill Gap Panels
        JLabel progressLabel = new JLabel("Match Compatibility Score: " + String.format("%.1f", matchPercent) + "%");
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        progressLabel.setBorder(new EmptyBorder(10, 0, 5, 0));
        gapAnalysisPanel.add(progressLabel);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue((int) matchPercent);
        bar.setForeground(matchPercent > 50 ? COLOR_EMERALD : COLOR_AMBER);
        bar.setBackground(new Color(241, 245, 249));
        bar.setPreferredSize(new Dimension(300, 15));
        gapAnalysisPanel.add(bar);

        JPanel badges = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 10));
        badges.setBackground(Color.WHITE);
        badges.add(new JLabel("Missing Core Tech:"));
        if (missingSkills.isEmpty()) {
            JLabel badge = new JLabel(" Profile Perfect Match! ");
            badge.setOpaque(true); badge.setBackground(new Color(209, 250, 229)); badge.setForeground(COLOR_EMERALD);
            badges.add(badge);
        } else {
            for (String ms : missingSkills) {
                JLabel badge = new JLabel(" " + ms + " ");
                badge.setOpaque(true); badge.setBackground(new Color(254, 226, 226)); badge.setForeground(COLOR_CRIMSON);
                badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
                badges.add(badge);
            }
        }
        gapAnalysisPanel.add(badges);

        // Render Dynamic UI Layout Changes: 30-60-90 Day Milestones Plan
        String step1 = !missingSkills.isEmpty() ? missingSkills.get(0) : "Advanced System Optimizations";
        String step2 = missingSkills.size() > 1 ? missingSkills.get(1) : "Enterprise Capstone Production Frameworks";
        
        roadmapPanel.add(createRoadmapRow("⏱️ Day 1-30 [FOUNDATION]: Build Core concepts in: " + step1));
        roadmapPanel.add(createRoadmapRow("⚙️ Day 31-60 [PRACTICE]: Design operational portfolio environments around: " + step2));
        roadmapPanel.add(createRoadmapRow("🚀 Day 61-90 [MASTERY]: Run mock testing interviews and deploy final projects."));

        gapAnalysisPanel.revalidate(); gapAnalysisPanel.repaint();
        roadmapPanel.revalidate(); roadmapPanel.repaint();
    }

    private JPanel createRoadmapRow(String text) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(Color.WHITE);
        row.setBorder(new EmptyBorder(6, 0, 6, 0));
        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textLabel.setForeground(new Color(51, 65, 85));
        row.add(textLabel, BorderLayout.CENTER);
        return row;
    }

    /**
     * High Fidelity Graphic Custom Component for Dashboard Metrics Cards
     */
    private static class ColorfulMetricCard extends JPanel {
        private final String valStr;
        private final String subStr;
        private final Color paintAccent;

        public ColorfulMetricCard(String title, String val, String sub, Color accent) {
            this.valStr = val;
            this.subStr = sub;
            this.paintAccent = accent;

            setLayout(new BorderLayout());
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(260, 110));
            setBorder(new EmptyBorder(14, 18, 14, 18));

            JLabel titleLabel = new JLabel(title.toUpperCase());
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            titleLabel.setForeground(new Color(148, 163, 184));
            add(titleLabel, BorderLayout.NORTH);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Render Premium Smooth Rounded Card Borders
            g2.setColor(getBackground());
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
            
            // Graphic Card Top Accent Line Strip
            g2.setColor(paintAccent);
            g2.fillRect(0, 0, getWidth(), 5);

            // Render Anti-Aliased High Contrast Typography Details
            g2.setColor(COLOR_BG_DARK);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 24));
            g2.drawString(valStr, 18, 54);

            g2.setColor(new Color(100, 116, 139));
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            g2.drawString(subStr, 18, 80);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CareerMindAI().setVisible(true));
    }
}