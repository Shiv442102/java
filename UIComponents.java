import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * UIComponents: Central modern UI toolkit providing colors, typography,
 * custom-painted buttons, cards, text fields, scrollbars, and Graphics2D vector icons.
 */
public class UIComponents {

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

        /** The JScrollPane that owns this panel Ã¢â‚¬â€ set by createModernScrollPane(). */
        private JScrollPane ownerScrollPane = null;

        /** Reusable wheel forwarder Ã¢â‚¬â€ installed on every descendant. */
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
     *  1. setWheelScrollingEnabled(true) Ã¢â‚¬â€ Swing's default wheel handler is active.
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
        vsb.setUnitIncrement(20);    // small Ã¢â€ â€™ smoother touchpad feel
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
                e.getScrollType(), e.getScrollAmount(),
                e.getWheelRotation(), e.getPreciseWheelRotation())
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
                    e.getScrollType(), e.getScrollAmount(),
                    e.getWheelRotation(), e.getPreciseWheelRotation()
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
