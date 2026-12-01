package com.example.myapplication_twittor;

import java.util.Comparator;


public class FollowersComparator implements Comparator<User> {

    private FollowGraph followGraph;

    /**
     * Constructs a FollowersComparator using the specified graph.
     *
     * @param followGraph the graph containing user connections
     */
    public FollowersComparator(FollowGraph followGraph) {
        this.followGraph = followGraph;
    }

    /**
     * Compares two users by their number of followers
     * in descending order. If both users have the same
     * number of followers, compares their names alphabetically.
     *
     * @param o1 the first user to compare
     * @param o2 the second user to compare
     * @return a negative integer if o1 should appear before o2,
     *         zero if both are equivalent for sorting,
     *         or a positive integer if o1 should appear after o2
     */
    @Override
    public int compare(User o1, User o2) {
        int count1 = followGraph.getFollowersCount(o1);
        int count2 = followGraph.getFollowersCount(o2);

        if (count1 != count2) {
            return Integer.compare(count2, count1);
        }

        return o1.getName().compareToIgnoreCase(o2.getName());
    }
}