# Twittor – Android Application

## Overview

Twittor is an Android application developed in Java. It converts the original console-based social network graph program into an Android application with a graphical user interface.

## Features

**User Management**: Add, remove, and view users.

**User Sorting**: Sort users by name, followers, or following.

**Connections**: Follow and unfollow other users.

**Graph Algorithms**:

- Find the shortest path between two users using BFS.

- Find all paths between two users using DFS.

- Detect loops in the directed graph.

**Data Persistence**: Save and load user and connection data between app sessions.

## Author

Changshen Quan

changshenquan@gmail.com

## How to Use

1. Open the project in Android Studio and run it on an Android emulator or device.

2. **Users Page**
   - Enter a username and click "Add User" to create a user.
   - Enter an existing username and click "Remove User" to delete a user.
   - Use the "Sort By" dropdown to sort users by name, followers, or following.

3. **Connections Page**
   - Enter two usernames to create or remove a following relationship.
   - Click "Follow" to add a connection or "Unfollow" to remove one.
   - View the existing connections below.

4. **Graph Page**
   - Enter two usernames and click "Shortest Path" to find the shortest path using BFS.
   - Click "All Paths" to find all possible paths using DFS.
   - Click "Find All Loops" to detect cycles in the graph.

5. **Data Persistence**
   - User and connection data are saved automatically and restored when the app is reopened.
