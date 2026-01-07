import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

 class QuizResultDAO {
    public void saveQuizResult(String username, int correctAnswers, int wrongAnswers, int percentage) {
        String sql = "INSERT INTO quiz_results (username, correct_answers, wrong_answers, percentage) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setInt(2, correctAnswers);
            pstmt.setInt(3, wrongAnswers);
            pstmt.setInt(4, percentage);

            pstmt.executeUpdate();
            System.out.println("Quiz result saved successfully!");

        } catch (SQLException e) {
            System.err.println("Error saving quiz result: " + e.getMessage());
        }
    }
}

