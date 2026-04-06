package ca.ucalgary.seng300;

/*
class which can be used to reference data from the database relating to players and their stats
 */

public class PlayerProfile {

    public PlayerProfile(String playerId, String username) {
        this.playerId = playerId;
        this.username = username;
    }

    private PlayerProfile[] playersList;

    private String playerId;
    // used to refer to a player in the database

    private String username;
    // display name for the player and their opponents to see

    private String email;
    // email address linked to a player's account

    private String password;
    // a string that only the user associated with a given player should know, used to verify their identity

    public generalStats getStats(String gameType) {
        generalStats stats = new generalStats(playerId, gameType);
        return stats;
        // retrieves the stats for the player
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }


    // TODO: throw exceptions when username is not valid for any reason
    public void setUsername(String newName) {
        // updates a user's username (should require a password)
        boolean valid = true;

        if (newName.equals(this.username)) {
            valid = false;
        }
        if (!isValidUsername(newName)) {
            valid = false;
        }

        if (valid) {
            this.username = newName;
        } else {
            // throw exception
        }
    }

    public void setEmail(String newEmail) {
        // updates a user's email address
        this.email = newEmail;
    }

    public void setPassword(String newPassword) {
        // updates a user's password
        boolean valid = true;

        if (newPassword.equals(this.password)) {
            valid = false;
        }
        if (!isValidPassword(newPassword) {
            valid = false;
        }

        if (valid) {
            this.password = newPassword;
        } else {
            // exception
        }
    }

    private boolean isUsernameUnique(String Name, PlayerProfile[] activePlayers) {
        boolean unique = true;
        for (int i = 0; i < activePlayers.length; i++) {
            if (Name.equals(activePlayers[i].username)) {
                unique = false;
            }
        }
        return unique;
    }
    private boolean isValidUsername(String Name) {
        boolean valid = true;
        char[] disallowedChars = {' ', '@', '#', '$', '%','-', '.'};

        if (!this.isUsernameUnique(Name, playersList)) {
            valid = false;
        }
        if (Name.length() < 3) {
            valid = false;
        }
        if (Name.length() > 20) {
            valid = false;
        }
        for (int i = 0; i < Name.length(); i++) {
            if (Name.charAt(i) == ' ') {
                valid = false;
            }
        }
        for (char name_character : Name.toCharArray()) {
            for (char disallowed_character : disallowedChars) {
                if (name_character == disallowed_character) {
                    valid = false;
                }
            }
        }
    }

    private boolean isValidPassword(String Password) {
        boolean valid = true;

        if (Password.length() < 3) {
            valid = false;
        }
        if (password.length() > 25) {
            valid = false;
        }
        for (char character : Password.toCharArray()) {
            if (character == ' ') {
                valid = false;
            }
        }
        
        return valid;
    }
}
