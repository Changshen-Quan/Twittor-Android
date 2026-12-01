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

import java.util.List;

public class GraphFragment extends Fragment {

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_graph, container, false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        FollowGraph graph =
                ((MainActivity) requireActivity()).getFollowGraph();

        EditText fromInput =
                view.findViewById(R.id.graphFromInput);

        EditText toInput =
                view.findViewById(R.id.graphToInput);

        Button shortestPathButton =
                view.findViewById(R.id.shortestPathButton);

        Button allPathsButton =
                view.findViewById(R.id.allPathsButton);

        Button findLoopsButton =
                view.findViewById(R.id.findLoopsButton);

        TextView graphResult =
                view.findViewById(R.id.graphResult);

        shortestPathButton.setOnClickListener(v -> {

            String from = fromInput.getText().toString().trim();
            String to = toInput.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty()) {
                graphResult.setText("Please enter both usernames.");
                return;
            }

            String result = graph.shortestPath(from, to).split("###")[0];
            graphResult.setText(result);
        });

        allPathsButton.setOnClickListener(v -> {

            String from = fromInput.getText().toString().trim();
            String to = toInput.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty()) {
                graphResult.setText("Please enter both usernames.");
                return;
            }

            List<String> paths = graph.allPaths(from, to);

            if (paths == null || paths.isEmpty()) {
                graphResult.setText("No paths found.");
                return;
            }

            StringBuilder sb = new StringBuilder();

            for (String path : paths) {
                sb.append(path).append("\n");
            }

            graphResult.setText(sb.toString());
        });

        findLoopsButton.setOnClickListener(v -> {

            List<String> loops = graph.findAllLoops();

            if (loops == null || loops.isEmpty()) {
                graphResult.setText("No loops found.");
                return;
            }

            StringBuilder sb = new StringBuilder();

            for (String loop : loops) {
                sb.append(loop).append("\n");
            }

            graphResult.setText(sb.toString());
        });
    }
}