package com.example.myapplication_twittor;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.*;

public class FollowGraph implements Serializable {

    private ArrayList<User> users;
    public static final int MAX_USERS = 100;
    private boolean[][] connections;

    /**
     * Constructs an empty FollowGraph with an adjacency matrix
     * capable of storing up to MAX_USERS users.
     */
    public FollowGraph() {
        this.users = new ArrayList<>();
        connections = new boolean[MAX_USERS][MAX_USERS];
    }

    /**
     * Adds a new user to the graph if the user does not already
     * exist and the maximum capacity has not been reached.
     *
     * @param userName the name of the user to add
     */
    public boolean addUser(String userName) {
        if (users.size() >= MAX_USERS) {
            return false;
        }

        for (User user : users) {
            if (user.getName().equals(userName)) {
                return false;
            }
        }

        users.add(new User(userName));
        System.out.println(userName + " has been added");
        return true;
    }

    /**
     * Creates a directed connection from one user to another.
     * Does nothing if either user does not exist.
     *
     * @param userFrom the name of the user following another user
     * @param userTo the name of the user being followed
     */
    public boolean addConnection(String userFrom, String userTo) {
        int indexFrom = -1;
        int indexTo = -1;

        for (User user : users) {
            if (user.getName().equals(userFrom)) {
                indexFrom = user.getIndexPos();
            }

            if (user.getName().equals(userTo)) {
                indexTo = user.getIndexPos();
            }
        }

        if (indexFrom == -1 || indexTo == -1) {
            return false;
        }

        if (indexFrom == indexTo) {
            return false;
        }

        if (connections[indexFrom][indexTo]) {
            return false;
        }

        connections[indexFrom][indexTo] = true;
        return true;
    }

    /**
     * Removes a directed connection between two users.
     * Does nothing if either user does not exist.
     *
     * @param userFrom the name of the user following another user
     * @param userTo the name of the user being followed
     */
    public boolean removeConnection(String userFrom, String userTo) {
        int indexFrom = -1;
        int indexTo = -1;

        for (User user : users) {
            if (user.getName().equals(userFrom)) {
                indexFrom = user.getIndexPos();
            }

            if (user.getName().equals(userTo)) {
                indexTo = user.getIndexPos();
            }
        }

        if (indexFrom == -1 || indexTo == -1) {
            return false;
        }

        if (indexFrom == indexTo) {
            return false;
        }

        if (!connections[indexFrom][indexTo]) {
            return false;
        }

        connections[indexFrom][indexTo] = false;
        return true;
    }

    /**
     * Prints the names of all users who follow the specified user.
     *
     * @param userName the name of the user whose followers
     *                 will be displayed
     */
    public void printAllFollowers(String userName) {
        int userNameIndex = -1;

        for (User user : users) {
            if (userName.equals(user.getName())) {
                userNameIndex = user.getIndexPos();
                break;
            }
        }

        if (userNameIndex == -1) {
            return;
        }

        for (User user : users) {
            if (connections[user.getIndexPos()][userNameIndex]) {
                System.out.print(user.getName() + " ");
            }
        }
    }

    /**
     * Prints the names of all users followed by the specified user.
     *
     * @param userName the name of the user whose following list
     *                 will be displayed
     */
    public void printAllFollowing(String userName) {
        int userNameIndex = -1;

        for (User user : users) {
            if (userName.equals(user.getName())) {
                userNameIndex = user.getIndexPos();
                break;
            }
        }

        if (userNameIndex == -1) {
            return;
        }

        for (User user : users) {
            if (connections[userNameIndex][user.getIndexPos()]) {
                System.out.print(user.getName() + " ");
            }
        }
    }

    /**
     * Counts the number of users who follow the specified user.
     *
     * @param user the user whose followers are counted
     * @return the number of followers
     */
    public int getFollowersCount(User user) {
        int count = 0;

        for (User user1 : users) {
            if (connections[user1.getIndexPos()]
                    [user.getIndexPos()]) {
                count++;
            }
        }

        return count;
    }

    /**
     * Counts the number of users followed by the specified user.
     *
     * @param user the user whose following count is calculated
     * @return the number of users being followed
     */
    public int getFollowingCount(User user) {
        int count = 0;

        for (User user1 : users) {
            if (connections[user.getIndexPos()]
                    [user1.getIndexPos()]) {
                count++;
            }
        }

        return count;
    }

