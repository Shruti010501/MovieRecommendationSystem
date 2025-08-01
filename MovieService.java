import java.sql.Connection;

public class MovieService {

    public String getAllMovies() {
        StringBuilder sb = new StringBuilder("🎬 All Movies:\n");
        try (Connection conn = DBConnection.getConnection()) {
            var stmt = conn.createStatement();
            var rs = stmt.executeQuery("SELECT title, genre, rating FROM movies");

            int count = 1;
            while (rs.next()) {
                sb.append(count++).append(". ")
                  .append(rs.getString("title")).append(" | Genre: ")
                  .append(rs.getString("genre")).append(" | Rating: ")
                  .append(rs.getDouble("rating")).append("\n");
            }
        } catch (Exception e) {
            sb.append("⚠️ Error: ").append(e.getMessage());
        }
        return sb.toString();
    }

    public String getMoviesByGenre(String genre) {
        StringBuilder sb = new StringBuilder("🎯 Recommended " + genre + " Movies:\n");
        try (Connection conn = DBConnection.getConnection()) {
            var stmt = conn.prepareStatement(
                "SELECT title, rating FROM movies WHERE genre = ? ORDER BY rating DESC LIMIT 5"
            );
            stmt.setString(1, genre);
            var rs = stmt.executeQuery();

            boolean found = false;
            int count = 1;
            while (rs.next()) {
                found = true;
                sb.append(count++).append(". ")
                  .append(rs.getString("title"))
                  .append(" | Rating: ").append(rs.getDouble("rating"))
                  .append("\n");
            }

            if (!found) sb.append("❌ No movies found in this genre.\n");

        } catch (Exception e) {
            sb.append("⚠️ Error: ").append(e.getMessage());
        }
        return sb.toString();
    }

    public String getTopRatedMovies() {
        StringBuilder sb = new StringBuilder("⭐ Top Rated Movies:\n");
        try (Connection conn = DBConnection.getConnection()) {
            var stmt = conn.createStatement();
            var rs = stmt.executeQuery("SELECT title, genre, rating FROM movies ORDER BY rating DESC LIMIT 5");

            int count = 1;
            while (rs.next()) {
                sb.append(count++).append(". ")
                  .append(rs.getString("title")).append(" | Genre: ")
                  .append(rs.getString("genre")).append(" | Rating: ")
                  .append(rs.getDouble("rating")).append("\n");
            }
        } catch (Exception e) {
            sb.append("⚠️ Error: ").append(e.getMessage());
        }
        return sb.toString();
    }
}
