
package com.mycompany.bucketsortvisualizer;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Random;

public class VisualizerGUI extends JFrame {

    // ==========================================
    // COLOUR THEME
    // ==========================================

    private final Color NAVY = new Color(28, 45, 75);
    private final Color BLUE = new Color(65, 125, 195);
    private final Color BLUE_HOVER = new Color(48, 105, 175);
    private final Color LIGHT_BLUE = new Color(235, 243, 252);
    private final Color ORANGE = new Color(245, 159, 66);
    private final Color BACKGROUND = new Color(247, 249, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(55, 65, 80);
    private final Color MUTED = new Color(130, 140, 155);
    private final Color BORDER = new Color(225, 231, 239);
    private final Color RED = new Color(190, 70, 70);

    // ==========================================
    // VARIABLES
    // ==========================================

    private List<Step> steps;
    private int currentStepIndex = 0;

    private Timer timer;

    private JLabel phaseLabel;
    private JLabel descriptionLabel;
    private JLabel stepLabel;
    private JLabel progressLabel;

    private JProgressBar progressBar;

    private JButton playButton;
    private JButton pauseButton;
    private JButton forwardButton;
    private JButton backwardButton;

    private JSlider speedSlider;

    private VisualizationPanel visualizationPanel;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public VisualizerGUI() {

        setTitle("Bucket Sort Visualizer");

        setSize(1200, 820);

        setMinimumSize(new Dimension(1050, 720));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        initializeInterface();
    }

    // ==========================================
    // INITIALIZE INTERFACE
    // ==========================================

    private void initializeInterface() {

        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(WHITE);

        header.setBorder(
                new CompoundBorder(
                        new MatteBorder(0, 0, 1, 0, BORDER),
                        new EmptyBorder(15, 25, 15, 25)
                )
        );

        JPanel titlePanel = new JPanel();

        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        titlePanel.setBackground(WHITE);

        JLabel title = new JLabel("Bucket Sort Visualizer");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Interactive Algorithm Demonstration"
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        subtitle.setForeground(MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel badge = new JLabel("JAVA  |  BUCKET SORT");

        badge.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        badge.setForeground(BLUE);
        badge.setBackground(LIGHT_BLUE);
        badge.setOpaque(true);

        badge.setBorder(
                new EmptyBorder(9, 14, 9, 14)
        );

        header.add(badge, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // CENTER
        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));

        centerPanel.setBackground(BACKGROUND);

        centerPanel.setBorder(
                new EmptyBorder(15, 20, 10, 20)
        );

        centerPanel.add(
                createStatusCard(),
                BorderLayout.NORTH
        );

        visualizationPanel = new VisualizationPanel();

        centerPanel.add(
                visualizationPanel,
                BorderLayout.CENTER
        );

        add(centerPanel, BorderLayout.CENTER);

        // BOTTOM
        add(
                createControlPanel(),
                BorderLayout.SOUTH
        );

        // TIMER
        timer = new Timer(600, e -> moveForward());

        speedSlider.addChangeListener(e -> {
            timer.setDelay(speedSlider.getValue());
        });

        setControlsEnabled(false);
    }

    // ==========================================
    // STATUS CARD
    // ==========================================

    private JPanel createStatusCard() {

        JPanel card = new JPanel(new BorderLayout(15, 8));

        card.setBackground(WHITE);

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(12, 18, 12, 18)
                )
        );

        JPanel left = new JPanel();

        left.setLayout(
                new BoxLayout(left, BoxLayout.Y_AXIS)
        );

        left.setBackground(WHITE);

        phaseLabel = new JLabel("WAITING FOR INPUT");

        phaseLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        phaseLabel.setForeground(BLUE);

        descriptionLabel = new JLabel(
                "Click New Input to begin."
        );

        descriptionLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        descriptionLabel.setForeground(TEXT);

        left.add(phaseLabel);
        left.add(Box.createVerticalStrut(5));
        left.add(descriptionLabel);

        JPanel right = new JPanel();

        right.setLayout(
                new BoxLayout(right, BoxLayout.Y_AXIS)
        );

