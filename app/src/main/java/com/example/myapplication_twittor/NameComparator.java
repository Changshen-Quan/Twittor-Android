
package com.example.myapplication_twittor;

import java.util.Comparator;

public class NameComparator implements Comparator<User> {

    /**
     * Compares two users alphabetically by their names.
     *
     * @param o1 the first user to compare
     * @param o2 the second user to compare
     * @return a negative integer if the first user's name
     *         comes before the second user's name,
     *         zero if the names are equal, or a positive
     *         integer if the first user's name comes after
     *         the second user's name
     */
    @Override
    public int compare(User o1, User o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