    /**
     * Prints all users sorted using the given comparator.
     * Displays each user's name, follower count, and
     * following count.
     *
     * @param comp the comparator used to sort the users
     */
    public void printAllUsers(Comparator<User> comp) {
        ArrayList<User> sortedUsers = new ArrayList<>(users);

        sortedUsers.sort(comp);

        System.out.println("Users:");
        System.out.printf("%-20s %-25s %-25s%n",
                "User Name",
                "Number of Followers",
                "Number of Following");

        for (User user : sortedUsers) {
            System.out.printf("%-20s %-25d %-25d%n",
                    user.getName(),
                    getFollowersCount(user),
                    getFollowingCount(user));
        }
    }

    /**
     * Loads users from a text file.
     * Each line contains one user name.
     *
     * @param filename the name or path of the user file
     */
    public void loadAllUsers(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String userName = scanner.nextLine().trim();

                addUser(userName);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    /**
     * Loads directed connections from a text file.
     * Each valid line contains two user names separated
     * by a comma.
     *
     * @param filename the name or path of the connection file
     */
    public void loadAllConnections(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] names = line.split(",");

                if (names.length != 2) {
                    continue;
                }

                String userFrom = names[0].trim();
                String userTo = names[1].trim();

                addConnection(userFrom, userTo);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    /**
     * Removes a user and all incoming and outgoing connections.
     * Updates the adjacency matrix and remaining user indices.
     *
     * @param username the name of the user to remove
     */
    public boolean removeUser(String username) {
        int removedIndex = -1;

        for (User user : users) {
            if (user.getName().equals(username)) {
                removedIndex = user.getIndexPos();
                break;
            }
        }

        if (removedIndex == -1) {
            System.out.println(
                    "No user was found with this name. "
                            + "Please select a valid user.");
            return false;
        }

        int oldSize = users.size();

        boolean[][] newConnections =
                new boolean[MAX_USERS][MAX_USERS];

        for (int i = 0; i < oldSize; i++) {
            if (i == removedIndex) {
                continue;
            }

            for (int j = 0; j < oldSize; j++) {
                if (j == removedIndex) {
                    continue;
                }

                int newI = (i > removedIndex) ? i - 1 : i;
                int newJ = (j > removedIndex) ? j - 1 : j;

                newConnections[newI][newJ] = connections[i][j];
            }
        }

        connections = newConnections;

        users.remove(removedIndex);

        for (int i = removedIndex; i < users.size(); i++) {
            users.get(i).setIndexPos(i);
        }

        User.setUserCount(users.size());
        return true;
    }

    /**
     * Finds the shortest directed path between two users
     * using the Floyd-Warshall algorithm.
     *
     * @param userFrom the starting user's name
     * @param userTo the destination user's name
     * @return the shortest path and user count separated by
     *         "###", an empty string if no path exists,
     *         or an error message if a user does not exist
     */
    public String shortestPath(String userFrom, String userTo) {
        int fromIndex = -1;
        int toIndex = -1;

        for (User user : users) {
            if (user.getName().equals(userFrom)) {
                fromIndex = user.getIndexPos();
            }

            if (user.getName().equals(userTo)) {
                toIndex = user.getIndexPos();
            }
        }

        if (fromIndex == -1 || toIndex == -1) {
            return "No user was found with this name.";
        }

        int n = users.size();

        double[][] dist = new double[n][n];
        int[][] next = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j) {
                    dist[i][j] = 0;
                    next[i][j] = i;
                } else if (connections[i][j]) {
                    dist[i][j] = 1;
                    next[i][j] = j;
                } else {
                    dist[i][j] = Double.POSITIVE_INFINITY;
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        if (next[fromIndex][toIndex] == -1) {
            return "";
        }

        StringBuilder path = new StringBuilder(userFrom);
        int current = fromIndex;
        int userCount = 1;

        while (current != toIndex) {
            current = next[current][toIndex];
            path.append(" -> ");
            path.append(users.get(current).getName());
            userCount++;
        }

        return path.toString() + "###" + userCount;
    }

    /**
     * Finds all simple directed paths between two users.
     * Results are returned in alphabetical order.
     *
     * @param userFrom the starting user's name
     * @param userTo the destination user's name
     * @return a list of all simple paths
     */
    public List<String> allPaths(String userFrom, String userTo) {
        List<String> result = new ArrayList<>();

        int fromIndex = -1;
        int toIndex = -1;

        for (User user : users) {
            if (user.getName().equals(userFrom)) {
                fromIndex = user.getIndexPos();
            }

            if (user.getName().equals(userTo)) {
                toIndex = user.getIndexPos();
            }
        }

        if (fromIndex == -1 || toIndex == -1) {
            return result;
        }

        boolean[] visited = new boolean[users.size()];
        List<Integer> currentPath = new ArrayList<>();

        pathsDFS(fromIndex, toIndex, visited, currentPath, result);
        Collections.sort(result);

        return result;
    }

    /**
     * Recursively explores all simple paths using depth-first search.
     *
     * @param currentIndex the current user's index
     * @param toIndex the destination user's index
     * @param visited an array marking visited users
     * @param currentPath the indices in the current path
     * @param result the list used to store completed paths
     */
    private void pathsDFS(int currentIndex, int toIndex,
                          boolean[] visited, List<Integer> currentPath,
                          List<String> result) {

        visited[currentIndex] = true;
        currentPath.add(currentIndex);

        if (currentIndex == toIndex) {
            StringBuilder path = new StringBuilder(
                    users.get(currentPath.get(0)).getName());

            for (int i = 1; i < currentPath.size(); i++) {
                path.append(" -> ");
                path.append(
                        users.get(currentPath.get(i)).getName());
            }

            result.add(path.toString());
        } else {
            for (User user : users) {
                int next = user.getIndexPos();

                if (connections[currentIndex][next] && !visited[next]) {
                    pathsDFS(next, toIndex, visited, currentPath, result);
                }
            }
        }

        visited[currentIndex] = false;
        currentPath.remove(currentPath.size() - 1);
    }

    /**
     * Finds all directed loops in the graph.
     * Each loop is reported once and results are sorted
     * alphabetically.
     *
     * @return a list containing the detected loops
     */
    public List<String> findAllLoops() {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < users.size(); i++) {
            boolean[] visited = new boolean[users.size()];
            List<Integer> currentPath = new ArrayList<>();

            loopsDFS(i, i, visited, currentPath, result);
        }

        Collections.sort(result);
        return result;
    }

