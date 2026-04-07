package ca.ucalgary.seng300;

/*
class which can be used to reference data from the database relating to players and their stats
 */

public class Player {

    public String playerId;
    // used to refer to a player in the database
    private String username;
    private String email;
    private String password;
    private Rank ranking;
    private boolean loggedIn;

    // ── Getters ──

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Rank getRanking() {
        return ranking;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    // ── Setters ──

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRanking(Rank ranking) {
        this.ranking = ranking;
    }

    // ── Update Methods ──

    /**
     * Updates the player's username if the provided old username matches the current one.
     *
     * @param oldUsername  the caller's guess at the current username; must match exactly (case-sensitive)
     * @param newUsername  the desired new username
     *
     * If oldUsername matches the current username, the username is changed to newUsername.
     * If it does not match, the username remains unchanged.
     */
    public void updateUsername(String oldUsername, String newUsername) {
        if (oldUsername != null && oldUsername.equals(this.username)) {
            this.username = newUsername;
        }
    }

    public void updateEmail(String username, String newEmail) {
        if (username != null && username.equals(this.username)) {
            this.email = newEmail;
        }
    }

    public void updatePassword(String username, String newPassword) {
        if (username != null && username.equals(this.username)) {
            this.password = newPassword;
        }
    }

    // ── Static Validation Methods ──

    public static boolean isValidUsername(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        if (username.length() < 3 || username.length() > 20) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9_]+$");
    }

    public static boolean isUsernameUnique(String username, Player[] existingPlayers) {
        if (username == null) {
            return false;
        }
        for (Player p : existingPlayers) {
            if (p != null && username.equals(p.getUsername())) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.matches("^[a-zA-Z0-9]+@[a-zA-Z]+\\.[a-zA-Z]+$");
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        if (password.length() < 3 || password.length() > 25) {
            return false;
        }
        return !password.contains(" ");
    }

    public static boolean isValidPlayerId(String playerId) {
        if (playerId == null || playerId.isEmpty()) {
            return false;
        }
        return playerId.matches("^[0-9]{4}$");
    }

    public static boolean isPlayerIdUnique(String playerId, Player[] existingPlayers) {
        if (playerId == null) {
            return false;
        }
        for (Player p : existingPlayers) {
            if (p != null && playerId.equals(p.playerId)) {
                return false;
            }
        }
        return true;
    }

}