        right.setBackground(WHITE);

        stepLabel = new JLabel("Step: 0 / 0");

        stepLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        stepLabel.setForeground(NAVY);

        progressBar = new JProgressBar(0, 100);

        progressBar.setValue(0);

        progressBar.setPreferredSize(
                new Dimension(160, 8)
        );

        progressBar.setMaximumSize(
                new Dimension(160, 8)
        );

        progressBar.setForeground(BLUE);
        progressBar.setBackground(LIGHT_BLUE);
        progressBar.setBorderPainted(false);

        progressLabel = new JLabel("0%");

        progressLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );

        progressLabel.setForeground(MUTED);

        JPanel progressInfo = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 5, 0)
        );

        progressInfo.setBackground(WHITE);

        progressInfo.add(progressBar);
        progressInfo.add(progressLabel);

        right.add(stepLabel);
        right.add(Box.createVerticalStrut(7));
        right.add(progressInfo);

        card.add(left, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        return card;
    }

    // ==========================================
    // CONTROL PANEL
    // ==========================================

    private JPanel createControlPanel() {

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 8)
        );

        mainPanel.setBackground(WHITE);

        mainPanel.setBorder(
                new CompoundBorder(
                        new MatteBorder(1, 0, 0, 0, BORDER),
                        new EmptyBorder(12, 20, 12, 20)
                )
        );

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 3)
        );

        buttonPanel.setBackground(WHITE);

        JButton inputButton = createButton(
                "＋  New Input",
                NAVY,
                WHITE,
                NAVY
        );

        backwardButton = createButton(
                "◀  Previous",
                LIGHT_BLUE,
                NAVY,
                BLUE
        );

        playButton = createButton(
                "▶  Play",
                BLUE,
                WHITE,
                BLUE_HOVER
        );

        pauseButton = createButton(
                "Ⅱ  Pause",
                LIGHT_BLUE,
                NAVY,
                BLUE
        );

        forwardButton = createButton(
                "Next  ▶",
                LIGHT_BLUE,
                NAVY,
                BLUE
        );

        inputButton.addActionListener(e -> createInput());

        backwardButton.addActionListener(e -> moveBackward());

        playButton.addActionListener(e -> playAnimation());

        pauseButton.addActionListener(e -> pauseAnimation());

        forwardButton.addActionListener(e -> moveForward());

        buttonPanel.add(inputButton);
        buttonPanel.add(backwardButton);
        buttonPanel.add(playButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(forwardButton);

        JPanel speedPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 2)
        );

        speedPanel.setBackground(WHITE);

        JLabel speedText = new JLabel("Animation Speed");

        speedText.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        speedText.setForeground(TEXT);

        speedSlider = new JSlider(100, 1500, 600);

        speedSlider.setPreferredSize(
                new Dimension(180, 30)
        );

        speedSlider.setBackground(WHITE);

        JLabel slow = new JLabel("Slow");
        JLabel fast = new JLabel("Fast");

        slow.setForeground(MUTED);
        fast.setForeground(MUTED);

        speedPanel.add(speedText);
        speedPanel.add(slow);
        speedPanel.add(speedSlider);
        speedPanel.add(fast);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(speedPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    // ==========================================
    // MODERN BUTTON DESIGN
    // ==========================================

    private JButton createButton(
            String text,
            Color background,
            Color foreground,
            Color hoverColor) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(foreground);
        button.setBackground(background);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                new EmptyBorder(10, 17, 10, 17)
        );

        button.setPreferredSize(
                new Dimension(145, 42)
        );

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {

            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                AbstractButton b = (AbstractButton) c;

                ButtonModel model = b.getModel();

                Color fill = background;

                if (!b.isEnabled()) {

                    fill = new Color(235, 237, 241);

                } else if (model.isPressed()) {

                    fill = hoverColor.darker();

                } else if (model.isRollover()) {

                    fill = hoverColor;
                }

                g2.setColor(fill);

                g2.fillRoundRect(
                        0, 0,
                        c.getWidth(),
                        c.getHeight(),
                        12, 12
                );

                FontMetrics fm = g2.getFontMetrics(
                        b.getFont()
                );

                String label = b.getText();

                int x = (
                        c.getWidth() - fm.stringWidth(label)
                ) / 2;

                int y = (
                        c.getHeight()
                                - fm.getHeight()
                ) / 2 + fm.getAscent();

                g2.setFont(b.getFont());

                if (b.isEnabled()) {
                    g2.setColor(foreground);
                } else {
                    g2.setColor(MUTED);
                }

                g2.drawString(label, x, y);

                g2.dispose();
            }
        });

        return button;
    }

    // ==========================================
    // CUSTOM DIALOG BASE
    // ==========================================

    private JDialog createDialog(
            String title,
            int width,
            int height) {

        JDialog dialog = new JDialog(
                this,
                title,
                true
        );

        dialog.setSize(width, height);

        dialog.setResizable(false);

        dialog.setDefaultCloseOperation(
                JDialog.DISPOSE_ON_CLOSE
        );

        dialog.getContentPane().setBackground(BACKGROUND);

        dialog.setLayout(new BorderLayout());

        dialog.setLocationRelativeTo(this);

        return dialog;
    }

    // ==========================================
    // DIALOG HEADER
    // ==========================================

    private JPanel createDialogHeader(
            String title,
            String subtitle) {

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS)
        );

        header.setBackground(WHITE);

        header.setBorder(
                new CompoundBorder(
                        new MatteBorder(0, 0, 1, 0, BORDER),
                        new EmptyBorder(20, 23, 17, 23)
                )
        );

        JLabel heading = new JLabel(title);

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 21)
        );

        heading.setForeground(NAVY);

        JLabel description = new JLabel(subtitle);

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        description.setForeground(MUTED);

        header.add(heading);
        header.add(Box.createVerticalStrut(5));
        header.add(description);

        return header;
    }

    // ==========================================
    // DIALOG FOOTER
    // ==========================================

    private JPanel createDialogFooter(
            JButton cancel,
            JButton confirm) {

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 9, 0)
        );

        footer.setBackground(WHITE);

        footer.setBorder(
                new EmptyBorder(13, 20, 13, 20)
        );

        footer.add(cancel);
        footer.add(confirm);

        return footer;
    }

    // ==========================================
    // INPUT METHOD SELECTION WINDOW
    // ==========================================

    private int showInputSelection() {

        final int[] result = {-1};

        JDialog dialog = createDialog(
                "Create New Input",
                440,
                350
        );

        dialog.add(
                createDialogHeader(
                        "Create New Input",
                        "Choose how you want to generate your array."
                ),
                BorderLayout.NORTH
        );

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BACKGROUND);

        content.setBorder(
                new EmptyBorder(18, 22, 15, 22)
        );

        JButton customButton = createOptionButton(
                "⌨",
                "Custom Input",
                "Enter your own numbers manually."
        );

        JButton randomButton = createOptionButton(
                "⤨",
                "Random Input",
                "Generate random numbers automatically."
        );

        customButton.addActionListener(e -> {
            result[0] = 0;
            dialog.dispose();
        });

        randomButton.addActionListener(e -> {
            result[0] = 1;
            dialog.dispose();
        });

        content.add(customButton);

        content.add(Box.createVerticalStrut(12));

        content.add(randomButton);

        dialog.add(content, BorderLayout.CENTER);

        dialog.setVisible(true);

        return result[0];
    }

    // ==========================================
    // INPUT OPTION BUTTONS
    // ==========================================

    private JButton createOptionButton(
            String icon,
            String title,
            String description) {

        JButton button = new JButton();

        button.setLayout(
                new BorderLayout(15, 0)
        );

        button.setBackground(WHITE);

        button.setBorder(
                new CompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(15, 17, 15, 17)
                )
        );

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
                new Dimension(380, 83)
        );

        button.setMaximumSize(
                new Dimension(380, 83)
        );

        JLabel iconLabel = new JLabel(icon);

        iconLabel.setFont(
                new Font("Segoe UI Symbol", Font.BOLD, 27)
        );

        iconLabel.setForeground(BLUE);

        JPanel textPanel = new JPanel();

        textPanel.setLayout(
                new BoxLayout(textPanel, BoxLayout.Y_AXIS)
        );

        textPanel.setBackground(WHITE);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        titleLabel.setForeground(NAVY);

        JLabel descLabel = new JLabel(description);

        descLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        descLabel.setForeground(MUTED);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(descLabel);

        button.add(iconLabel, BorderLayout.WEST);
        button.add(textPanel, BorderLayout.CENTER);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setBackground(LIGHT_BLUE);
                textPanel.setBackground(LIGHT_BLUE);
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setBackground(WHITE);
                textPanel.setBackground(WHITE);
            }
        });

        return button;
    }

    // ==========================================
    // CUSTOM INPUT WINDOW
    // ==========================================

    private double[] showCustomInputDialog() {

        final double[][] result = {null};

        JDialog dialog = createDialog(
                "Custom Input",
                480,
                410
        );

        dialog.add(
                createDialogHeader(
                        "Custom Input",
                        "Enter your own numbers for Bucket Sort."
                ),
                BorderLayout.NORTH
        );

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BACKGROUND);

        content.setBorder(
                new EmptyBorder(20, 23, 15, 23)
        );

        JLabel label = new JLabel("Enter Numbers");

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(NAVY);

        JTextArea inputArea = new JTextArea(5, 30);

        inputArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        inputArea.setLineWrap(true);

        inputArea.setWrapStyleWord(true);

        inputArea.setText("29, 15, 42, 10, 65");

        inputArea.setBorder(
                new EmptyBorder(12, 12, 12, 12)
        );

        JScrollPane inputScroll = new JScrollPane(inputArea);

        inputScroll.setBorder(
                new LineBorder(BORDER, 1, true)
        );

        inputScroll.setPreferredSize(
                new Dimension(420, 115)
        );

        inputScroll.setMaximumSize(
                new Dimension(420, 115)
        );

        JLabel hint = new JLabel(
                "Separate each number using a comma."
        );

        hint.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        hint.setForeground(MUTED);

        JLabel limit = new JLabel(
                "Maximum: 100 elements"
        );

        limit.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        limit.setForeground(MUTED);

        content.add(label);
        content.add(Box.createVerticalStrut(10));
        content.add(inputScroll);
        content.add(Box.createVerticalStrut(8));
        content.add(hint);
        content.add(Box.createVerticalStrut(4));
        content.add(limit);

        JButton cancel = createButton(
                "Cancel",
                LIGHT_BLUE,
                NAVY,
                BLUE
        );

        JButton confirm = createButton(
                "Generate Array",
                BLUE,
                WHITE,
                BLUE_HOVER
        );

        cancel.addActionListener(e -> dialog.dispose());

        confirm.addActionListener(e -> {

            try {

                String[] values = inputArea.getText().split(",", -1);

                if (values.length == 0 || values.length > 100) {
                    throw new NumberFormatException();
                }

                double[] array = new double[values.length];

                for (int i = 0; i < values.length; i++) {

                    array[i] = Double.parseDouble(
                            values[i].trim()
                    );

                    if (!Double.isFinite(array[i])) {
                        throw new NumberFormatException();
                    }
                }

                result[0] = array;

                dialog.dispose();

            } catch (NumberFormatException ex) {

                showCustomMessage(
                        dialog,
                        "Invalid Input",
                        "Please enter valid numbers separated by commas."
                );
            }
        });

        dialog.add(content, BorderLayout.CENTER);

        dialog.add(
                createDialogFooter(cancel, confirm),
                BorderLayout.SOUTH
        );

        dialog.getRootPane().setDefaultButton(confirm);

        dialog.setVisible(true);

        return result[0];
    }

    // ==========================================
    // RANDOM INPUT WINDOW
    // ==========================================

    private double[] showRandomInputDialog() {

        final double[][] result = {null};

        JDialog dialog = createDialog(
                "Random Input",
                440,
                330
        );

        dialog.add(
                createDialogHeader(
                        "Random Input",
                        "Generate a random array automatically."
                ),
                BorderLayout.NORTH
        );

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BACKGROUND);

        content.setBorder(
                new EmptyBorder(20, 25, 15, 25)
        );

        JLabel label = new JLabel("Number of Elements");

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(NAVY);

        JSpinner sizeSpinner = new JSpinner(
                new SpinnerNumberModel(10, 1, 100, 1)
        );

        sizeSpinner.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        sizeSpinner.setPreferredSize(
                new Dimension(150, 40)
        );

        sizeSpinner.setMaximumSize(
                new Dimension(390, 40)
        );

        JLabel hint = new JLabel(
                "Choose between 1 and 100 elements."
        );

        hint.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        hint.setForeground(MUTED);

        JLabel range = new JLabel(
                "Generated values: 0 – 99"
        );

        range.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        range.setForeground(MUTED);

        content.add(label);
        content.add(Box.createVerticalStrut(10));
        content.add(sizeSpinner);
        content.add(Box.createVerticalStrut(10));
        content.add(hint);
        content.add(Box.createVerticalStrut(5));
        content.add(range);

        JButton cancel = createButton(
                "Cancel",
                LIGHT_BLUE,
                NAVY,
                BLUE
        );

        JButton confirm = createButton(
                "Generate",
                BLUE,
                WHITE,
                BLUE_HOVER
        );

        cancel.addActionListener(e -> dialog.dispose());

        confirm.addActionListener(e -> {

            int size = (Integer) sizeSpinner.getValue();

            double[] array = new double[size];

            Random random = new Random();

            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(100);
            }

            result[0] = array;

            dialog.dispose();
        });

        dialog.add(content, BorderLayout.CENTER);

        dialog.add(
                createDialogFooter(cancel, confirm),
                BorderLayout.SOUTH
        );

        dialog.getRootPane().setDefaultButton(confirm);

        dialog.setVisible(true);

        return result[0];
    }

    // ==========================================
    // CUSTOM MESSAGE WINDOW
    // ==========================================

    private void showCustomMessage(
            Component parent,
            String title,
            String message) {

        Window owner = SwingUtilities.getWindowAncestor(parent);

        JDialog dialog = new JDialog(
                owner,
                title,
                Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setSize(390, 190);

        dialog.setResizable(false);

        dialog.setLocationRelativeTo(parent);

        dialog.setLayout(new BorderLayout());

        JPanel content = new JPanel(
                new BorderLayout(12, 12)
        );

        content.setBackground(WHITE);

        content.setBorder(
                new EmptyBorder(22, 20, 15, 20)
        );

        JLabel icon = new JLabel("!");

        icon.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        icon.setForeground(RED);

        icon.setHorizontalAlignment(SwingConstants.CENTER);

        icon.setPreferredSize(
                new Dimension(40, 40)
        );

        JLabel text = new JLabel(
                "<html><div style='width:270px;'>"
                        + message
                        + "</div></html>"
        );

        text.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        text.setForeground(TEXT);

        content.add(icon, BorderLayout.WEST);

        content.add(text, BorderLayout.CENTER);

        JButton ok = createButton(
                "OK",
                BLUE,
                WHITE,
                BLUE_HOVER
        );

        ok.addActionListener(e -> dialog.dispose());

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        footer.setBackground(WHITE);

        footer.setBorder(
                new EmptyBorder(5, 15, 12, 15)
        );

        footer.add(ok);

        dialog.add(content, BorderLayout.CENTER);

        dialog.add(footer, BorderLayout.SOUTH);

        dialog.getRootPane().setDefaultButton(ok);

        dialog.setVisible(true);
    }

    // ==========================================
    // CREATE INPUT
    // ==========================================

    private void createInput() {

        pauseAnimation();

        int choice = showInputSelection();

        double[] array = null;

        if (choice == 0) {

            array = showCustomInputDialog();

        } else if (choice == 1) {

            array = showRandomInputDialog();
        }

        if (array == null) {
            return;
        }

        try {

            steps = BucketSortEngine.execute(array);

            if (steps == null || steps.isEmpty()) {

                showCustomMessage(
                        this,
                        "Execution Error",
                        "No animation steps were generated."
                );

                return;
            }

            currentStepIndex = 0;

            displayCurrentStep();

            setControlsEnabled(true);

        } catch (Exception ex) {

            showCustomMessage(
                    this,
                    "Execution Error",
                    "Unable to execute Bucket Sort: " + ex.getMessage()
            );
        }
    }

    // ==========================================
    // DISPLAY CURRENT STEP
    // ==========================================

    private void displayCurrentStep() {

        if (steps == null || steps.isEmpty()) {
            return;
        }

        Step currentStep = steps.get(currentStepIndex);

        phaseLabel.setText(
                currentStep.getPhase().replace("_", " ")
        );

        descriptionLabel.setText(
                "<html><div style='width:650px;'>"
                        + currentStep.getDescription()
                        + "</div></html>"
        );

        int total = steps.size();

        int current = currentStepIndex + 1;

        int percentage = (int) (
                current / (double) total * 100
        );

        stepLabel.setText(
                "Step: " + current + " / " + total
        );

        progressBar.setValue(percentage);

        progressLabel.setText(
                percentage + "%"
        );

        backwardButton.setEnabled(
                currentStepIndex > 0
        );

        forwardButton.setEnabled(
                currentStepIndex < steps.size() - 1
        );

        visualizationPanel.setStep(currentStep);
    }

    // ==========================================
    // PLAY ANIMATION
    // ==========================================

    private void playAnimation() {

        if (steps == null || steps.isEmpty()) {
            return;
        }

        if (currentStepIndex >= steps.size() - 1) {

            currentStepIndex = 0;

            displayCurrentStep();
        }

        timer.setDelay(speedSlider.getValue());

        timer.start();
    }

    // ==========================================
    // PAUSE ANIMATION
    // ==========================================

    private void pauseAnimation() {

        if (timer != null) {
            timer.stop();
        }
    }

    // ==========================================
    // NEXT STEP
    // ==========================================

    private void moveForward() {

        if (steps == null) {
            return;
        }

        if (currentStepIndex < steps.size() - 1) {

            currentStepIndex++;

            displayCurrentStep();

        } else {

            pauseAnimation();
        }
    }

    // ==========================================
    // PREVIOUS STEP
    // ==========================================

    private void moveBackward() {

        pauseAnimation();

        if (steps == null) {
            return;
        }

        if (currentStepIndex > 0) {

            currentStepIndex--;

            displayCurrentStep();
        }
    }

    // ==========================================
    // ENABLE CONTROLS
    // ==========================================

    private void setControlsEnabled(boolean enabled) {

        playButton.setEnabled(enabled);

        pauseButton.setEnabled(enabled);

        forwardButton.setEnabled(enabled);

        backwardButton.setEnabled(enabled);
    }

    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VisualizerGUI gui = new VisualizerGUI();

            gui.setVisible(true);

        });
    }

    // ==========================================
    // VISUALIZATION PANEL
    // ==========================================

    private class VisualizationPanel extends JPanel {

        private Step currentStep;

        public VisualizationPanel() {

            setBackground(BACKGROUND);
        }

        public void setStep(Step step) {

            currentStep = step;

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();

            int height = getHeight();

            if (currentStep == null) {

                drawWelcome(g2, width, height);

                g2.dispose();

                return;
            }

            drawArray(g2, width);

            drawBuckets(g2, width, height);

            g2.dispose();
        }

        // ======================================
        // WELCOME SCREEN
        // ======================================

        private void drawWelcome(
                Graphics2D g2,
                int width,
                int height) {

            g2.setColor(MUTED);

            g2.setFont(
                    new Font("Segoe UI", Font.BOLD, 21)
            );

            String text = "Ready to Visualize Bucket Sort?";

            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                    text,
                    (width - fm.stringWidth(text)) / 2,
                    height / 2 - 10
            );

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 13)
            );

            String sub = "Select New Input to get started.";

            fm = g2.getFontMetrics();

            g2.drawString(
                    sub,
                    (width - fm.stringWidth(sub)) / 2,
                    height / 2 + 20
            );
        }

        // ======================================
        // DRAW MAIN ARRAY
        // ======================================

        private void drawArray(
                Graphics2D g2,
                int width) {

            double[] array = currentStep.getArray();

            int sectionX = 5;

            int sectionY = 5;

            int sectionWidth = width - 10;

            int sectionHeight = Math.max(
                    170,
                    (int) (getHeight() * 0.38)
            );

            drawCard(
                    g2,
                    sectionX,
                    sectionY,
                    sectionWidth,
                    sectionHeight
            );

            g2.setColor(NAVY);

            g2.setFont(
                    new Font("Segoe UI", Font.BOLD, 16)
            );

            g2.drawString(
                    "01  |  Main Array",
                    25,
                    35
            );

            g2.setColor(MUTED);

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 10)
            );

            g2.drawString(
                    "Input elements",
                    25,
                    52
            );

            int count = array.length;

            if (count == 0) {
                return;
            }

            int availableWidth = sectionWidth - 50;

            int gap = count > 20 ? 4 : 9;

            int barWidth = Math.max(
                    5,
                    Math.min(
                            55,
                            (availableWidth - (count - 1) * gap) / count
                    )
            );

            int totalWidth = count * barWidth
                    + (count - 1) * gap;

            int startX = sectionX
                    + (sectionWidth - totalWidth) / 2;

            int baseY = sectionY + sectionHeight - 35;

            int maxHeight = sectionHeight - 100;

            double max = 0;

            for (double value : array) {

                max = Math.max(max, Math.abs(value));
            }

            for (int i = 0; i < count; i++) {

                int x = startX + i * (barWidth + gap);

                int barHeight = max == 0
                        ? 0
                        : (int) (
                                Math.abs(array[i]) / max * maxHeight
                        );

                int y = baseY - barHeight;

                boolean active =
                        i == currentStep.getActiveArrayIndex();

                g2.setColor(
                        active ? ORANGE : BLUE
                );

                g2.fillRoundRect(
                        x,
                        y,
                        barWidth,
                        barHeight,
                        8,
                        8
                );

                if (count <= 20) {

                    g2.setColor(TEXT);

                    g2.setFont(
                            new Font("Segoe UI", Font.BOLD, 10)
                    );

                    String value = formatValue(array[i]);

                    FontMetrics fm = g2.getFontMetrics();

                    g2.drawString(
                            value,
                            x + (barWidth - fm.stringWidth(value)) / 2,
                            baseY + 15
                    );

                } else if (active) {

                    g2.setColor(NAVY);

                    g2.setFont(
                            new Font("Segoe UI", Font.BOLD, 9)
                    );

                    g2.drawString(
                            formatValue(array[i]),
                            x - 5,
                            y - 5
                    );
                }

                if (count <= 20) {

                    g2.setColor(MUTED);

                    g2.setFont(
                            new Font("Segoe UI", Font.PLAIN, 9)
                    );

                    String index = String.valueOf(i);

                    FontMetrics fm = g2.getFontMetrics();

                    g2.drawString(
                            index,
                            x + (barWidth - fm.stringWidth(index)) / 2,
                            baseY + 27
                    );
                }
            }
        }

        // ======================================
        // DRAW ALL BUCKETS
        // ======================================

        private void drawBuckets(
                Graphics2D g2,
                int width,
                int height) {

            List<List<Double>> buckets =
                    currentStep.getBuckets();

            int count = buckets.size();

            if (count == 0) {
                return;
            }

            int sectionX = 5;

            int sectionY = (int) (getHeight() * 0.43);

            int sectionWidth = width - 10;

            int sectionHeight = height - sectionY - 5;

            drawCard(
                    g2,
                    sectionX,
                    sectionY,
                    sectionWidth,
                    sectionHeight
            );

            g2.setColor(NAVY);

            g2.setFont(
                    new Font("Segoe UI", Font.BOLD, 16)
            );

            g2.drawString(
                    "02  |  Buckets",
                    25,
                    sectionY + 27
            );

            g2.setColor(MUTED);

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 10)
            );

            g2.drawString(
                    "Elements are distributed into their corresponding buckets.",
                    25,
                    sectionY + 43
            );

            int gap = 8;

            int availableWidth = sectionWidth - 40;

            int bucketWidth = (
                    availableWidth - (count - 1) * gap
            ) / count;

            int bucketY = sectionY + 58;

            int bucketHeight = sectionHeight - 75;

            bucketWidth = Math.max(1, bucketWidth);

            for (int i = 0; i < count; i++) {

                int x = sectionX + 20
                        + i * (bucketWidth + gap);

                boolean active =
                        i == currentStep.getActiveBucketIndex();

                g2.setColor(
                        active
                                ? new Color(255, 242, 220)
                                : LIGHT_BLUE
                );

                g2.fillRoundRect(
                        x,
                        bucketY,
                        bucketWidth,
                        bucketHeight,
                        12,
                        12
                );

                g2.setColor(
                        active ? ORANGE : BORDER
                );

                g2.setStroke(
                        new BasicStroke(active ? 2f : 1f)
                );

                g2.drawRoundRect(
                        x,
                        bucketY,
                        bucketWidth,
                        bucketHeight,
                        12,
                        12
                );

                g2.setFont(
                        new Font("Segoe UI", Font.BOLD, 11)
                );

                g2.setColor(NAVY);

                String label = "B" + i;

                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(
                        label,
                        x + (bucketWidth - fm.stringWidth(label)) / 2,
                        bucketY + 20
                );

                g2.setColor(BORDER);

                g2.drawLine(
                        x + 5,
                        bucketY + 29,
                        x + bucketWidth - 5,
                        bucketY + 29
                );

                List<Double> bucket = buckets.get(i);

                int elementY = bucketY + 47;

                int lineHeight = 20;

                int maxVisible = Math.max(
                        0,
                        (bucketHeight - 55) / lineHeight
                );

                int visible = Math.min(
                        bucket.size(),
                        maxVisible
                );

                g2.setFont(
                        new Font("Segoe UI", Font.BOLD, 10)
                );

                for (int j = 0; j < visible; j++) {

                    String value = formatValue(
                            bucket.get(j)
                    );

                    fm = g2.getFontMetrics();

                    g2.setColor(
                            active
                                    ? new Color(170, 105, 30)
                                    : BLUE
                    );

                    g2.drawString(
                            value,
                            x + (bucketWidth - fm.stringWidth(value)) / 2,
                            elementY + j * lineHeight
                    );
                }

                if (bucket.size() > visible) {

                    g2.setColor(MUTED);

                    g2.setFont(
                            new Font("Segoe UI", Font.BOLD, 9)
                    );

                    String more = "+"
                            + (bucket.size() - visible)
                            + " more";

                    fm = g2.getFontMetrics();

                    g2.drawString(
                            more,
                            x + (bucketWidth - fm.stringWidth(more)) / 2,
                            bucketY + bucketHeight - 9
                    );
                }

                if (bucket.isEmpty()) {

                    g2.setColor(MUTED);

                    g2.setFont(
                            new Font("Segoe UI", Font.PLAIN, 9)
                    );

                    String empty = "Empty";

                    fm = g2.getFontMetrics();

                    g2.drawString(
                            empty,
                            x + (bucketWidth - fm.stringWidth(empty)) / 2,
                            bucketY + 55
                    );
                }
            }
        }

        // ======================================
        // DRAW CARD
        // ======================================

        private void drawCard(
                Graphics2D g2,
                int x,
                int y,
                int width,
                int height) {

            g2.setColor(WHITE);

            g2.fillRoundRect(
                    x,
                    y,
                    width,
                    height,
                    16,
                    16
            );

            g2.setColor(BORDER);

            g2.setStroke(
                    new BasicStroke(1f)
            );

            g2.drawRoundRect(
                    x,
                    y,
                    width,
                    height,
                    16,
                    16
            );
        }

        // ======================================
        // FORMAT VALUES
        // ======================================

        private String formatValue(double value) {

            if (value == Math.floor(value)
                    && Math.abs(value) < 1_000_000_000) {

                return String.valueOf((long) value);
            }

            return String.format("%.2f", value);
        }
    }
}
