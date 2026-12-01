package com.example.myapplication_twittor;

import java.util.Comparator;

public class FollowingComparator implements Comparator<User> {

    private FollowGraph followGraph;

    /**
     * Constructs a FollowingComparator using the specified graph.
     *
     * @param followGraph the graph containing user connections
     */
    public FollowingComparator(FollowGraph followGraph) {
        this.followGraph = followGraph;
    }

    /**
     * Compares two users by their number of following
     * connections in descending order. If both users
     * follow the same number of people, compares their
     * names alphabetically.
     *
     * @param o1 the first user to compare
     * @param o2 the second user to compare
     * @return a negative integer if o1 should appear before o2,
     *         zero if both are equivalent for sorting,
     *         or a positive integer if o1 should appear after o2
     */
    @Override
    public int compare(User o1, User o2) {
        int count1 = followGraph.getFollowingCount(o1);
        int count2 = followGraph.getFollowingCount(o2);

        if (count1 != count2) {
            return Integer.compare(count2, count1);
        }

        return o1.getName().compareToIgnoreCase(o2.getName());
    }
}