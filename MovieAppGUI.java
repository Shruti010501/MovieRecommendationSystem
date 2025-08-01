import javax.swing.*;
import java.awt.*;

public class MovieAppGUI extends JFrame {

    private MovieService service;

    public MovieAppGUI() {
        service = new MovieService();

        setTitle("🎬 Movie Recommendation System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // === Top Panel ===
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(25, 25, 25));
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JLabel genreLabel = new JLabel("🎭 Select Genre:");
        genreLabel.setForeground(Color.WHITE);
        genreLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        String[] genres = {
            "Action", "Comedy", "Romance", "Drama", "Sci-Fi",
            "Horror", "Anime", "Animation", "Sports", "Thriller"
        };
        JComboBox<String> genreDropdown = new JComboBox<>(genres);
        genreDropdown.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JButton searchButton = createStyledButton("🔍 Search");
        JButton showAllButton = createStyledButton("📃 Show All");
        JButton topRatedButton = createStyledButton("⭐ Top Rated");

        topPanel.add(genreLabel);
        topPanel.add(genreDropdown);
        topPanel.add(searchButton);
        topPanel.add(showAllButton);
        topPanel.add(topRatedButton);

        add(topPanel, BorderLayout.NORTH);

        // === Output Area ===
        JTextArea outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(245, 245, 245));
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // === Button Actions ===
        searchButton.addActionListener(e -> {
            String selectedGenre = (String) genreDropdown.getSelectedItem();
            outputArea.setText(service.getMoviesByGenre(selectedGenre));
        });

        showAllButton.addActionListener(e -> {
            outputArea.setText(service.getAllMovies());
        });

        topRatedButton.addActionListener(e -> {
            outputArea.setText(service.getTopRatedMovies());
        });
    }

    // === Reusable button styling ===
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(60, 90, 153));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MovieAppGUI().setVisible(true);
        });
    }
}
