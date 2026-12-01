package com.example.myapplication_twittor;

import java.io.Serializable;

public class User implements Serializable {

    private String userName;
    private int indexPos;
    private static int userCount;

    /**
     * Constructs a User with the specified name.
     * Assigns the current user count as the index position
     * and increments the total user count.
     *
     * @param userName the name of the user
     */
    public User(String userName) {
        this.userName = userName;
        this.indexPos = userCount;
        userCount++;
    }

    /**
     * Returns the name of this user.
     *
     * @return the user's name
     */
    public String getName() {
        return userName;
    }

    /**
     * Returns the index position of this user.
     *
     * @return the user's index position
     */
    public int getIndexPos() {
        return indexPos;
    }

    /**
     * Returns the total number of User objects created
     * since the user count was last reset.
     *
     * @return the current user count
     */
    public static int getUserCount() {
        return userCount;
    }

    /**
     * Updates the name of this user.
     *
     * @param userName the new name of the user
     */
    public void setName(String userName) {
        this.userName = userName;
    }

    /**
     * Updates the index position of this user.
     *
     * @param indexPos the new index position
     */
    public void setIndexPos(int indexPos) {
        this.indexPos = indexPos;
    }

    /**
     * Sets the static user count to the specified value.
     *
     * @param userCount the new user count
     */
    public static void setUserCount(int userCount) {
        User.userCount = userCount;
    }

    /**
     * Returns the string representation of this user.
     *
     * @return the user's name
     */
    @Override
    public String toString() {
        return userName;
    }
}