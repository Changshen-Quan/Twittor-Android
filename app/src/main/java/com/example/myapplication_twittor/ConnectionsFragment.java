package com.example.myapplication_twittor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ConnectionsFragment extends Fragment {


    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_connections, container, false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        FollowGraph graph =
                ((MainActivity) requireActivity()).getFollowGraph();

        EditText editTextFrom =
                view.findViewById(R.id.fromInput);

        EditText editTextTo =
                view.findViewById(R.id.toInput);

        Button addButton =
                view.findViewById(R.id.followButton);

        Button removeButton =
                view.findViewById(R.id.unfollowButton);

        TextView connectionReview =
                view.findViewById(R.id.connectionList);

        TextView connectionResult =
                view.findViewById(R.id.connectionResult);

        connectionReview.setText(
                graph.getUserConnectionsString());

        addButton.setOnClickListener(v -> {

            String from = editTextFrom.getText().toString().trim();
            String to = editTextTo.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty()) {
                connectionResult.setText("Please enter both usernames.");
                return;
            }

            boolean success = graph.addConnection(from, to);

            if (success) {
                ((MainActivity) requireActivity()).saveGraph();

                connectionResult.setText(
                        from + " now follows " + to + "!");

                connectionReview.setText(
                        graph.getUserConnectionsString());

                editTextFrom.setText("");
                editTextTo.setText("");

            } else {
                connectionResult.setText(
                        "Failed to add connection. Check usernames, "
                                + "self-follow, or duplicate connection.");
            }
        });

        removeButton.setOnClickListener(v -> {

            String from = editTextFrom.getText().toString().trim();
            String to = editTextTo.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty()) {
                connectionResult.setText("Please enter both usernames.");
                return;
            }

            boolean success = graph.removeConnection(from, to);

            if (success) {
                ((MainActivity) requireActivity()).saveGraph();

                connectionResult.setText(
                        from + " now unfollows " + to + "!");

                connectionReview.setText(
                        graph.getUserConnectionsString());

                editTextFrom.setText("");
                editTextTo.setText("");

            } else {
                connectionResult.setText(
                        "Failed to remove connection. Check usernames, "
                                + "or whether the connection exists.");
            }
        });

    }

}