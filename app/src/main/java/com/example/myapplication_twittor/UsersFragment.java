package com.example.myapplication_twittor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Comparator;

public class UsersFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_users, container, false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        FollowGraph graph =
                ((MainActivity) requireActivity()).getFollowGraph();

        EditText usernameInput =
                view.findViewById(R.id.usernameInput);

        Button addButton =
                view.findViewById(R.id.addButton);

        Button removeButton =
                view.findViewById(R.id.removeButton);

        TextView resultText =
                view.findViewById(R.id.resultText);

        TextView userListText =
                view.findViewById(R.id.userListText);

        userListText.setText(graph.getUserListString());

        Spinner sortSpinner = view.findViewById(R.id.sortSpinner);

        String[] sortOptions = {
                "Name", "Followers", "Following"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                sortOptions
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        sortSpinner.setAdapter(adapter);

        sortSpinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        Comparator<User> comparator;

                        if (position == 0) {
                            comparator = new NameComparator();

                        } else if (position == 1) {
                            comparator = new FollowersComparator(graph);

                        } else {
                            comparator = new FollowingComparator(graph);
                        }

                        userListText.setText(
                                graph.getSortedUserListString(comparator));
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        // Nothing
                    }
                });

        addButton.setOnClickListener(v -> {
            String username =
                    usernameInput.getText().toString().trim();

            if (username.isEmpty()) {
                resultText.setText("Please enter a username.");
                return;
            }

            boolean success = graph.addUser(username);

            if (success) {
                ((MainActivity) requireActivity()).saveGraph();

                resultText.setText(
                        "User " + username + " added successfully!");

                userListText.setText(graph.getUserListString());
                usernameInput.setText("");

            } else {
                resultText.setText(
                        "Failed to add user. Username may already exist "
                                + "or the graph is full.");
            }
        });

        removeButton.setOnClickListener(v -> {

            String username =
                    usernameInput.getText().toString().trim();

            if (username.isEmpty()) {
                resultText.setText("Please enter a username.");
                return;
            }

            boolean success = graph.removeUser(username);

            if (success) {
                ((MainActivity) requireActivity()).saveGraph();

                resultText.setText(
                        username + " removed successfully!");

                userListText.setText(graph.getUserListString());

                usernameInput.setText("");

            } else {
                resultText.setText(
                        "User not found: " + username);
            }
        });

    }
}