    /**
     * Recursively searches for directed loops using depth-first
     * search. Only explores users with indices greater than the
     * starting index to avoid duplicate loop representations.
     *
     * @param startIndex the starting user's index
     * @param currentIndex the current user's index
     * @param visited an array marking visited users
     * @param currentPath the indices in the current path
     * @param result the list used to store detected loops
     */
    private void loopsDFS(int startIndex, int currentIndex,
                          boolean[] visited, List<Integer> currentPath,
                          List<String> result) {

        visited[currentIndex] = true;
        currentPath.add(currentIndex);

        for (User user : users) {
            int nextIndex = user.getIndexPos();

            if (!connections[currentIndex][nextIndex]) {
                continue;
            }

            if (nextIndex == startIndex) {
                StringBuilder path = new StringBuilder(
                        users.get(startIndex).getName());

                for (int i = 1; i < currentPath.size(); i++) {
                    path.append(" -> ");
                    path.append(
                            users.get(currentPath.get(i)).getName());
                }

                path.append(" -> ");
                path.append(users.get(startIndex).getName());

                result.add(path.toString());

            } else if (!visited[nextIndex] && nextIndex > startIndex) {
                loopsDFS(startIndex, nextIndex,
                        visited, currentPath, result);
            }
        }

        visited[currentIndex] = false;
        currentPath.remove(currentPath.size() - 1);
    }

    /**
     * Synchronizes the static user count with the number of
     * users stored in this graph after deserialization.
     */
    public void syncUserCount() {
        User.setUserCount(users.size());
    }

    /**
     * Checks whether a user exists in the graph.
     *
     * @param username the name of the user to find
     * @return true if the user exists, false otherwise
     */
    public boolean containsUser(String username) {
        for (User user : users) {
            if (user.getName().equals(username)) {
                return true;
            }
        }

        return false;
    }

    public String getUserListString() {
        if (users.isEmpty()) {
            return "No users yet.";
        }

        StringBuilder sb = new StringBuilder();

        ArrayList<User> sortedUsers = new ArrayList<>(users);
        sortedUsers.sort(new NameComparator());

        for (User user : sortedUsers) {
            sb.append(user.getName()).append("\n");
        }

        return sb.toString();
    }

    public String getUserConnectionsString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < users.size(); i++) {
            for (int j = 0; j < users.size(); j++) {
                if (connections[i][j]) {
                    sb.append(users.get(i) + " -> " + users.get(j));
                    sb.append("\n");
                }
            }
        }

        if (sb.length() == 0) {
            return "No connections yet.";
        }

        return sb.toString();
    }

    public String getSortedUserListString(Comparator<User> comparator) {
        ArrayList<User> sortedUsers = new ArrayList<>(users);

        sortedUsers.sort(comparator);

        StringBuilder sb = new StringBuilder();

        for (User user : sortedUsers) {
            sb.append(user.getName()).append("\n");
        }

        if (sb.length() == 0) {
            return "No users yet.";
        }

        return sb.toString();
    }
}